package com.poo2tri.service;

import com.poo2tri.enums.Ambiente;

public class ServicoBancoDados extends Servico {
    private String tipoBanco;
    private int maxConexoes;

    public ServicoBancoDados(String nome, double custoBasePorHora, Ambiente ambiente,
            String tipoBanco, int maxConexoes) {
        super(nome, custoBasePorHora, ambiente);
        this.tipoBanco = tipoBanco;
        this.maxConexoes = maxConexoes;
    }

    @Override
    public double calcularCusto(int horas) {
        double custo = custoBasePorHora * horas;
        custo *= (1 + maxConexoes * 0.01);
        return custo;
    }

    @Override
    public String gerarRelatorio() {
        return String.format("SERVIÇO DE BANCO DE DADOS\n" +
                "Nome: %s\n" +
                "Ambiente: %s\n" +
                "Tipo: %s\n" +
                "Max Conexões: %d\n" +
                "Status: %s\n" +
                "Custo Base/Hora: R$ %.2f",
                nome, ambiente.getDescricao(), tipoBanco, maxConexoes,
                ativo ? "Ativo" : "Inativo",
                custoBasePorHora);
    }

    public String getTipoBanco() {
        return tipoBanco;
    }

    public void setTipoBanco(String tipoBanco) {
        this.tipoBanco = tipoBanco;
    }

    public int getMaxConexoes() {
        return maxConexoes;
    }

    public void setMaxConexoes(int maxConexoes) {
        this.maxConexoes = maxConexoes;
    }
}
