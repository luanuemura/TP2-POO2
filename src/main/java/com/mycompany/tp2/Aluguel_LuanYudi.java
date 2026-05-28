/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Luan yudi
 */
public class Aluguel_LuanYudi {
    private int codigoAluguel;
    private Cliente_LuanYudi cliente;
    private Corretor_LuanYudi corretor;
    private Imovel_LuanYudi imovel;
    private LocalDate dataAluguel;
    private LocalDate dataDevolucao;
    private LocalDate dataPagamentoMensal;
    private float valorTotalAluguel;
    private Pagamento_LuanYudi formaPagamento;
    private List<Seguro_LuanYudi> segurosContratados;
    private boolean finalizado;
    private boolean pago;

    public Aluguel_LuanYudi(int codigoAluguel, Cliente_LuanYudi cliente, Corretor_LuanYudi corretor, Imovel_LuanYudi imovel, LocalDate dataAluguel, LocalDate dataDevolucao, LocalDate dataPagamentoMensal, float valorTotalAluguel, Pagamento_LuanYudi formaPagamento, ArrayList<SeguroSimples_LuanYudi> segurosContratados, boolean finalizado, boolean pago) {
        this.codigoAluguel = codigoAluguel;
        this.cliente = cliente;
        this.corretor = corretor;
        this.imovel = imovel;
        this.dataAluguel = dataAluguel;
        this.dataDevolucao = dataDevolucao;
        this.formaPagamento = formaPagamento;
        this.segurosContratados = new ArrayList<>();
        this.finalizado = false;
        this.pago = false;
        calcularValorTotal();
    }

    public int getCodigoAluguel() {
        return codigoAluguel;
    }

    public void setCodigoAluguel(int codigoAluguel) {
        this.codigoAluguel = codigoAluguel;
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

    public LocalDate getDataAluguel() {
        return dataAluguel;
    }

    public void setDataAluguel(LocalDate dataAluguel) {
        this.dataAluguel = dataAluguel;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public LocalDate getDataPagamentoMensal() {
        return dataPagamentoMensal;
    }

    public void setDataPagamentoMensal(LocalDate dataPagamentoMensal) {
        this.dataPagamentoMensal = dataPagamentoMensal;
    }

    public float getValorTotalAluguel() {
        return valorTotalAluguel;
    }

    public void setValorTotalAluguel(float valorTotalAluguel) {
        this.valorTotalAluguel = valorTotalAluguel;
    }

    public Pagamento_LuanYudi getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(Pagamento_LuanYudi formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public List<Seguro_LuanYudi> getSegurosContratados() {
        return segurosContratados;
    }

    public void setSegurosContratados(ArrayList<Seguro_LuanYudi> segurosContratados) {
        this.segurosContratados = segurosContratados;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }

    public boolean isPago() {
        return pago;
    }

    public void setPago(boolean pago) {
        this.pago = pago;
    }
    
    public void adicionarSeguro(Seguro_LuanYudi s){
        segurosContratados.add(s);
        calcularValorTotal();
    }
    
    public float calcularValorTotal(){
        float base = imovel.getValorAluguel();
        float somaSeguros = 0f;
        for (Seguro_LuanYudi s : segurosContratados) somaSeguros += s.getValor();
        float taxa = formaPagamento == null ? 0f : formaPagamento.calcularTaxa(base + somaSeguros);
        this.valorTotalAluguel = base + somaSeguros + taxa;
        return valorTotalAluguel;
    }
    
    public Boolean possuiSeguro() {
        return !segurosContratados.isEmpty();
    }

    public Boolean verificarAtraso() {
        if (dataPagamentoMensal == null) return false;
        LocalDate hoje = LocalDate.now();
        return hoje.isAfter(dataPagamentoMensal);
    }

    @Override
    public String toString() {
        return "Aluguel \nCodigo do Aluguel: " + codigoAluguel +
               "\nCliente: " + cliente +
               "\nCorretor: " + corretor +
               "\nImovel: " + imovel +
               "\nData do Aluguel: " + dataAluguel +
               "\nData da Devolucao: " + dataDevolucao +
               "\nValor Total do Aluguel: " + valorTotalAluguel +
               "\nForma de Pagamento: " + formaPagamento +
               "\nSeguro: " + possuiSeguro() +
               "\nFinalizado: " + finalizado +
               "\nPago: " + pago;               
    }
    
}
