package br.edu.insper.desagil.ps.igym;

public abstract class Plano {
    private String nome;
    private double preco;

    public Plano(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public abstract double mensalidade();

    public String descricao() {
        return nome + ": R$ " + mensalidade();
    }
}
