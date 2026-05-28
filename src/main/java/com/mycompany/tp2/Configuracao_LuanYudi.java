package com.mycompany.tp2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Configuracao_LuanYudi {

    private static Configuracao_LuanYudi instancia;

    private String arquivoAlugueis;
    private String arquivoVendas;
    private String arquivoImoveis;
    private String arquivoClientes;
    private String arquivoCorretores;
    private String arquivoSeguros;

    private Configuracao_LuanYudi() {}

    public static Configuracao_LuanYudi getInstancia() {
        if (instancia == null) instancia = new Configuracao_LuanYudi();
        return instancia;
    }

    //setters para nomes de arquivo
    public void setArquivoAlugueis(String arquivo) { this.arquivoAlugueis = arquivo; }
    public void setArquivoVendas(String arquivo) { this.arquivoVendas = arquivo; }
    public void setArquivoImoveis(String arquivo) { this.arquivoImoveis = arquivo; }
    public void setArquivoClientes(String arquivo) { this.arquivoClientes = arquivo; }
    public void setArquivoCorretores(String arquivo) { this.arquivoCorretores = arquivo; }
    public void setArquivoSeguros(String arquivo) { this.arquivoSeguros = arquivo; }

    // salvar listas (usa toString() das classes) 
    private void salvarLista(String nomeArquivo, List<?> lista) {
        if (nomeArquivo == null || lista == null) return;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (Object o : lista) {
                bw.write(o.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar " + nomeArquivo + ": " + e.getMessage());
        }
    }

    public void salvarTodosDados(Imobiliaria_LuanYudi imo) {
        salvarLista(arquivoImoveis, imo.getImoveis());
        salvarLista(arquivoClientes, imo.getClientes());
        salvarLista(arquivoCorretores, imo.getCorretores());
        salvarLista(arquivoSeguros, imo.getSeguros());
        salvarLista(arquivoAlugueis, imo.getAlugueis());
        salvarLista(arquivoVendas, imo.getVendas());
        System.out.println("Dados salvos com sucesso!");
    }

    public void salvarNaPasta(String pasta, Imobiliaria_LuanYudi imo) {
        try { Files.createDirectories(Path.of(pasta)); }
        catch (IOException e) { System.out.println("Erro ao criar pasta: " + e.getMessage()); }

        salvarLista(pasta + "/" + arquivoImoveis, imo.getImoveis());
        salvarLista(pasta + "/" + arquivoClientes, imo.getClientes());
        salvarLista(pasta + "/" + arquivoCorretores, imo.getCorretores());
        salvarLista(pasta + "/" + arquivoSeguros, imo.getSeguros());
        salvarLista(pasta + "/" + arquivoAlugueis, imo.getAlugueis());
        salvarLista(pasta + "/" + arquivoVendas, imo.getVendas());

        System.out.println("Dados salvos na pasta com sucesso!");
    }

    // CARREGAMENTO GERAL
    public void carregarDePasta(String pasta, Imobiliaria_LuanYudi imo) {
        try {
            // carrega em ordem de dependência
            ArrayList<Cliente_LuanYudi> clientes = (arquivoClientes != null)
                    ? carregarClientes(pasta + "/" + arquivoClientes) : new ArrayList<>();
            imo.setClientes(clientes);

            ArrayList<Corretor_LuanYudi> corretores = (arquivoCorretores != null)
                    ? carregarCorretores(pasta + "/" + arquivoCorretores) : new ArrayList<>();
            imo.setCorretores(corretores);

            ArrayList<Imovel_LuanYudi> imoveis = (arquivoImoveis != null)
                    ? carregarImoveis(pasta + "/" + arquivoImoveis) : new ArrayList<>();
            imo.setImoveis(imoveis);

            ArrayList<SeguroSimples_LuanYudi> seguros = (arquivoSeguros != null)
                    ? carregarSeguros(pasta + "/" + arquivoSeguros) : new ArrayList<>();
            imo.setSeguros(seguros);

            // vendas e alugueis dependem dos objetos anteriores
            ArrayList<Venda_LuanYudi> vendas = (arquivoVendas != null)
                    ? carregarVendas(pasta + "/" + arquivoVendas, clientes, corretores, imoveis) : new ArrayList<>();
            imo.setVendas(vendas);

            ArrayList<Aluguel_LuanYudi> alugueis = (arquivoAlugueis != null)
                    ? carregarAlugueis(pasta + "/" + arquivoAlugueis, clientes, corretores, imoveis, seguros) : new ArrayList<>();
            imo.setAlugueis(alugueis);

            System.out.println("Dados carregados com sucesso da pasta: " + pasta);
        } catch (Exception e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
        }
    }

    // lê bloco de linhas até próximo cabeçalho
    private List<List<String>> splitBlocksByHeader(String arquivo, String headerToken) throws IOException {
        List<List<String>> blocks = new ArrayList<>();
        Path p = Path.of(arquivo);
        if (!Files.exists(p)) return blocks;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            List<String> current = null;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;
                // início de bloco
                if (linha.equalsIgnoreCase(headerToken) || linha.equalsIgnoreCase(headerToken.trim())) {
                    if (current != null && !current.isEmpty()) blocks.add(current);
                    current = new ArrayList<>();
                    continue;
                }
                if (current == null) continue; // ignorar até achar um cabeçalho
                current.add(linha);
            }
            if (current != null && !current.isEmpty()) blocks.add(current);
        }
        return blocks;
    }

    private String valueOfLine(List<String> block, String chave) {
        for (String l : block) {
            int idx = l.indexOf(':');
            if (idx <= 0) continue;
            String key = l.substring(0, idx).trim();
            if (key.equalsIgnoreCase(chave)) {
                return l.substring(idx + 1).trim();
            }
        }
        return null;
    }

    // CARREGAR CLIENTES
    private ArrayList<Cliente_LuanYudi> carregarClientes(String arquivo) {
        ArrayList<Cliente_LuanYudi> lista = new ArrayList<>();
        try {
            List<List<String>> blocks = splitBlocksByHeader(arquivo, "Usuario");
            for (List<String> b : blocks) {
                try {
                    // campos esperados (conforme seu formato)
                    String codigoStr = valueOfLine(b, "Codigo do Usuario");
                    String nome = valueOfLine(b, "Nome");
                    String cpf = valueOfLine(b, "CPF");
                    String rg = valueOfLine(b, "RG");
                    String nascimentoStr = valueOfLine(b, "Data de Nascimento");
                    String endereco = valueOfLine(b, "Endereco");
                    String cep = valueOfLine(b, "CEP");
                    String telefone = valueOfLine(b, "Telefone");
                    String email = valueOfLine(b, "Email");
                    String dataCadastroStr = valueOfLine(b, "Data de Cadastro");

                    int codigo = codigoStr != null ? Integer.parseInt(codigoStr) : 0;
                    LocalDate nascimento = nascimentoStr != null ? LocalDate.parse(nascimentoStr) : LocalDate.now();
                    LocalDate dataCadastro = dataCadastroStr != null ? LocalDate.parse(dataCadastroStr) : LocalDate.now();

                    Cliente_LuanYudi c = UsuarioFactory_LuanYudi.criarCliente(
                            dataCadastro, codigo, nome == null ? "" : nome,
                            cpf == null ? "" : cpf,
                            rg == null ? "" : rg,
                            nascimento,
                            endereco == null ? "" : endereco,
                            cep == null ? "" : cep,
                            telefone == null ? "" : telefone,
                            email == null ? "" : email
                    );

                    lista.add(c);
                } catch (Exception ex) {
                    System.out.println("Erro ao parsear bloco cliente: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Arquivo clientes não encontrado ou erro de leitura: " + e.getMessage());
        }
        return lista;
    }

    // CARREGAR CORRETORES
    private ArrayList<Corretor_LuanYudi> carregarCorretores(String arquivo) {
        ArrayList<Corretor_LuanYudi> lista = new ArrayList<>();
        try {
            List<List<String>> blocks = splitBlocksByHeader(arquivo, "Usuario");
            for (List<String> b : blocks) {
                try {
                    String codigoStr = valueOfLine(b, "Codigo do Usuario");
                    String nome = valueOfLine(b, "Nome");
                    String cpf = valueOfLine(b, "CPF");
                    String rg = valueOfLine(b, "RG");
                    String nascimentoStr = valueOfLine(b, "Data de Nascimento");
                    String endereco = valueOfLine(b, "Endereco");
                    String cep = valueOfLine(b, "CEP");
                    String telefone = valueOfLine(b, "Telefone");
                    String email = valueOfLine(b, "Email");

                    String creci = valueOfLine(b, "CRECI");
                    String salarioStr = valueOfLine(b, "Salario");
                    String pis = valueOfLine(b, "PIS");
                    String admissaoStr = valueOfLine(b, "Data de Admissao");

                    int codigo = codigoStr != null ? Integer.parseInt(codigoStr) : 0;
                    LocalDate nascimento = nascimentoStr != null ? LocalDate.parse(nascimentoStr) : LocalDate.now();
                    LocalDate admissao = admissaoStr != null ? LocalDate.parse(admissaoStr) : LocalDate.now();
                    float salario = 0f;
                    if (salarioStr != null && !salarioStr.isBlank()) {
                        salario = Float.parseFloat(salarioStr.replace(",", "."));
                    }

                    Corretor_LuanYudi c = UsuarioFactory_LuanYudi.criarCorretor(
                            creci == null ? "" : creci,
                            salario,
                            pis == null ? "" : pis,
                            admissao,
                            codigo,
                            nome == null ? "" : nome,
                            cpf == null ? "" : cpf,
                            rg == null ? "" : rg,
                            nascimento,
                            endereco == null ? "" : endereco,
                            cep == null ? "" : cep,
                            telefone == null ? "" : telefone,
                            email == null ? "" : email
                    );

                    lista.add(c);
                } catch (Exception ex) {
                    System.out.println("Erro ao parsear bloco corretor: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Arquivo corretores não encontrado ou erro de leitura: " + e.getMessage());
        }
        return lista;
    }
    // CARREGAR IMÓVEIS
    private ArrayList<Imovel_LuanYudi> carregarImoveis(String arquivo) {
        ArrayList<Imovel_LuanYudi> lista = new ArrayList<>();
        try {
            List<List<String>> blocks = splitBlocksByHeader(arquivo, "Imovel");
            if (blocks.isEmpty()) {               
                List<String> lines = Files.readAllLines(Path.of(arquivo));
                List<String> current = null;
                String tipoDetectado = null;
                for (String l : lines) {
                    String t = l.trim();
                    if (t.equalsIgnoreCase("Imovel") || t.equalsIgnoreCase("Casa") || t.equalsIgnoreCase("Predio") || t.equalsIgnoreCase("Comercial")) {
                        if (current != null && !current.isEmpty()) {
                            // processa bloco anterior
                            blocks.add(new ArrayList<>(current));
                        }
                        current = new ArrayList<>();
                        // guardar "Tipo: ..." manualmente no início do bloco
                        current.add("Tipo: " + (t.equalsIgnoreCase("Casa") ? "Casa Residencial" :
                                               t.equalsIgnoreCase("Predio") ? "Predio Residencial" : "Comercial"));
                        continue;
                    }
                    if (current != null) current.add(t);
                }
                if (current != null && !current.isEmpty()) blocks.add(current);
            }

            for (List<String> b : blocks) {
                try {
                    // detecta tipo preferencialmente via campo "Tipo"
                    String tipo = valueOfLine(b, "Tipo");
                    if (tipo == null) {
                        // inferir: se existe "Andar" então prédio; se existe "Taxa Imposto Federal" então comercial; senão casa
                        boolean hasAndar = b.stream().anyMatch(s -> s.toLowerCase().contains("andar"));
                        boolean hasTaxa = b.stream().anyMatch(s -> s.toLowerCase().contains("taxa"));
                        if (hasAndar) tipo = "Predio Residencial";
                        else if (hasTaxa) tipo = "Comercial";
                        else tipo = "Casa Residencial";
                    }

                    String codigoStr = valueOfLine(b, "Codigo");
                    if (codigoStr == null) codigoStr = valueOfLine(b, "Codigo do Imovel");
                    int codigo = codigoStr != null ? Integer.parseInt(codigoStr) : 0;

                    String endereco = valueOfLine(b, "Endereco");
                    String dataConstr = valueOfLine(b, "Data de Construcao");
                    LocalDate dataConstrucao = dataConstr != null ? LocalDate.parse(dataConstr) : LocalDate.now();

                    float areaTotal = Float.parseFloat( valueOfLine(b, "Area Total") != null ? valueOfLine(b, "Area Total") : "0" );
                    float areaConstruida = Float.parseFloat( valueOfLine(b, "Area Construida") != null ? valueOfLine(b, "Area Construida") : "0" );
                    int dormitorios = Integer.parseInt( valueOfLine(b, "Dormitorios") != null ? valueOfLine(b, "Dormitorios") : "0" );
                    int banheiros = Integer.parseInt( valueOfLine(b, "Banheiros") != null ? valueOfLine(b, "Banheiros") : "0" );
                    int vagas = Integer.parseInt( valueOfLine(b, "Vagas Garagem") != null ? valueOfLine(b, "Vagas Garagem") :
                                                  (valueOfLine(b, "Vagas") != null ? valueOfLine(b, "Vagas") : "0") );
                    float valorIPTU = Float.parseFloat( valueOfLine(b, "Valor IPTU") != null ? valueOfLine(b, "Valor IPTU") : "0" );
                    float valorVenda = Float.parseFloat( valueOfLine(b, "Valor Venda") != null ? valueOfLine(b, "Valor Venda") : "0" );
                    float valorAluguel = Float.parseFloat( valueOfLine(b, "Valor Aluguel") != null ? valueOfLine(b, "Valor Aluguel") : "0" );

                    Imovel_LuanYudi im = null;
                    if (tipo.toLowerCase().contains("casa")) {
                        im = ImovelFactory_LuanYudi.criarCasa(codigo, endereco == null ? "" : endereco, dataConstrucao,
                                areaTotal, areaConstruida, dormitorios, banheiros, vagas, valorIPTU, valorVenda, valorAluguel);
                    } else if (tipo.toLowerCase().contains("predio")) {
                        String andarStr = valueOfLine(b, "Andar");
                        String condStr = valueOfLine(b, "Valor Condominio");
                        int andar = andarStr != null ? Integer.parseInt(andarStr) : 0;
                        float cond = condStr != null ? Float.parseFloat(condStr.replace(",", ".")) : 0f;
                        im = ImovelFactory_LuanYudi.criarPredio(andar, cond, codigo, endereco == null ? "" : endereco, dataConstrucao,
                                areaTotal, areaConstruida, dormitorios, banheiros, vagas, valorIPTU, valorVenda, valorAluguel);
                    } else { // comercial
                        String taxaStr = valueOfLine(b, "Taxa Imposto Federal");
                        float taxa = taxaStr != null ? Float.parseFloat(taxaStr.replace(",", ".")) : 0f;
                        im = ImovelFactory_LuanYudi.criarComercial(taxa, codigo, endereco == null ? "" : endereco, dataConstrucao,
                                areaTotal, areaConstruida, dormitorios, banheiros, vagas, valorIPTU, valorVenda, valorAluguel);
                    }

                    if (im != null) lista.add(im);
                } catch (Exception ex) {
                    System.out.println("Erro ao parsear bloco imovel: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Arquivo imoveis não encontrado ou erro de leitura: " + e.getMessage());
        }
        return lista;
    }

    // CARREGAR SEGUROS
    private ArrayList<SeguroSimples_LuanYudi> carregarSeguros(String arquivo) {
        ArrayList<SeguroSimples_LuanYudi> lista = new ArrayList<>();
        try {
            List<List<String>> blocks = splitBlocksByHeader(arquivo, "Seguro");
            for (List<String> b : blocks) {
                try {
                    String codigoStr = valueOfLine(b, "Codigo");
                    String seguradora = valueOfLine(b, "Seguradora");
                    String tipo = valueOfLine(b, "Tipo");
                    String desc = valueOfLine(b, "Descricao");
                    String valorStr = valueOfLine(b, "Valor");

                    int codigo = codigoStr != null ? Integer.parseInt(codigoStr) : 0;
                    float valor = valorStr != null ? Float.parseFloat(valorStr.replace(",", ".")) : 0f;

                    SeguroSimples_LuanYudi s = SeguroFactory_LuanYudi.criarSeguroSimples(codigo, seguradora == null ? "" : seguradora,
                            tipo == null ? "" : tipo, desc == null ? "" : desc, valor);
                    lista.add(s);
                } catch (Exception ex) {
                    System.out.println("Erro ao parsear bloco seguro: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Arquivo seguros não encontrado ou erro de leitura: " + e.getMessage());
        }
        return lista;
    }

    // CARREGAR VENDAS
    private ArrayList<Venda_LuanYudi> carregarVendas(String arquivo,
                                                     ArrayList<Cliente_LuanYudi> clientes,
                                                     ArrayList<Corretor_LuanYudi> corretores,
                                                     ArrayList<Imovel_LuanYudi> imoveis) {
        ArrayList<Venda_LuanYudi> lista = new ArrayList<>();
        try {
            List<List<String>> blocks = splitBlocksByHeader(arquivo, "Venda");
            for (List<String> b : blocks) {
                try {
                    String codigoStr = valueOfLine(b, "Codigo");
                    if (codigoStr == null) codigoStr = valueOfLine(b, "Codigo Venda");
                    int codigo = codigoStr != null ? Integer.parseInt(codigoStr) : 0;

                    String clienteNome = valueOfLine(b, "Cliente");
                    String corretorNome = valueOfLine(b, "Corretor");
                    String codImovelStr = valueOfLine(b, "Imovel Codigo");
                    if (codImovelStr == null) codImovelStr = valueOfLine(b, "Codigo do Imovel");
                    int codImovel = codImovelStr != null ? Integer.parseInt(codImovelStr) : 0;

                    String dataVendaStr = valueOfLine(b, "Data Venda");
                    LocalDate dataVenda = dataVendaStr != null ? LocalDate.parse(dataVendaStr) : LocalDate.now();

                    String valorStr = valueOfLine(b, "Valor Total");
                    float valor = valorStr != null ? Float.parseFloat(valorStr.replace(",", ".")) : 0f;

                    String pagamentoStr = valueOfLine(b, "Pagamento");
                    String finalizadaStr = valueOfLine(b, "Finalizada");
                    boolean finalizada = finalizadaStr != null ? Boolean.parseBoolean(finalizadaStr) : false;

                    // busca por nome
                    Cliente_LuanYudi cli = null;
                    if (clienteNome != null) {
                        for (Cliente_LuanYudi c : clientes) if (c.getNome().equalsIgnoreCase(clienteNome)) { cli = c; break; }
                    }
                    Corretor_LuanYudi cor = null;
                    if (corretorNome != null) {
                        for (Corretor_LuanYudi c : corretores) if (c.getNome().equalsIgnoreCase(corretorNome)) { cor = c; break; }
                    }
                    Imovel_LuanYudi im = null;
                    for (Imovel_LuanYudi iv : imoveis) if (iv.getCodigoImovel() == codImovel) { im = iv; break; }

                    Pagamento_LuanYudi pag;
                    if (pagamentoStr != null && pagamentoStr.toLowerCase().contains("cart")) {
                        // criar cartão 
                        pag = PagamentoFactory_LuanYudi.criarPagamentoCartao("", "", "");
                    } else {
                        pag = PagamentoFactory_LuanYudi.criarPagamentoDinheiro();
                    }

                    Venda_LuanYudi v = new Venda_LuanYudi(codigo, cli, cor, im, dataVenda, pag, finalizada);
                    lista.add(v);
                } catch (Exception ex) {
                    System.out.println("Erro ao parsear bloco venda: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Arquivo vendas não encontrado ou erro de leitura: " + e.getMessage());
        }
        return lista;
    }

    // CARREGAR ALUGUÉIS
    private ArrayList<Aluguel_LuanYudi> carregarAlugueis(String arquivo,
                                                         ArrayList<Cliente_LuanYudi> clientes,
                                                         ArrayList<Corretor_LuanYudi> corretores,
                                                         ArrayList<Imovel_LuanYudi> imoveis,
                                                         ArrayList<SeguroSimples_LuanYudi> seguros) {
        ArrayList<Aluguel_LuanYudi> lista = new ArrayList<>();
        try {
            List<List<String>> blocks = splitBlocksByHeader(arquivo, "Aluguel");
            for (List<String> b : blocks) {
                try {
                    String codigoStr = valueOfLine(b, "Codigo");
                    if (codigoStr == null) codigoStr = valueOfLine(b, "Codigo Aluguel");
                    int codigo = codigoStr != null ? Integer.parseInt(codigoStr) : 0;

                    String clienteNome = valueOfLine(b, "Cliente");
                    String corretorNome = valueOfLine(b, "Corretor");
                    String codImovelStr = valueOfLine(b, "Imovel Codigo");
                    if (codImovelStr == null) codImovelStr = valueOfLine(b, "Codigo do Imovel");
                    int codImovel = codImovelStr != null ? Integer.parseInt(codImovelStr) : 0;

                    String dataAlugStr = valueOfLine(b, "Data Aluguel");
                    String dataDevStr = valueOfLine(b, "Data Devolucao");
                    String dataPagStr = valueOfLine(b, "Data Pagamento Mensal");
                    LocalDate dataAlug = dataAlugStr != null ? LocalDate.parse(dataAlugStr) : LocalDate.now();
                    LocalDate dataDev = dataDevStr != null ? LocalDate.parse(dataDevStr) : LocalDate.now();
                    LocalDate dataPag = dataPagStr != null ? LocalDate.parse(dataPagStr) : LocalDate.now();

                    String valorStr = valueOfLine(b, "Valor Total");
                    float valor = valorStr != null ? Float.parseFloat(valorStr.replace(",", ".")) : 0f;

                    String formaStr = valueOfLine(b, "Forma Pagamento");
                    String segurosStr = valueOfLine(b, "Seguro(s)");
                    if (segurosStr == null) segurosStr = valueOfLine(b, "Seguros");

                    String finalizadoStr = valueOfLine(b, "Finalizado");
                    String pagoStr = valueOfLine(b, "Pago");
                    boolean finalizado = finalizadoStr != null ? Boolean.parseBoolean(finalizadoStr) : false;
                    boolean pago = pagoStr != null ? Boolean.parseBoolean(pagoStr) : false;

                    // buscar por nome (confirmado)
                    Cliente_LuanYudi cli = null;
                    if (clienteNome != null) for (Cliente_LuanYudi c : clientes) if (c.getNome().equalsIgnoreCase(clienteNome)) { cli = c; break; }

                    Corretor_LuanYudi cor = null;
                    if (corretorNome != null) for (Corretor_LuanYudi c : corretores) if (c.getNome().equalsIgnoreCase(corretorNome)) { cor = c; break; }

                    Imovel_LuanYudi im = null;
                    for (Imovel_LuanYudi iv : imoveis) if (iv.getCodigoImovel() == codImovel) { im = iv; break; }

                    // seguros: podem vir "1", "1,2", "1, 2" ou vazio
                    ArrayList<SeguroSimples_LuanYudi> segs = new ArrayList<>();
                    if (segurosStr != null && !segurosStr.isBlank()) {
                        String cleaned = segurosStr.replaceAll("\\s+", ""); // remove espaços
                        String[] parts = cleaned.split(",");
                        for (String part : parts) {
                            if (part.isBlank()) continue;
                            try {
                                int sid = Integer.parseInt(part);
                                for (SeguroSimples_LuanYudi s : seguros) if (s.getCodigoSeguro() == sid) { segs.add(s); break; }
                            } catch (NumberFormatException ignored) {}
                        }
                    }

                    Pagamento_LuanYudi pag;
                    if (formaStr != null && formaStr.toLowerCase().contains("cart")) {
                        pag = PagamentoFactory_LuanYudi.criarPagamentoCartao("", "", "");
                    } else {
                        pag = PagamentoFactory_LuanYudi.criarPagamentoDinheiro();
                    }

                    Aluguel_LuanYudi a = new Aluguel_LuanYudi(
                            codigo, cli, cor, im,
                            dataAlug, dataDev, dataPag,
                            valor, pag, segs, finalizado, pago
                    );

                    lista.add(a);
                } catch (Exception ex) {
                    System.out.println("Erro ao parsear bloco aluguel: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Arquivo alugueis não encontrado ou erro de leitura: " + e.getMessage());
        }
        return lista;
    }
}
