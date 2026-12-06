package br.edu.insper.desagil.ps.igym;

public class PlanoAnual extends Plano {
    private double desconto;
    private boolean renovacaoAutomatica;

    public PlanoAnual(String nome, double preco, double desconto) {
        super(nome, preco);
        this.desconto = desconto;
        this.renovacaoAutomatica = true;
    }

    public double getDesconto() {
        return desconto;
    }

    public boolean isRenovacaoAutomatica() {
        return renovacaoAutomatica;
    }

    public void setRenovacaoAutomatica(boolean renovacaoAutomatica) {
        this.renovacaoAutomatica = renovacaoAutomatica;
    }

    @Override
    public double mensalidade() {
        return getPreco() * (1 - desconto);
    }

    @Override
    public String descricao() {
        return super.descricao() + " (anual)";
    }

    public double multa(int mesesRestantes) {
        return mesesRestantes * mensalidade() / 2;
    }
}
