package com.sistema.concorrencia;

public class ContaBancaria {
    private int saldo = 100;

    // Método que simula o saque
    public synchronized void sacar(String nome, int valor) {
        System.out.println(nome + " está checando o saldo. Saldo atual: R$ " + saldo);
        
        if (saldo >= valor) {
            System.out.println(nome + " aprovado! Sacando R$ " + valor);
            
            // Simula um pequeno atraso de processamento do banco (100 milissegundos)
            // Esse tempinho é crucial para as duas Threads se atropelarem
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            
            saldo = saldo - valor;
            System.out.println("Saque de " + nome + " concluído. Novo Saldo: R$ " + saldo);
        } else {
            System.out.println("Saque de " + nome + " negado. Saldo insuficiente!");
        }
    }
}