package br.senac.classes;

import br.senac.classes.concretas.*;
import br.senac.classes.tipoPesca.TipoPesca;

public class TestarClasseAbstrata {
    public static void main(String[] args) {
        NavioPassageiro np = new NavioPassageiro("Cruzeiro Azul", 6000, 300, 300);
        np.embarcarPassageiros(70);
        np.navegar();
        np.desembarcarPassageiros(30);
        np.desembarcarTodosOsPassageiros();

        System.out.println("--------------------");

        NavioPesqueiro pesq = new NavioPesqueiro("Pescador", 5000, 350, 400, TipoPesca.SARDINHA);
        pesq.pescar(100);
        pesq.pescar(250);
        pesq.apresentarQuantidadeDePescado();
        pesq.desembarcarTodoPescado();
    }
}
