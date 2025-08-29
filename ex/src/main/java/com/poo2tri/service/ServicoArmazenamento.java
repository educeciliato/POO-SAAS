package com.poo2tri.service;

import com.poo2tri.enums.Ambiente;

public class ServicoArmazenamento extends Servico {
    private int capacidadeGB;
    private boolean redundancia;

    public ServicoArmazenamento(String nome, double custoBasePorHora, Ambiente ambiente,
            int capacidadeGB, boolean redundancia) {
        super(nome, custoBasePorHora, ambiente);
        this.capacidadeGB = capacidadeGB;
        this.redundancia = redundancia;
    }

    @Override
    public double calcularCusto(int horas) {
        double custo = custoBasePorHora * horas;
        if (redundancia) {
            custo *= 1.2;
        }
        return custo;
    }

    @Override
    public String gerarRelatorio() {
        return String.format("SERVIÇO DE ARMAZENAMENTO\n" +
                "Nome: %s\n" +
                "Ambiente: %s\n" +
                "Capacidade: %d GB\n" +
                "Redundância: %s\n" +
                "Status: %s\n" +
                "Custo Base/Hora: R$ %.2f",
                nome, ambiente.getDescricao(), capacidadeGB,
                redundancia ? "Sim" : "Não",
                ativo ? "Ativo" : "Inativo",
                custoBasePorHora);
    }

    public int getCapacidadeGB() {
        return capacidadeGB;
    }

    public void setCapacidadeGB(int capacidadeGB) {
        this.capacidadeGB = capacidadeGB;
    }

    public boolean isRedundancia() {
        return redundancia;
    }

    public void setRedundancia(boolean redundancia) {
        this.redundancia = redundancia;
    }
}
