package br.edu.insper.desagil.ps.igym;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private String cpf;
    private String nome;
    private Plano plano;
    private List<Treino> treinos;

    public Aluno(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
        this.plano = null;
        this.treinos = new ArrayList<>();
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public void adiciona(Treino treino) {
        treinos.add(treino);
    }

    private int indice(int dia) {
        return dia % treinos.size();
    }

    public Treino treinoDoDia(int dia) {
        if (treinos.isEmpty()) {
            return null;
        }
        return treinos.get(indice(dia));
    }

    public boolean ativo() {
        return plano != null;
    }
}
