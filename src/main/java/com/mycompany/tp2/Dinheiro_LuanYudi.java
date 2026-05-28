/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

/**
 *
 * @author Luan yudi
 */
public class Dinheiro_LuanYudi extends Pagamento_LuanYudi{

    public Dinheiro_LuanYudi() {
        super("Dinheiro");
    }
    
    @Override
    public float calcularTaxa(float valorBase){
        return 0f;
    }
    
    @Override
    public String toString() {
        return "Pagamento em Dinheiro";
    }
}
