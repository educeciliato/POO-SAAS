package com.poo2tri.service;

import com.poo2tri.enums.Ambiente;

public abstract class Servico {
    protected String nome;
    protected double custoBasePorHora;
    protected boolean ativo;
    protected Ambiente ambiente;

    public Servico(String nome, double custoBasePorHora, Ambiente ambiente) {
        this.nome = nome;
        this.custoBasePorHora = custoBasePorHora;
        this.ambiente = ambiente;
        this.ativo = false;
    }

    public abstract double calcularCusto(int horas);

    public abstract String gerarRelatorio();

    public void ativar() {
        this.ativo = true;
    }

    public void desativar() {
        this.ativo = false;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getCustoBasePorHora() {
        return custoBasePorHora;
    }

    public void setCustoBasePorHora(double custoBasePorHora) {
        this.custoBasePorHora = custoBasePorHora;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }
}
