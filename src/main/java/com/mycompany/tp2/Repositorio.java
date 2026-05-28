/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/**
 *
 * @author Luan yudi
 */
public class Repositorio<T> implements Iterable<T> {
    private List<T> lista = new ArrayList<>();

    public void adicionar(T obj) { lista.add(obj); }
    public void remover(T obj) { lista.remove(obj); }
    public List<T> listar() { return lista; }
    public int tamanho() { return lista.size(); }

    @Override
    public Iterator<T> iterator() { return lista.iterator(); }
}
