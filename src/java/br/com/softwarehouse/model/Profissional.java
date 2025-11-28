package br.com.softwarehouse.model;

public class Profissional {
    private int idProfissional;
    private String nome;
    private String especialidade;
    private String senioridade;
    private double valorHora;
    // Atributos

    // getters e setters
    public int getIdProfissional() { return idProfissional; }
    public void setIdProfissional(int idProfissional) { this.idProfissional = idProfissional; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getSenioridade() { return senioridade; }
    public void setSenioridade(String senioridade) { this.senioridade = senioridade; }
    public double getValorHora() { return valorHora; }
    public void setValorHora(double valorHora) { this.valorHora = valorHora; }
    // Métodos
}