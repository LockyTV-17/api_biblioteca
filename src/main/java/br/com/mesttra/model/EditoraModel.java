package br.com.mesttra.model;

public class EditoraModel {

    private int id;
    private String editora;
    private String cnpj;
    private String email;
    private String telefone;
    private String cep;
    private String estado;
    private String cidade;
    private String bairro;
    private String endereco;
    private String nacionalidade;
    private String endereco_web;

    public EditoraModel() {
    }

    public EditoraModel(int id, String editora, String cnpj, String email, String telefone, String cep, String estado,
            String cidade, String bairro, String endereco, String nacionalidade, String endereco_web) {
        this.id = id;
        this.editora = editora;
        this.cnpj = cnpj;
        this.email = email;
        this.telefone = telefone;
        this.cep = cep;
        this.estado = estado;
        this.cidade = cidade;
        this.bairro = bairro;
        this.endereco = endereco;
        this.nacionalidade = nacionalidade;
        this.endereco_web = endereco_web;
    }

    public EditoraModel(String editora, String cnpj, String email, String telefone, String cep, String estado,
            String cidade, String bairro, String endereco, String nacionalidade, String endereco_web) {
        this.editora = editora;
        this.cnpj = cnpj;
        this.email = email;
        this.telefone = telefone;
        this.cep = cep;
        this.estado = estado;
        this.cidade = cidade;
        this.bairro = bairro;
        this.endereco = endereco;
        this.nacionalidade = nacionalidade;
        this.endereco_web = endereco_web;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getEndereco_web() {
        return endereco_web;
    }

    public void setEndereco_web(String endereco_web) {
        this.endereco_web = endereco_web;
    }

}
