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
public class ImovelFactory_LuanYudi {
    public static Imovel_LuanYudi criarCasa(int codigoImovel, String endereco, LocalDate dataConstrucao, float areaTotal, 
                                   float areaConstruida, int qtdDormitorios, int qtdBanheiros, int qtdVagasGaragem, 
                                   float valorIPTU, float valorVenda, float valorAluguel) {
        return new CasaResidencial_LuanYudi(codigoImovel, endereco, dataConstrucao, areaTotal, areaConstruida, qtdDormitorios, 
                                   qtdBanheiros, qtdVagasGaragem, valorIPTU, valorVenda, valorAluguel);
    }

    public static Imovel_LuanYudi criarPredio(int andar, float valorCondominio, int codigoImovel, String endereco, 
                                   LocalDate dataConstrucao, float areaTotal, float areaConstruida, int qtdDormitorios, 
                                   int qtdBanheiros, int qtdVagasGaragem, float valorIPTU, float valorVenda, float valorAluguel) {
        return new PredioResidencial_LuanYudi(andar, valorCondominio, codigoImovel, endereco, dataConstrucao, areaTotal, 
                                   areaConstruida, qtdDormitorios,qtdBanheiros,qtdVagasGaragem, valorIPTU, valorVenda, 
                                   valorAluguel);
    }

    public static Imovel_LuanYudi criarComercial(float taxaImpostoFederal, int codigoImovel, String endereco, 
                                   LocalDate dataConstrucao, float areaTotal, float areaConstruida, int qtdDormitorios, 
                                   int qtdBanheiros, int qtdVagasGaragem, float valorIPTU, float valorVenda, float valorAluguel) {
        return new Comercial_LuanYudi(taxaImpostoFederal, codigoImovel, endereco, dataConstrucao, areaTotal, areaConstruida, 
                                   qtdDormitorios, qtdBanheiros, qtdVagasGaragem, valorIPTU, valorVenda, valorAluguel);
    } 
}
