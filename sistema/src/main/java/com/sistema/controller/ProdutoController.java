package com.sistema.controller;

import com.sistema.repository.Produto;
import com.sistema.service.ProdutoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos") // Define o caminho base da nossa API: http://localhost:8080/produtos
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Rota POST para criar um produto
    @PostMapping
    public Produto criarProduto(@RequestBody Produto produto) {
        return produtoService.salvar(produto);
    }

    // Rota GET para listar todos os produtos salvos
    @GetMapping
    public List<Produto> buscarTodos() {
        return produtoService.listarTodos();
    }
}