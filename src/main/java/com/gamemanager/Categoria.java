
package com.gamemanager;

public class Categoria {

    private int id;
    private String nome;
    private String descricao;

    // Construtor vazio
    public Categoria() {
    }

    // Construtor com parâmetros
    public Categoria(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Método de cadastro
    public void cadastrar() {
        System.out.println("Categoria cadastrada: " + nome);
    }

    // Método de exibição
    public void exibirDados() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
    }
}
