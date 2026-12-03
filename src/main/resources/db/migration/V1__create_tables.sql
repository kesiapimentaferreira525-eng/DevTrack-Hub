CREATE TABLE cards (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo_card         VARCHAR(50)  NOT NULL UNIQUE,
    titulo              VARCHAR(255) NOT NULL,
    responsavel         VARCHAR(120) NOT NULL,
    status              VARCHAR(30)  NOT NULL,
    ambiente_atual      VARCHAR(10)  NOT NULL,
    link_pr             VARCHAR(500),
    versao_snapshot     VARCHAR(100),
    data_criacao        TIMESTAMP    NOT NULL,
    ultima_atualizacao  TIMESTAMP    NOT NULL
);

CREATE TABLE card_alteracoes (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    card_id     BIGINT       NOT NULL REFERENCES cards(id) ON DELETE CASCADE,
    tipo_evento VARCHAR(30)  NOT NULL,
    autor       VARCHAR(120) NOT NULL,
    descricao   VARCHAR(1000) NOT NULL,
    data_hora   TIMESTAMP    NOT NULL
);

CREATE INDEX idx_card_alteracoes_card ON card_alteracoes(card_id, data_hora DESC);
