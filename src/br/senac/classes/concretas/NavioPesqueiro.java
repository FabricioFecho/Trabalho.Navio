package br.senac.classes.concretas;

import br.senac.classes.abstratas.Navio;
import br.senac.classes.tipoPesca.TipoPesca;

public class NavioPesqueiro extends Navio {
    private int capacidade;
    private TipoPesca tipoPesca;
    private int totalPescadoEmbarcado;

    public NavioPesqueiro() {
        super();
    }

    public NavioPesqueiro(String nome, double peso, double comprimento, int capacidade, TipoPesca tipoPesca) {
        super(nome, peso, comprimento);
        this.capacidade = capacidade;
        this.tipoPesca = tipoPesca;
    }

    public void pescar(int quantidade) {
        if (totalPescadoEmbarcado + quantidade > capacidade) {
            System.out.println("Capacidade de pesca excedida!");
        } else {
            totalPescadoEmbarcado += quantidade;
            System.out.println(quantidade + " toneladas pescadas. Total: " + totalPescadoEmbarcado);
        }
    }

    public void apresentarQuantidadeDePescado() {
        System.out.println("Total de pescado armazenado: " + totalPescadoEmbarcado);
    }

    public void desembarcarTodoPescado() {
        if (totalPescadoEmbarcado == 0) {
            System.out.println("Nenhum pescado para desembarcar.");
        } else {
            totalPescadoEmbarcado = 0;
            System.out.println("Todo o pescado foi desembarcado no porto.");
        }
    }

    @Override
    public void partir() { System.out.println("Navio pesqueiro partindo..."); }

    @Override
    public void atracar() { System.out.println("Navio pesqueiro atracando..."); }

    @Override
    public void navegar() { System.out.println("Navio pesqueiro navegando..."); }

    @Override
    public void parar() { System.out.println("Navio pesqueiro parando..."); }
}
