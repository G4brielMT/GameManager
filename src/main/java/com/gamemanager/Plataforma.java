
package com.gamemanager;

public class Plataforma {

    private int id;
    private String nome;
    private String fabricante;

    // Construtor vazio
    public Plataforma() {
    }

    // Construtor com parâmetros
    public Plataforma(int id, String nome, String fabricante) {
        this.id = id;
        this.nome = nome;
        this.fabricante = fabricante;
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

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    // Método de cadastro
    public void cadastrar() {
        System.out.println("Plataforma cadastrada: " + nome);
    }

    // Método de exibição
    public void exibirDados() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Fabricante: " + fabricante);
    }
}
