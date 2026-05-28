/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

/**
 *
 * @author Luan yudi
 */
public class Cartao_LuanYudi extends Pagamento_LuanYudi{
    private String nome;
    private String bandeira;
    private String numero;

    public Cartao_LuanYudi(String nome, String bandeira, String numero) {
        super("Cartão");
        this.nome = nome;
        this.bandeira = bandeira;
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    @Override
    public float calcularTaxa(float valorBase){
        return 0.02f * valorBase;
    }
    
    @Override 
    public String toString(){
        return "Pagamento com Cartao\nNome: " + nome + "\nBandeira: " + bandeira + "\nNumero: " + numero;
    }
}
