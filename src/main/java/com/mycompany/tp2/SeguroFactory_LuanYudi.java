/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

/**
 *
 * @author Luan yudi
 */
public class SeguroFactory_LuanYudi {
    public static SeguroSimples_LuanYudi criarSeguroSimples(int id, String seguradora, String tipo, String descricao, float valor) {
        return new SeguroSimples_LuanYudi(id, seguradora, tipo, descricao, valor);
    }
}
