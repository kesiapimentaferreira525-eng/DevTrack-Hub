# DevTrack API

API REST em Java para acompanhar cards de desenvolvimento antes da homologação.
Ela centraliza o status, responsável, ambiente, link do pull request, versão do
snapshot e o histórico automático de alterações de cada card.

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web, Validation e Spring Data JPA
- MySQL 8.4
- Flyway
- SpringDoc OpenAPI/Swagger
- Maven
- Docker Compose

## Arquitetura

O projeto segue uma organização em camadas inspirada em Arquitetura Hexagonal:

- `domain`: entidades e regras de negócio independentes do framework.
- `application`: casos de uso e portas de entrada/saída.
- `adapters/in/web`: controllers REST, DTOs, validações e tratamento de erros.
- `adapters/out/persistence`: entidades JPA, repositórios e adaptadores do banco.
- `config`: configuração dos beans, CORS e integração da aplicação.

Os principais casos de uso são cadastrar, listar, detalhar, atualizar, homologar
e excluir cards. A entidade `Card` concentra as regras de edição e impede
alterações após a homologação.

## Pré-requisitos

- JDK 17
- Maven 3.x
- Docker Desktop

## Como executar

### 1. Inicie o banco de dados

Na raiz do projeto:

```powershell
docker compose up -d
```

O Compose cria o banco `devtrack`, o usuário `devtrack` e o volume persistente
`devtrack-mysql-data`.

### 2. Inicie a API

```powershell
mvn spring-boot:run
```

A aplicação fica disponível em:

- API: `http://localhost:8082`
- Swagger UI: `http://localhost:8082/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8082/v3/api-docs`

### Portas da aplicação

| Serviço | Porta padrão | Configuração |
|---|---:|---|
| Front-end Angular | `4200` | `npm start` no projeto `devtrack-web` |
| API Spring Boot | `8082` | `SERVER_PORT` ou o valor padrão da API |
| MySQL | `3306` | Configuração do Docker Compose |

O proxy do front-end encaminha `/api` para `http://localhost:8082`, conforme
`devtrack-web/proxy.conf.json`. Se a API for iniciada em outra porta, atualize
também o destino do proxy. A porta `8080` não é usada pela configuração atual
deste projeto.

Na inicialização, o Flyway cria as tabelas `cards` e `card_alteracoes` a partir da
migration `V1__create_tables.sql`. O Hibernate utiliza `ddl-auto=validate`, ou seja,
não modifica o esquema automaticamente.

## Configuração

Os valores padrão são:

| Variável | Valor padrão | Finalidade |
|---|---|---|
| `SERVER_PORT` | `8082` | Porta HTTP da API |
| `DEVTRACK_DB_URL` | `jdbc:mysql://localhost:3306/devtrack` | URL JDBC do MySQL |
| `DEVTRACK_DB_USER` | `devtrack` | Usuário do banco |
| `DEVTRACK_DB_PASSWORD` | `devtrack` | Senha do banco |

Exemplo no PowerShell:

```powershell
$env:DEVTRACK_DB_URL='jdbc:mysql://localhost:3306/devtrack'
$env:DEVTRACK_DB_USER='devtrack'
$env:DEVTRACK_DB_PASSWORD='devtrack'
$env:SERVER_PORT='8083' # use outra porta se a 8082 já estiver ocupada
mvn spring-boot:run
```

O CORS permite requisições da aplicação Angular em
`http://localhost:4200` para os recursos iniciados por `/api/**`.

## Modelo de dados

### Cards

Cada card possui:

- `id`
- `codigoCard`: código único e case-insensitive
- `titulo`
- `responsavel`
- `status`
- `ambienteAtual`
- `linkPr`
- `versaoSnapshot`
- `dataCriacao`
- `ultimaAtualiacao`

### Status disponíveis

- `EM_DESENVOLVIMENTO`: estado inicial do card
- `PR_ABERTO`: o pull request foi aberto
- `SNAPSHOT_GERADO`: uma versão snapshot foi criada
- `PRONTO_HOMOLOG`: o card foi enviado para homologação

### Ambientes disponíveis

- `LOCAL`
- `DEV`
- `QA`

## Regras de negócio

- Ao cadastrar, o card começa em `EM_DESENVOLVIMENTO` e `LOCAL`.
- O código do card não pode ser duplicado, independentemente de maiúsculas ou
  minúsculas.
- Atualizações que alterem PR, snapshot, ambiente ou status geram eventos no
  histórico.
- Observações informadas em uma atualização também geram eventos.
- O endpoint de atualização não permite alterar diretamente o status para
  `PRONTO_HOMOLOG`; essa mudança deve usar o fluxo de homologação.
- Após a homologação, o card fica bloqueado para novas atualizações.
- A listagem padrão exclui cards com status `PRONTO_HOMOLOG`.
- A listagem pode ser ordenada pela última atualização, da mais recente para a mais antiga.
- Os detalhes de um card exibem seu histórico do evento mais recente para o mais antigo.

## Endpoints

Todos os endpoints usam o prefixo `/api/cards`.

### Cadastrar card

```http
POST /api/cards
Content-Type: application/json
```

```json
{
  "codigoCard": "CARD-1234",
  "titulo": "Ajustar cálculo de frete",
  "responsavel": "Maria Silva"
}
```

Retorna `201 Created`. O histórico recebe automaticamente um evento `CRIACAO`.

### Atualizar card

```http
PUT /api/cards/{id}
Content-Type: application/json
```

```json
{
  "linkPr": "https://github.com/org/repo/pull/42",
  "versaoSnapshot": "1.4.0-SNAPSHOT",
  "ambienteAtual": "DEV",
  "status": "PR_ABERTO",
  "observacao": "Deploy realizado para validação",
  "autor": "João Souza"
}
```

Todos os campos técnicos são opcionais exceto `autor`. Cada mudança real gera uma
entrada no histórico:

- `NOVO_PR`: quando o link do pull request muda.
- `NOVO_SNAPSHOT`: quando a versão do snapshot muda.
- `DEPLOY_REALIZADO`: quando o ambiente muda.
- `EDICAO_DADOS`: quando o status ou observação muda.

### Listar cards ativos

```http
GET /api/cards
```

Filtros opcionais:

- `responsavel`: busca parcial por responsável.
- `ambiente`: `LOCAL`, `DEV` ou `QA`.
- `termo`: busca parcial por código ou título.

Exemplo:

```http
GET /api/cards?responsavel=Maria&ambiente=DEV&termo=CARD
```

Os filtros são case-insensitive.

### Detalhar card

```http
GET /api/cards/{id}
```

Retorna os dados do card e o histórico completo ordenado do mais recente ao mais antigo.

### Excluir card

```http
DELETE /api/cards/{id}
```

Exclui permanentemente o card e seu histórico. Retorna `204 No Content` ou `404`
se o card não existir.

### Homologar card

```http
PATCH /api/cards/{id}/homologar
Content-Type: application/json
```

```json
{
  "autor": "Maria Silva"
}
```

Altera o status para `PRONTO_HOMOLOG`, atualiza a data da última alteração e cria um
evento `ENVIO_HOMOLOGACAO`. Depois disso, o card não pode mais ser atualizado pelo
endpoint `PUT /api/cards/{id}`.

## Tipos de evento no histórico

- `CRIACAO`
- `NOVO_PR`
- `NOVO_SNAPSHOT`
- `DEPLOY_REALIZADO`
- `EDICAO_DADOS`
- `ENVIO_HOMOLOGACAO`

## Respostas de erro

Os erros são padronizados no objeto `ErrorResponse`:

```json
{
  "status": 404,
  "erro": "Not Found",
  "mensagem": "Card não encontrado: 99",
  "detalhes": [],
  "timestamp": "2026-11-27T16:50:42.775"
}
```

Códigos utilizados:

- `400 Bad Request`: JSON inválido, enum inválido, parâmetro inválido ou campos obrigatórios ausentes.
- `404 Not Found`: card não encontrado.
- `409 Conflict`: código do card já cadastrado.
- `422 Unprocessable Entity`: tentativa de editar ou homologar novamente um card já homologado.

## Testes

Execute os testes da aplicação com:

```powershell
mvn test
``

Há testes unitários para as regras de domínio da entidade `Card`.

## Estrutura resumida

```text
src/main/java/com/devtrack/
├── domain/
│   ├── model/
│   ├── enums/
│   └── exception/
├── application/
│   ├── ports/
│   └── service/
├── adapters/
│   ├── in/web/
│   └── out/persistence/
└── config/
```
