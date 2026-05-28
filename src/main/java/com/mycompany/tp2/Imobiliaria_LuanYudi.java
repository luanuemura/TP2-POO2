package com.mycompany.tp2;

import java.util.ArrayList;

/**
 *
 * @author Luan yudi
 */
public class Imobiliaria_LuanYudi {

    //SINGLETON
    private static Imobiliaria_LuanYudi instance;

    public static synchronized Imobiliaria_LuanYudi getInstance() {
        if (instance == null) {
            instance = new Imobiliaria_LuanYudi();
        }
        return instance;
    }
    
    private String nome;
    private String endereco;
    private ArrayList<Aluguel_LuanYudi> alugueis;
    private ArrayList<Venda_LuanYudi> vendas;
    private ArrayList<Imovel_LuanYudi> imoveis;
    private ArrayList<Cliente_LuanYudi> clientes;
    private ArrayList<Corretor_LuanYudi> corretores;
    private ArrayList<SeguroSimples_LuanYudi> seguros;
    private Configuracao_LuanYudi configurao;
    private int proximoCodigoAluguel = 1;
    private int proximoCodigoVenda = 1;

    // OBSERVER
    private ArrayList<Runnable> observers = new ArrayList<>();

    public void registrarObserver(Runnable r) {
        observers.add(r);
    }

    public void removerObserver(Runnable r) {
        observers.remove(r);
    }

    private void notificarObservers() {
        for (Runnable r : observers) {
            r.run();
        }
    }

    private Imobiliaria_LuanYudi() {
        this.nome = "";
        this.endereco = "";
        this.clientes = new ArrayList<>();
        this.corretores = new ArrayList<>();
        this.imoveis = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.alugueis = new ArrayList<>();
        this.seguros = new ArrayList<>();
        this.configurao = null;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public ArrayList<Aluguel_LuanYudi> getAlugueis() { return alugueis; }
    public void setAlugueis(ArrayList<Aluguel_LuanYudi> alugueis) {
        this.alugueis = alugueis;
        notificarObservers();
    }

    public ArrayList<Venda_LuanYudi> getVendas() { return vendas; }
    public void setVendas(ArrayList<Venda_LuanYudi> vendas) {
        this.vendas = vendas;
        notificarObservers();
    }

    public ArrayList<Imovel_LuanYudi> getImoveis() { return imoveis; }
    public void setImoveis(ArrayList<Imovel_LuanYudi> imoveis) {
        this.imoveis = imoveis;
        notificarObservers();
    }

    public ArrayList<Cliente_LuanYudi> getClientes() { return clientes; }
    public void setClientes(ArrayList<Cliente_LuanYudi> clientes) {
        this.clientes = clientes;
        notificarObservers();
    }

    public ArrayList<Corretor_LuanYudi> getCorretores() { return corretores; }
    public void setCorretores(ArrayList<Corretor_LuanYudi> corretores) {
        this.corretores = corretores;
        notificarObservers();
    }

    public ArrayList<SeguroSimples_LuanYudi> getSeguros() { return seguros; }
    public void setSeguros(ArrayList<SeguroSimples_LuanYudi> seguros) {
        this.seguros = seguros;
        notificarObservers();
    }

    public Configuracao_LuanYudi getConfigurao() { return configurao; }
    public void setConfigurao(Configuracao_LuanYudi configurao) { this.configurao = configurao; }

    //MÉTODOS DE CADASTRO
    public void cadastrarImovel(Imovel_LuanYudi imovel) {
        imoveis.add(imovel);
        notificarObservers();
    }

    public void cadastrarCliente(Cliente_LuanYudi c) {
        clientes.add(c);
        notificarObservers();
    }

    public void cadastrarCorretor(Corretor_LuanYudi c) {
        corretores.add(c);
        notificarObservers();
    }

    public void cadastrarAluguel(Aluguel_LuanYudi a) {
        alugueis.add(a);
        notificarObservers();
    }

    public void cadastrarVenda(Venda_LuanYudi v) {
        vendas.add(v);
        notificarObservers();
    }

    public void cadastrarSeguro(SeguroSimples_LuanYudi s) {
        seguros.add(s);
        notificarObservers();
    }
    
    // RELATÓRIOS ORIGINAIS
    public void listarTodosImoveis() {
        for (Imovel_LuanYudi imovel : imoveis) {
            System.out.println(imovel);
            System.out.println("----------------------------");
        }
    }

    public ArrayList<Imovel_LuanYudi> listarCasas() {
        ArrayList<Imovel_LuanYudi> casas = new ArrayList<>();
        for (Imovel_LuanYudi imovel : imoveis)
            if (imovel instanceof CasaResidencial_LuanYudi) casas.add(imovel);
        return casas;
    }

    public ArrayList<Imovel_LuanYudi> listarPredios() {
        ArrayList<Imovel_LuanYudi> predios = new ArrayList<>();
        for (Imovel_LuanYudi imovel : imoveis)
            if (imovel instanceof PredioResidencial_LuanYudi) predios.add(imovel);
        return predios;
    }

    public ArrayList<Imovel_LuanYudi> listarComercial() {
        ArrayList<Imovel_LuanYudi> comerciais = new ArrayList<>();
        for (Imovel_LuanYudi imovel : imoveis)
            if (imovel instanceof Comercial_LuanYudi) comerciais.add(imovel);
        return comerciais;
    }

    public void listarDisponiveisParaLocacao() {
        for (Imovel_LuanYudi imovel : imoveis)
            if (imovel.isParaAluguel() && imovel.isDisponivel())
                System.out.println(imovel + "\n----------------------------");
    }

    public void listarAlugados() {
        for (Imovel_LuanYudi imovel : imoveis)
            if (imovel.isParaAluguel() && !imovel.isDisponivel())
                System.out.println(imovel + "\n----------------------------");
    }

    public void listarParaVenda() {
        for (Imovel_LuanYudi imovel : imoveis)
            if (imovel.isParaVenda() && imovel.isDisponivel())
                System.out.println(imovel + "\n----------------------------");
    }

    public void listarVendidos() {
        for (Imovel_LuanYudi imovel : imoveis)
            if (imovel.isParaVenda() && !imovel.isDisponivel())
                System.out.println(imovel + "\n----------------------------");
    }

    public ArrayList<Imovel_LuanYudi> listarComAtraso() {
        ArrayList<Imovel_LuanYudi> atrasados = new ArrayList<>();
        for (Aluguel_LuanYudi aluguel : alugueis)
            if (aluguel.verificarAtraso())
                atrasados.add(aluguel.getImovel());
        return atrasados;
    }

    public ArrayList<Imovel_LuanYudi> listarImoveisAlugadosPor(Cliente_LuanYudi cliente) {
        ArrayList<Imovel_LuanYudi> imoveisAlugados = new ArrayList<>();
        for (Aluguel_LuanYudi aluguel : alugueis)
            if (aluguel.getCliente().equals(cliente))
                imoveisAlugados.add(aluguel.getImovel());
        return imoveisAlugados;
    }

    public ArrayList<Imovel_LuanYudi> listarImoveisCompradosPor(Cliente_LuanYudi cliente) {
        ArrayList<Imovel_LuanYudi> imoveisComprados = new ArrayList<>();
        for (Venda_LuanYudi venda : vendas)
            if (venda.getCliente().equals(cliente))
                imoveisComprados.add(venda.getImovel());
        return imoveisComprados;
    }

    public void listarCorretores() {
        for (Usuario_LuanYudi corretor : corretores)
            System.out.println(corretor + "\n----------------------------");
    }

    public void listarClientes() {
        for (Usuario_LuanYudi cliente : clientes)
            System.out.println(cliente + "\n----------------------------");
    }

    public ArrayList<Cliente_LuanYudi> listarClientesComAtraso() {
        ArrayList<Cliente_LuanYudi> clientesAtrasados = new ArrayList<>();
        for (Aluguel_LuanYudi aluguel : alugueis) {
            if (aluguel.verificarAtraso()) {
                Cliente_LuanYudi cliente = aluguel.getCliente();
                if (!clientesAtrasados.contains(cliente))
                    clientesAtrasados.add(cliente);
            }
        }
        return clientesAtrasados;
    }

    public ArrayList<Aluguel_LuanYudi> listarAlugueisFinalizados() {
        ArrayList<Aluguel_LuanYudi> finalizados = new ArrayList<>();
        for (Aluguel_LuanYudi aluguel : alugueis)
            if (aluguel.isFinalizado())
                finalizados.add(aluguel);
        return finalizados;
    }

    public ArrayList<Aluguel_LuanYudi> listarAlugueisAtivos() {
        ArrayList<Aluguel_LuanYudi> ativos = new ArrayList<>();
        for (Aluguel_LuanYudi aluguel : alugueis)
            if (!aluguel.isFinalizado())
                ativos.add(aluguel);
        return ativos;
    }

    public void listarVendas() {
        for (Venda_LuanYudi venda : vendas)
            System.out.println(venda + "\n----------------------------");
    }

    public float listarVendasPorMes(int mes, int ano) {
        float totalLucro = 0;
        for (Venda_LuanYudi v : vendas) {
            if (v.getDataVenda().getMonthValue() == mes && v.getDataVenda().getYear() == ano) {
                totalLucro += v.getValorTotalVenda();
                System.out.println(v);
            }
        }
        System.out.println("Lucro total do mes: R$ " + totalLucro);
        return totalLucro;
    }

    public void listarSeguros() {
        for (SeguroSimples_LuanYudi seguro : seguros)
            System.out.println(seguro + "\n----------------------------");
    }

    public void carregarSegurosPadrao() {
        seguros.add(new SeguroSimples_LuanYudi(1, "Pontuar", "Roubo", "Cobertura contra roubo e furto", 200f));
        seguros.add(new SeguroSimples_LuanYudi(2, "Pontuar", "Incendio", "Cobertura contra incendio", 300f));
        seguros.add(new SeguroSimples_LuanYudi(3, "Pontuar", "Desastres Naturais", "Cobertura contra enchente, granizo, etc.", 400f));
        seguros.add(new SeguroSimples_LuanYudi(4, "Pontuar", "Completo", "Cobertura total", 700f));
        notificarObservers();
    }

    public SeguroSimples_LuanYudi buscarSeguroPorCodigo(int codigo) {
        for (SeguroSimples_LuanYudi s : seguros)
            if (s.getCodigoSeguro() == codigo) return s;
        return null;
    }

    public Cliente_LuanYudi buscarClientePorCpf(String cpf) {
        for (Cliente_LuanYudi c : clientes)
            if (c.getCpf().equalsIgnoreCase(cpf)) return c;
        return null;
    }

    public Corretor_LuanYudi buscarCorretorPorCpf(String cpf) {
        for (Corretor_LuanYudi c : corretores)
            if (c.getCpf().equalsIgnoreCase(cpf)) return c;
        return null;
    }

    public Imovel_LuanYudi buscarImovelPorCodigo(int codigo) {
        for (Imovel_LuanYudi i : imoveis)
            if (i.getCodigoImovel() == codigo) return i;
        return null;
    }

    public Venda_LuanYudi buscarVendaPorCodigo(int codigo) {
        for (Venda_LuanYudi v : vendas)
            if (v.getCodigoVenda() == codigo) return v;
        return null;
    }

    public int gerarCodigoAluguel() {
        return proximoCodigoAluguel++;
    }

    public int gerarCodigoVenda() {
        return proximoCodigoVenda++;
    }
}
