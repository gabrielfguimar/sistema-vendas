package com.sistema.persistenca;

import java.util.List;

public class Pedido {
    private int id;
    private List<Item> itens;

    public Pedido(int id, List<Item> itens) {
        this.id = id;
        this.itens = itens;
    }

    public int getId() {
        return id;
    }

    // Na estratégia LAZY (padrão do Hibernate), esse método força uma nova ida ao banco
    public List<Item> getItens() {
        System.out.println("[SQL Executado] SELECT * FROM item WHERE pedido_id = " + this.id);
        return itens;
    }
}