package br.com.mesttra.model;

public class CategoriaModel {

    private int id;
    private String categoria;

    public CategoriaModel() {
    }

    public CategoriaModel(String categoria) {
        this.categoria = categoria;
    }

    public CategoriaModel(int id, String categoria) {
        this.id = id;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
