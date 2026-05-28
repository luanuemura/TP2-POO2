/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;
import java.time.LocalDate;
import java.util.ArrayList;
/**
 *
 * @author Luan yudi
 */
public class AluguelController_LuanYudi {
    private Imobiliaria_LuanYudi sistema = Imobiliaria_LuanYudi.getInstance();
    private int contador = 1;

    public Aluguel_LuanYudi registrarAluguel(Cliente_LuanYudi cliente, Corretor_LuanYudi corretor, Imovel_LuanYudi imovel,
                                   LocalDate dataInicio, LocalDate dataFim, Pagamento_LuanYudi pagamento, ArrayList<SeguroSimples_LuanYudi> seguros) {
        Aluguel_LuanYudi a = new Aluguel_LuanYudi(contador++, cliente, corretor, imovel, dataInicio, dataFim, dataInicio, 0f, pagamento, new ArrayList<>(),  false, false);
        if (seguros != null) for (Seguro_LuanYudi s : seguros) a.adicionarSeguro(s);
        a.calcularValorTotal();
        sistema.cadastrarAluguel(a); // criação e persistência via sistema (creator)
        return a;
    }
}
