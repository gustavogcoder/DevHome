package br.com.softwarehouse.model;

import java.sql.Date;

public class Contrato {
    private int idContrato;
    private int idContratante;
    private int idProfissional; 
    private int idServico;      
    private Date dataInicio;
    private Date dataFim;
    private double valorTotal;
    // Atributos

    // getters e setters
    public int getIdContrato() { return idContrato; }
    public void setIdContrato(int idContrato) { this.idContrato = idContrato; }
    
    public int getIdContratante() { return idContratante; }
    public void setIdContratante(int idContratante) { this.idContratante = idContratante; }
    
    public int getIdProfissional() { return idProfissional; }
    public void setIdProfissional(int idProfissional) { this.idProfissional = idProfissional; }
    
    public int getIdServico() { return idServico; }
    public void setIdServico(int idServico) { this.idServico = idServico; }
    
    public Date getDataInicio() { return dataInicio; }
    public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }
    
    public Date getDataFim() { return dataFim; }
    public void setDataFim(Date dataFim) { this.dataFim = dataFim; }
    
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    // Métodos
}