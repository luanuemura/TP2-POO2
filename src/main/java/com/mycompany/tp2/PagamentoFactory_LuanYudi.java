/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

/**
 *
 * @author Luan yudi
 */
public class PagamentoFactory_LuanYudi {
    public static Pagamento_LuanYudi criarPagamentoDinheiro() {
        return new Dinheiro_LuanYudi();
    }
    public static Pagamento_LuanYudi criarPagamentoCartao(String nome, String bandeira, String numero) {
        return new Cartao_LuanYudi(nome, bandeira, numero);
    }
}
