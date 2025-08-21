package com.raphael.financeiro.domain.loja;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LojaRepository extends JpaRepository<Loja, Long> {
    Loja findByNome(String nome);
}
