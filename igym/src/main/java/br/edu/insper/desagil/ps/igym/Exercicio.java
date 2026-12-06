package br.edu.insper.desagil.ps.igym;

public class Exercicio {
    private String nome;
    private int series;
    private int repeticoes;
    private int descanso;

    public Exercicio(String nome, int series, int repeticoes) {
        this.nome = nome;
        this.series = series;
        this.repeticoes = repeticoes;
        this.descanso = 60;
    }

    public String getNome() {
        return nome;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    public int getDescanso() {
        return descanso;
    }

    public void setDescanso(int descanso) {
        this.descanso = descanso;
    }

    private int segundosPorSerie() {
        return repeticoes * 3;
    }

    public int tempo() {
        return series * (segundosPorSerie() + descanso);
    }
}
