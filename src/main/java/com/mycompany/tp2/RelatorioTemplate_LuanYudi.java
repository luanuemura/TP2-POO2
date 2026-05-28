/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;
import java.util.List;
/**
 *
 * @author Luan yudi
 */
public abstract class RelatorioTemplate_LuanYudi implements Runnable{
    protected Imobiliaria_LuanYudi sistema = Imobiliaria_LuanYudi.getInstance();

    // Template method
    public final void gerar() {
        List<?> dados = carregarDados();
        dados = filtrar(dados);
        imprimir(dados);
    }

    protected abstract List<?> carregarDados();
    protected abstract List<?> filtrar(List<?> dados);
    protected abstract void imprimir(List<?> dados);

    // Runnable.run -> pode ser inscrito como observer
    @Override
    public void run() {
        // quando notificado, atualiza automaticamente
        gerar();
    }
}
