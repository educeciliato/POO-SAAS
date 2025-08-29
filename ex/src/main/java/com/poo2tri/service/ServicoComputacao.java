package com.poo2tri.service;

import com.poo2tri.enums.Ambiente;

public class ServicoComputacao extends Servico {
    private int numeroCPUs;
    private String tipoInstancia;

    public ServicoComputacao(String nome, double custoBasePorHora, Ambiente ambiente,
            int numeroCPUs, String tipoInstancia) {
        super(nome, custoBasePorHora, ambiente);
        this.numeroCPUs = numeroCPUs;
        this.tipoInstancia = tipoInstancia;
    }

    @Override
    public double calcularCusto(int horas) {
        double custo = custoBasePorHora * horas;
        custo *= (1 + (numeroCPUs - 1) * 0.3);
        return custo;
    }

    @Override
    public String gerarRelatorio() {
        return String.format("SERVIÇO DE COMPUTAÇÃO\n" +
                "Nome: %s\n" +
                "Ambiente: %s\n" +
                "CPUs: %d\n" +
                "Tipo Instância: %s\n" +
                "Status: %s\n" +
                "Custo Base/Hora: R$ %.2f",
                nome, ambiente.getDescricao(), numeroCPUs, tipoInstancia,
                ativo ? "Ativo" : "Inativo",
                custoBasePorHora);
    }

    // Getters e Setters
    public int getNumeroCPUs() {
        return numeroCPUs;
    }

    public void setNumeroCPUs(int numeroCPUs) {
        this.numeroCPUs = numeroCPUs;
    }

    public String getTipoInstancia() {
        return tipoInstancia;
    }

    public void setTipoInstancia(String tipoInstancia) {
        this.tipoInstancia = tipoInstancia;
    }
}
