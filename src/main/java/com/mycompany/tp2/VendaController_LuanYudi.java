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
public class VendaController_LuanYudi {
    private Imobiliaria_LuanYudi sistema = Imobiliaria_LuanYudi.getInstance();
    private int contador = 1;

    public Venda_LuanYudi registrarVenda(Cliente_LuanYudi cliente, Corretor_LuanYudi corretor, Imovel_LuanYudi imovel,
                                LocalDate dataVenda, Pagamento_LuanYudi pagamento) {
        if (!(pagamento instanceof Cartao_LuanYudi)) {
            throw new IllegalArgumentException("Venda só aceita pagamento por cartão.");
        }
        Venda_LuanYudi v = new Venda_LuanYudi(contador++, cliente, corretor, imovel, dataVenda, pagamento, false);
        v.calcularValorTotal();
        sistema.cadastrarVenda(v);
        return v;
    }
}
