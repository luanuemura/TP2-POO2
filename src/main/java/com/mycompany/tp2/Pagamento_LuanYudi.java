/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

/**
 *
 * @author Luan yudi
 */
public abstract class Pagamento_LuanYudi {
    protected String tipoPagamento;
    
    public Pagamento_LuanYudi(String tipoPagamento){
        this.tipoPagamento = tipoPagamento;
    }
    
    public abstract float calcularTaxa(float valorBase);
    public String getTipoPagamento(){return tipoPagamento;}
    
    @Override
    public abstract String toString();
}
