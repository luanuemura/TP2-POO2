/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

/**
 *
 * @author Luan yudi
 */
public class SeguroSimples_LuanYudi implements Seguro_LuanYudi{
    private int codigoSeguro ;
    private String nomeSeguradora;
    private String tipo;
    private String descricao;
    private float valor;

    public SeguroSimples_LuanYudi(int codigoSeguro, String nomeSegurado, String tipo, String descricao, float valor) {
        this.codigoSeguro = codigoSeguro;
        this.nomeSeguradora = nomeSegurado;
        this.tipo = tipo;
        this.descricao = descricao;
        this.valor = valor;
    }
    
    @Override
    public int getCodigoSeguro() {
        return codigoSeguro;
    }

    public void setCodigoSeguro(int codigoSeguro) {
        this.codigoSeguro = codigoSeguro;
    }

    @Override
    public String getNomeSeguradora() {
        return nomeSeguradora;
    }

    public void setNomeSegurado(String nomeSegurado) {
        this.nomeSeguradora = nomeSegurado;
    }

    @Override
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }
    
    @Override
    public String toString(){
        return "Seguro \nCodigo do Seguro: " + codigoSeguro +
                "\nNome da Seguradora: " + nomeSeguradora +
                "\nTipo: " + tipo +
                "\nDescricao: " + descricao +
                "\nValor: " + valor;
    }
}
