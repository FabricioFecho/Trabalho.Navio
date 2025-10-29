package br.senac.classes.concretas;

import br.senac.classes.abstratas.Navio;

public class NavioPassageiro extends Navio {
    private int numeroPassageiros;
    private int totalPassageirosEmbarcados;

    public NavioPassageiro() {
        super();
    }

    public NavioPassageiro(String nome, double peso, double comprimento, int numeroPassageiros) {
        super(nome, peso, comprimento);
        this.numeroPassageiros = numeroPassageiros;
    }

    public void embarcarPassageiros(int quantidade) {
        if (totalPassageirosEmbarcados + quantidade > numeroPassageiros) {
            System.out.println("Capacidade excedida! Não é possível embarcar.");
        } else {
            totalPassageirosEmbarcados += quantidade;
            System.out.println(quantidade + " passageiros embarcaram. Total: " + totalPassageirosEmbarcados);
        }
    }

    public void desembarcarPassageiros(int quantidade) {
        if (quantidade > totalPassageirosEmbarcados) {
            System.out.println("Erro! Quantidade maior que a de embarcados.");
        } else {
            totalPassageirosEmbarcados -= quantidade;
            System.out.println(quantidade + " passageiros desembarcaram. Restam: " + totalPassageirosEmbarcados);
        }
    }

    public void apresentarQuantidadePassageirosEmbarcados() {
        System.out.println("Passageiros embarcados: " + totalPassageirosEmbarcados);
    }

    public void desembarcarTodosOsPassageiros() {
        if (totalPassageirosEmbarcados == 0) {
            System.out.println("Nenhum passageiro a desembarcar.");
        } else {
            totalPassageirosEmbarcados = 0;
            System.out.println("Todos os passageiros foram desembarcados.");
        }
    }

    @Override
    public void partir() { System.out.println("Navio de passageiros partindo..."); }

    @Override
    public void atracar() { System.out.println("Navio de passageiros atracando..."); }

    @Override
    public void navegar() { System.out.println("Navio de passageiros navegando..."); }

    @Override
    public void parar() { System.out.println("Navio de passageiros parando..."); }
}
