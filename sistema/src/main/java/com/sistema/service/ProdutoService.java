package com.sistema.service;

import com.sistema.repository.Produto;
import com.sistema.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto produto) {
        if (produto.getPreco() > 100.0) {
            System.out.println("-> Produto com direito a Frete Grátis!");
        }
        // Salva de verdade no PostgreSQL e retorna o produto com o ID preenchido
        return produtoRepository.save(produto);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }
}