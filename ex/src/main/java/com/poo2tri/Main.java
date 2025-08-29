package com.poo2tri;

import com.poo2tri.core.GerenciadorPlataformaSaaS;
import com.poo2tri.enums.Ambiente;
import com.poo2tri.service.Servico;
import com.poo2tri.service.ServicoArmazenamento;
import com.poo2tri.service.ServicoBancoDados;
import com.poo2tri.service.ServicoComputacao;

public class Main {
    public static void main(String[] args) {
        GerenciadorPlataformaSaaS gerenciador = new GerenciadorPlataformaSaaS();

        System.out.println("=== PLATAFORMA SaaS ===\n");

        ServicoArmazenamento armazenamento = new ServicoArmazenamento(
                "Cloud Storage Pro", 15.50, Ambiente.PROD, 1000, true);

        ServicoComputacao computacao = new ServicoComputacao(
                "EC2 Instance", 25.75, Ambiente.HOMOLOG, 4, "t3.large");

        ServicoBancoDados bancoDados = new ServicoBancoDados(
                "MySQL RDS", 18.30, Ambiente.DEV, "MySQL", 100);

        gerenciador.adicionarServico(armazenamento);
        gerenciador.adicionarServico(computacao);
        gerenciador.adicionarServico(bancoDados);

        System.out.println("\nTotal de serviços cadastrados: " + gerenciador.getTotalServicos());

        gerenciador.ativarTodosServicos();

        gerenciador.gerarRelatoriosIndividuais();

        double custoTotal24h = gerenciador.calcularCustoTotalServicosAtivos(24);
        System.out.println(String.format("Custo total para 24 horas: R$ %.2f", custoTotal24h));

        System.out.println("\n=== DEMONSTRAÇÃO DO ENUM AMBIENTE ===");
        System.out.println("Armazenamento está em: " + armazenamento.getAmbiente().getDescricao());
        System.out.println("Computação está em: " + computacao.getAmbiente().getDescricao());
        System.out.println("Banco de Dados está em: " + bancoDados.getAmbiente().getDescricao());

        System.out.println("\n=== DEMONSTRAÇÃO DE POLIMORFISMO ===");
        Servico[] servicosArray = { armazenamento, computacao, bancoDados };
        for (Servico servico : servicosArray) {
            System.out.println("Custo para 1 hora do serviço " + servico.getNome() +
                    ": R$ " + String.format("%.2f", servico.calcularCusto(1)));
        }
    }
}