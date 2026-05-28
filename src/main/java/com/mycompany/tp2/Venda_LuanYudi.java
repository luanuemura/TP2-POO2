/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

import java.time.LocalDate;

/**
 *
 * @author Luan yudi
 */
public class Venda_LuanYudi {
    private int codigoVenda;
    private Cliente_LuanYudi cliente;
    private Corretor_LuanYudi corretor;
    private Imovel_LuanYudi imovel;
    private LocalDate dataVenda;
    private float ValorTotalVenda;
    private Pagamento_LuanYudi formaPagamento;
    private Boolean finalizada;

    public Venda_LuanYudi(int codigoVenda, Cliente_LuanYudi cliente, Corretor_LuanYudi corretor, Imovel_LuanYudi imovel, LocalDate dataVenda, Pagamento_LuanYudi formaPagamento, Boolean finalizada) {
        this.codigoVenda = codigoVenda;
        this.cliente = cliente;
        this.corretor = corretor;
        this.imovel = imovel;
        this.dataVenda = dataVenda;
        this.formaPagamento = formaPagamento;
        this.finalizada = finalizada;
        calcularValorTotal();
    }

    public int getCodigoVenda() {
        return codigoVenda;
    }

    public void setCodigoVenda(int codigoVenda) {
        this.codigoVenda = codigoVenda;
    }

    public Cliente_LuanYudi getCliente() {
        return cliente;
    }

    public void setCliente(Cliente_LuanYudi cliente) {
        this.cliente = cliente;
    }

    public Corretor_LuanYudi getCorretor() {
        return corretor;
    }

    public void setCorretor(Corretor_LuanYudi corretor) {
        this.corretor = corretor;
    }

    public Imovel_LuanYudi getImovel() {
        return imovel;
    }

    public void setImovel(Imovel_LuanYudi imovel) {
        this.imovel = imovel;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    public float getValorTotalVenda() {
        return ValorTotalVenda;
    }

    public void setValorTotalVenda(float ValorTotalVenda) {
        this.ValorTotalVenda = ValorTotalVenda;
    }

    public Pagamento_LuanYudi getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(Pagamento_LuanYudi formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
    
    public float calcularValorTotal() {
        float base = imovel.getValorVenda();
        float taxa = formaPagamento == null ? 0f : formaPagamento.calcularTaxa(base);
        this.ValorTotalVenda = base + taxa;
        return ValorTotalVenda;
    }

    public Boolean getFinalizada() {
        return finalizada;
    }

    public void setFinalizada(Boolean finalizada) {
        this.finalizada = finalizada;
    }
    
    @Override
    public String toString(){
        return "Venda \nCodigo da Venda: " + codigoVenda +
                "\nCliente: " + cliente +
                "\nCorretor: " + corretor +
                "\nImovel: " + imovel +
                "\nData da Venda: " + dataVenda +
                "\nValor Total da Venda: " + ValorTotalVenda +
                "\nPagamento: " + formaPagamento +
                "\nFinalizada: " + finalizada;
    }
    
}
