package br.senac.classes.abstratas;

public abstract class Navio {
    private String nome;
    private double peso;
    private double comprimento;

    public Navio() {}

    public Navio(String nome, double peso, double comprimento) {
        this.nome = nome;
        this.peso = peso;
        this.comprimento = comprimento;
    }

    public abstract void partir();
    public abstract void atracar();
    public abstract void navegar();
    public abstract void parar();

    public String getNome() { return nome; }
    public double getPeso() { return peso; }
    public double getComprimento() { return comprimento; }
}
