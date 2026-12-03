package com.devtrack.adapters.in.web;

import com.devtrack.adapters.in.web.dto.*;
import com.devtrack.adapters.in.web.mapper.CardWebMapper;
import com.devtrack.application.ports.in.AtualizarCardUseCase;
import com.devtrack.application.ports.in.BuscarCardsUseCase;
import com.devtrack.application.ports.in.CadastrarCardUseCase;
import com.devtrack.application.ports.in.ExcluirCardUseCase;
import com.devtrack.application.ports.in.HomologarCardUseCase;
import com.devtrack.domain.enums.Ambiente;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
@Tag(name = "Cards", description = "Rastreamento de cards pré-homologação")
public class CardController {
    private final CadastrarCardUseCase cadastrar;
    private final AtualizarCardUseCase atualizar;
    private final BuscarCardsUseCase buscar;
    private final ExcluirCardUseCase excluir;
    private final HomologarCardUseCase homologar;
    private final CardWebMapper mapper;

    public CardController(CadastrarCardUseCase cadastrar, AtualizarCardUseCase atualizar, BuscarCardsUseCase buscar,
                          ExcluirCardUseCase excluir, HomologarCardUseCase homologar, CardWebMapper mapper) {
        this.cadastrar = cadastrar;
        this.atualizar = atualizar;
        this.buscar = buscar;
        this.excluir = excluir;
        this.homologar = homologar;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Transactional
    @Operation(summary = "Cadastra um novo card (status EM_DESENVOLVIMENTO, ambiente LOCAL)")
    public CardResponse criar(@Valid @RequestBody CardCreateRequest req) {
        return mapper.toResponse(cadastrar.cadastrar(req.codigoCard(), req.titulo(), req.responsavel()));
    }

    @PutMapping("/{id}")
    @Transactional
    @Operation(summary = "Atualiza PR, snapshot, ambiente ou status e registra histórico automático")
    public CardResponse atualizar(@PathVariable Long id, @Valid @RequestBody CardUpdateRequest req) {
        return mapper.toResponse(atualizar.atualizar(id, mapper.toCommand(req)));
    }

    @GetMapping
    @Transactional(readOnly = true)
    @Operation(summary = "Lista cards ativos (status diferente de PRONTO_HOMOLOG) com filtros opcionais")
    public List<CardResponse> listar(@RequestParam(required = false) String responsavel,
                                     @RequestParam(required = false) Ambiente ambiente,
                                     @RequestParam(required = false) String termo) {
        return buscar.listarAtivos(responsavel, ambiente, termo).stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    @Operation(summary = "Detalhe do card com histórico ordenado do mais recente ao mais antigo")
    public CardDetalheResponse detalhar(@PathVariable Long id) {
        return mapper.toDetalhe(buscar.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    @Operation(summary = "Exclui um card e seu histórico")
    public void excluir(@PathVariable Long id) {
        excluir.excluir(id);
    }

    @PatchMapping("/{id}/homologar")
    @Transactional
    @Operation(summary = "Envia o card para homologação e bloqueia novas edições")
    public CardResponse homologar(@PathVariable Long id, @Valid @RequestBody HomologarRequest req) {
        return mapper.toResponse(homologar.homologar(id, req.autor().trim()));
    }
}
