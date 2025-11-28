package br.com.softwarehouse.model;

public class Contratante {
    private int idContratante;
    private String nome;
    private String cnpj;
    private String telefone;
    private String email;
    // Atributos

    // setters e setters
    public int getIdContratante() { return idContratante; }
    public void setIdContratante(int idContratante) { this.idContratante = idContratante; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    // Métodos
}
