package br.edu.insper.desagil.ps.igym;

public class PlanoMensal extends Plano {
    public PlanoMensal(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double mensalidade() {
        return getPreco();
    }
}
