package com.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Herdando o JpaRepository, o Spring já nos dá métodos prontos como:
// save(), findAll(), findById(), delete(). Sem precisarmos escrever nenhuma linha de SQL!
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}