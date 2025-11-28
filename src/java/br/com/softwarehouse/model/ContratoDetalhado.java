package br.com.softwarehouse.model;

import java.sql.Date;

public class ContratoDetalhado {
    private int idContrato;
    private Date dataInicio;
    private Date dataFim;
    private double valorTotal;
    private String nomeContratante;
    private String nomeProfissional;
    private String nomeServico;
    // Atributos

    // getters e setters
    public int getIdContrato() { return idContrato; }
    public void setIdContrato(int idContrato) { this.idContrato = idContrato; }

    public Date getDataInicio() { return dataInicio; }
    public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }

    public Date getDataFim() { return dataFim; }
    public void setDataFim(Date dataFim) { this.dataFim = dataFim; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public String getNomeContratante() { return nomeContratante; }
    public void setNomeContratante(String nomeContratante) { this.nomeContratante = nomeContratante; }

    public String getNomeProfissional() { return nomeProfissional; }
    public void setNomeProfissional(String nomeProfissional) { this.nomeProfissional = nomeProfissional; }

    public String getNomeServico() { return nomeServico; }
    public void setNomeServico(String nomeServico) { this.nomeServico = nomeServico; }
    // Métodos
}