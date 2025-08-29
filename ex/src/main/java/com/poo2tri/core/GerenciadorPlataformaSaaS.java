package com.poo2tri.core;

import java.util.LinkedList;

import com.poo2tri.service.Servico;

public class GerenciadorPlataformaSaaS {
    private LinkedList<Servico> servicos;

    public GerenciadorPlataformaSaaS() {
        this.servicos = new LinkedList<>();
    }

    public void adicionarServico(Servico servico) {
        servicos.add(servico);
        System.out.println("Serviço adicionado: " + servico.getNome());
    }

    public void ativarTodosServicos() {
        for (int i = 0; i < servicos.size(); i++) {
            servicos.get(i).ativar();
        }
        System.out.println("Todos os serviços foram ativados!");
    }

    public double calcularCustoTotalServicosAtivos(int horas) {
        double custoTotal = 0;
        for (int i = 0; i < servicos.size(); i++) {
            Servico servico = servicos.get(i);
            if (servico.isAtivo()) {
                custoTotal += servico.calcularCusto(horas);
            }
        }
        return custoTotal;
    }

    public void gerarRelatoriosIndividuais() {
        System.out.println("\n=== RELATÓRIOS DOS SERVIÇOS ===");
        for (int i = 0; i < servicos.size(); i++) {
            System.out.println(servicos.get(i).gerarRelatorio());
            System.out.println("----------------------------------------");
        }
    }

    public int getTotalServicos() {
        return servicos.size();
    }
}
