package com.devtrack.adapters.out.persistence;

import com.devtrack.adapters.out.persistence.entity.CardJpaEntity;
import com.devtrack.adapters.out.persistence.mapper.CardPersistenceMapper;
import com.devtrack.adapters.out.persistence.repository.SpringDataCardAlteracaoRepository;
import com.devtrack.adapters.out.persistence.repository.SpringDataCardRepository;
import com.devtrack.application.ports.out.CardAlteracaoRepositoryPort;
import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.enums.StatusCard;
import com.devtrack.domain.model.Card;
import com.devtrack.domain.model.CardAlteracao;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class CardPersistenceAdapter implements CardRepositoryPort, CardAlteracaoRepositoryPort {
    private final SpringDataCardRepository cardRepo;
    private final SpringDataCardAlteracaoRepository alteracaoRepo;
    private final CardPersistenceMapper mapper;

    public CardPersistenceAdapter(SpringDataCardRepository cardRepo, SpringDataCardAlteracaoRepository alteracaoRepo,
                                  CardPersistenceMapper mapper) {
        this.cardRepo = cardRepo;
        this.alteracaoRepo = alteracaoRepo;
        this.mapper = mapper;
    }

    @Override
    public Card salvar(Card card) {
        return mapper.toDomain(cardRepo.save(mapper.toEntity(card)));
    }

    @Override
    public Optional<Card> buscarPorId(Long id) {
        return cardRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public void excluirPorId(Long id) {
        cardRepo.deleteById(id);
    }

    @Override
    public boolean existePorCodigo(String codigoCard) {
        return cardRepo.existsByCodigoCardIgnoreCase(codigoCard);
    }

    @Override
    public List<Card> listarAtivos(String responsavel, Ambiente ambiente, String termo) {
        Specification<CardJpaEntity> spec = (root, q, cb) -> {
            List<Predicate> ps = new ArrayList<>();
            ps.add(cb.notEqual(root.get("status"), StatusCard.PRONTO_HOMOLOG));
            if (responsavel != null) {
                ps.add(cb.like(cb.lower(root.get("responsavel")), "%" + responsavel.toLowerCase() + "%"));
            }
            if (ambiente != null) {
                ps.add(cb.equal(root.get("ambienteAtual"), ambiente));
            }
            if (termo != null) {
                String t = "%" + termo.toLowerCase() + "%";
                ps.add(cb.or(cb.like(cb.lower(root.get("codigoCard")), t), cb.like(cb.lower(root.get("titulo")), t)));
            }
            return cb.and(ps.toArray(new Predicate[0]));
        };
        return cardRepo.findAll(spec, Sort.by(Sort.Direction.DESC, "ultimaAtualizacao"))
                .stream().map(mapper::toDomain).toList();
    }

    @Override
    public CardAlteracao salvar(CardAlteracao alteracao) {
        return mapper.toDomain(alteracaoRepo.save(mapper.toEntity(alteracao)));
    }

    @Override
    public List<CardAlteracao> listarPorCardOrdenadoDesc(Long cardId) {
        return alteracaoRepo.findByCardIdOrderByDataHoraDescIdDesc(cardId).stream().map(mapper::toDomain).toList();
    }
}
