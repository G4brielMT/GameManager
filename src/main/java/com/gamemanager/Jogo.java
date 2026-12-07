
package com.gamemanager;

public class Jogo {

    private int id;
    private String titulo;
    private double preco;
    private Categoria categoria;
    private Plataforma plataforma;
    private String descricao;

    // Construtor vazio
    public Jogo() {
    }

    // Construtor original
    public Jogo(int id, String titulo, double preco,
                Categoria categoria, Plataforma plataforma) {

        this(id, titulo, preco, categoria, plataforma, "");
    }

    // Construtor com descrição
    public Jogo(int id, String titulo, double preco,
                Categoria categoria, Plataforma plataforma,
                String descricao) {

        this.id = id;
        this.titulo = titulo;
        this.preco = preco;
        this.categoria = categoria;
        this.plataforma = plataforma;
        this.descricao = descricao;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Plataforma getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(Plataforma plataforma) {
        this.plataforma = plataforma;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Método de cadastro
    public void cadastrar() {

        if (titulo == null || titulo.trim().isEmpty()
                || !Double.isFinite(preco)
                || preco < 0 || categoria == null
                || plataforma == null) {

            System.out.println("Dados inválidos!");
            return;
        }

        System.out.println("Jogo cadastrado: " + titulo);
    }

    // Método de exibição
    public void exibirDados() {

        System.out.println("ID: " + id);
        System.out.println("Título: " + titulo);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Categoria: " + categoria.getNome());
        System.out.println("Plataforma: " + plataforma.getNome());
        System.out.println("Fabricante: " + plataforma.getFabricante());
        System.out.println("Descrição: " + descricao);
    }
}
