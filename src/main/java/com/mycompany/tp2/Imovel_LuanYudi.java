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
public class Imovel_LuanYudi {
    protected int codigoImovel;
    protected String endereco;
    protected LocalDate dataConstrucao;
    protected float areaTotal;
    protected float areaConstruida;
    protected int qtdDormitorios;
    protected int qtdBanheiros;
    protected int qtdVagasGaragem;
    protected float valorIPTU;
    protected float valorVenda;
    protected float valorAluguel;
    protected boolean disponivel;  
    protected boolean paraVenda;    
    protected boolean paraAluguel;  

    public Imovel_LuanYudi(int codigoImovel, String endereco, LocalDate dataConstrucao, float areaTotal, float areaConstruida, int qtdDormitorios, int qtdBanheiros, int qtdVagasGaragem, float valorIPTU, float valorVenda, float valorAluguel) {
        this.codigoImovel = codigoImovel;
        this.endereco = endereco;
        this.dataConstrucao = dataConstrucao;
        this.areaTotal = areaTotal;
        this.areaConstruida = areaConstruida;
        this.qtdDormitorios = qtdDormitorios;
        this.qtdBanheiros = qtdBanheiros;
        this.qtdVagasGaragem = qtdVagasGaragem;
        this.valorIPTU = valorIPTU;
        this.valorVenda = valorVenda;
        this.valorAluguel = valorAluguel;
        
        this.disponivel = true;
        this.paraVenda = true;
        this.paraAluguel = true;
    }
    
    public int getCodigoImovel() {
        return codigoImovel;
    }

    public void setCodigoImovel(int codigoImovel) {
        this.codigoImovel = codigoImovel;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public LocalDate getDataConstrucao() {
        return dataConstrucao;
    }

    public void setDataConstrucao(LocalDate dataConstrucao) {
        this.dataConstrucao = dataConstrucao;
    }

    public float getAreaTotal() {
        return areaTotal;
    }

    public void setAreaTotal(float areaTotal) {
        this.areaTotal = areaTotal;
    }
    
    public float getAreaConstruida(){
        return areaConstruida;
    }
    
    public void setAreaConstruida(float areaConstruida){
        this.areaConstruida = areaConstruida;
    }

    public int getQtdDormitorios() {
        return qtdDormitorios;
    }

    public void setQtdDormitorios(int qtdDormitorios) {
        this.qtdDormitorios = qtdDormitorios;
    }

    public int getQtdBanheiros() {
        return qtdBanheiros;
    }

    public void setQtdBanheiros(int qtdBanheiros) {
        this.qtdBanheiros = qtdBanheiros;
    }

    public int getQtdVagasGaragem() {
        return qtdVagasGaragem;
    }

    public void setQtdVagasGaragem(int qtdVagasGaragem) {
        this.qtdVagasGaragem = qtdVagasGaragem;
    }

    public float getValorIPTU() {
        return valorIPTU;
    }

    public void setValorIPTU(float valorIPTU) {
        this.valorIPTU = valorIPTU;
    }

    public float getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(float valorVenda) {
        this.valorVenda = valorVenda;
    }

    public float getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(float valorAluguel) {
        this.valorAluguel = valorAluguel;
    }
    
    public boolean isDisponivel(){ 
        return disponivel; 
    }
    
    public void setDisponivel(boolean disponivel) { 
        this.disponivel = disponivel; 
    }

    public boolean isParaVenda() { 
        return paraVenda; 
    }
    
    public void setParaVenda(boolean paraVenda) { 
        this.paraVenda = paraVenda; 
    }

    public boolean isParaAluguel() { 
        return paraAluguel; 
    }
    
    public void setParaAluguel(boolean paraAluguel) { 
        this.paraAluguel = paraAluguel; 
    }
    
    // --- Métodos utilitários ---
    public void marcarComoAlugado() {
        this.disponivel = false;
    }

    public void marcarComoVendido() {
        this.disponivel = false;
        this.paraAluguel = false;
    }

    public void liberarImovel() {
        this.disponivel = true;
    }
    
    @Override
    public String toString(){
        return "Imovel \nCodigo do Imovel: " + codigoImovel +
                "\nEndereco: " + endereco + 
                "\nData da Construcao: " + dataConstrucao +
                "\nArea Total: " + areaTotal +
                "\nArea Construida: " + areaConstruida + 
                "\nQuantidade de Dormitorios: " + qtdDormitorios + 
                "\nQuantidade de Banheiros: " + qtdBanheiros + 
                "\nQuantidade de Vagas da Garagem: " + qtdVagasGaragem +
                "\nValor do IPTU: " + valorIPTU + 
                "\nValor da Venda: " + valorVenda + 
                "\nValor do Aluguel: " + valorAluguel +
                "\nDisponivel: " + (disponivel ? "Sim" : "Não") +
                "\nPara Venda: " + (paraVenda ? "Sim" : "Não") +
                "\nPara Aluguel: " + (paraAluguel ? "Sim" : "Não");
    }
}
