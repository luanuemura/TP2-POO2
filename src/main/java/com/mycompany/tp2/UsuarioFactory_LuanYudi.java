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
public class UsuarioFactory_LuanYudi {
    public static Cliente_LuanYudi criarCliente(LocalDate dataCadastro, int CodigoUsuario, String nome, String cpf, String rg, LocalDate dataNascimento, String endereco, String cep, String telefone, String email) {
        return new Cliente_LuanYudi(dataCadastro, CodigoUsuario, nome, cpf, rg, dataNascimento, endereco, cep, telefone, email);
    }
    
    public static Corretor_LuanYudi criarCorretor(String creci, float salario, String pis, LocalDate dataAdmissao, int CodigoUsuario, String nome, String cpf, String rg, LocalDate dataNascimento, String endereco, String cep, String telefone, String email){
        return new Corretor_LuanYudi(creci, salario, pis, dataAdmissao, CodigoUsuario, nome, cpf, rg, dataNascimento, endereco, cep, telefone, email);
    }
}
