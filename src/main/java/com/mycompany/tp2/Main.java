/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp2;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Luan yudi
 */
public class Main {
    private static void cadastrarCliente(Imobiliaria_LuanYudi imobiliaria, Scanner sc) {
        LocalDate hoje = LocalDate.now();

        System.out.print("Codigo: ");
        int codigo = Integer.parseInt(sc.nextLine());

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("RG: ");
        String rg = sc.nextLine();

        System.out.print("Data de nascimento (AAAA MM DD): ");
        int ano = sc.nextInt(); int mes = sc.nextInt(); int dia = sc.nextInt(); sc.nextLine();
        LocalDate nascimento = LocalDate.of(ano, mes, dia);

        System.out.print("Endereco: ");
        String endereco = sc.nextLine();

        System.out.print("CEP: ");
        String cep = sc.nextLine();

        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Cliente_LuanYudi cliente = UsuarioFactory_LuanYudi.criarCliente(
            hoje, codigo, nome, cpf, rg, nascimento, endereco, cep, telefone, email
        );

        imobiliaria.cadastrarCliente(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void cadastrarCorretor(Imobiliaria_LuanYudi imobiliaria, Scanner sc) {

        System.out.print("Codigo: ");
        int codigo = Integer.parseInt(sc.nextLine());

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("RG: ");
        String rg = sc.nextLine();

        System.out.print("Data de nascimento (AAAA MM DD): ");
        int ano = sc.nextInt(); int mes = sc.nextInt(); int dia = sc.nextInt(); sc.nextLine();
        LocalDate nascimento = LocalDate.of(ano, mes, dia);

        System.out.print("Endereco: ");
        String endereco = sc.nextLine();

        System.out.print("CEP: ");
        String cep = sc.nextLine();

        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("CRECI: ");
        String creci = sc.nextLine();

        System.out.print("Salario: ");
        float salario = Float.parseFloat(sc.nextLine());

        System.out.print("PIS: ");
        String pis = sc.nextLine();

        System.out.print("Data de admissao (AAAA MM DD): ");
        ano = sc.nextInt(); mes = sc.nextInt(); dia = sc.nextInt(); sc.nextLine();
        LocalDate admissao = LocalDate.of(ano, mes, dia);

        Corretor_LuanYudi corretor = UsuarioFactory_LuanYudi.criarCorretor(
                creci, salario, pis, admissao,
                codigo, nome, cpf, rg, nascimento, endereco, cep, telefone, email
        );

        imobiliaria.cadastrarCorretor(corretor);
        System.out.println("Corretor cadastrado com sucesso!");
    }

    private static void cadastrarImovel(Imobiliaria_LuanYudi imobiliaria, Scanner sc) {
        System.out.println("Tipo de imovel:");
        System.out.println("1. Casa");
        System.out.println("2. Predio");
        System.out.println("3. Comercial");
        System.out.print("Escolha: ");
        int tipo = Integer.parseInt(sc.nextLine());

        System.out.print("Codigo do imovel: ");
        int codigo = Integer.parseInt(sc.nextLine());

        System.out.print("Endereco: ");
        String endereco = sc.nextLine();

        System.out.print("Data de construcao (AAAA MM DD): ");
        int ano = sc.nextInt(); int mes = sc.nextInt(); int dia = sc.nextInt(); sc.nextLine();
        LocalDate construcao = LocalDate.of(ano, mes, dia);

        System.out.print("Area total: ");
        float areaTotal = Float.parseFloat(sc.nextLine());

        System.out.print("Area construida: ");
        float areaConstruida = Float.parseFloat(sc.nextLine());

        System.out.print("Dormitorios: ");
        int dorms = Integer.parseInt(sc.nextLine());

        System.out.print("Banheiros: ");
        int banheiros = Integer.parseInt(sc.nextLine());

        System.out.print("Vagas: ");
        int vagas = Integer.parseInt(sc.nextLine());

        System.out.print("Valor IPTU: ");
        float iptu = Float.parseFloat(sc.nextLine());

        System.out.print("Valor de venda: ");
        float venda = Float.parseFloat(sc.nextLine());

        System.out.print("Valor de aluguel: ");
        float aluguel = Float.parseFloat(sc.nextLine());

        Imovel_LuanYudi imovel = null;

        switch (tipo) {
            case 1 -> imovel = ImovelFactory_LuanYudi.criarCasa(
                    codigo, endereco, construcao, areaTotal, areaConstruida,
                    dorms, banheiros, vagas, iptu, venda, aluguel);

            case 2 -> {
                System.out.print("Andares: ");
                int andares = Integer.parseInt(sc.nextLine());
                System.out.print("Valor condominio: ");
                float cond = Float.parseFloat(sc.nextLine());

                imovel = ImovelFactory_LuanYudi.criarPredio(
                        andares, cond,
                        codigo, endereco, construcao, areaTotal, areaConstruida,
                        dorms, banheiros, vagas, iptu, venda, aluguel
                );
            }

            case 3 -> {
                System.out.print("Taxa imposto federal: ");
                float taxa = Float.parseFloat(sc.nextLine());

                imovel = ImovelFactory_LuanYudi.criarComercial(
                        taxa, codigo, endereco, construcao, areaTotal, areaConstruida,
                        dorms, banheiros, vagas, iptu, venda, aluguel
                );
            }
        }

        if (imovel != null) {
            imobiliaria.cadastrarImovel(imovel);
            System.out.println("Imovel cadastrado com sucesso!");
        }
    }

    private static void realizarAluguel(Imobiliaria_LuanYudi imobiliaria, Scanner sc) {

        System.out.print("CPF do cliente: ");
        Cliente_LuanYudi cliente = imobiliaria.buscarClientePorCpf(sc.nextLine());
        if (cliente == null) { System.out.println("Cliente não encontrado!"); return; }

        System.out.print("CPF do corretor: ");
        Corretor_LuanYudi corretor = imobiliaria.buscarCorretorPorCpf(sc.nextLine());
        if (corretor == null) { System.out.println("Corretor não encontrado!"); return; }

        System.out.print("Codigo do imovel: ");
        Imovel_LuanYudi imovel = imobiliaria.buscarImovelPorCodigo(Integer.parseInt(sc.nextLine()));
        if (imovel == null || !imovel.isDisponivel()) {
            System.out.println("Imovel nao encontrado ou indisponivel!");
            return;
        }

        System.out.print("Data de inicio (AAAA MM DD): ");
        int ano = sc.nextInt(); int mes = sc.nextInt(); int dia = sc.nextInt(); sc.nextLine();
        LocalDate inicio = LocalDate.of(ano, mes, dia);

        System.out.print("Data de devolucao (AAAA MM DD): ");
        ano = sc.nextInt(); mes = sc.nextInt(); dia = sc.nextInt(); sc.nextLine();
        LocalDate fim = LocalDate.of(ano, mes, dia);

        System.out.print("Data pagamento mensal (AAAA MM DD): ");
        ano = sc.nextInt(); mes = sc.nextInt(); dia = sc.nextInt(); sc.nextLine();
        LocalDate pagMensal = LocalDate.of(ano, mes, dia);

        ArrayList<SeguroSimples_LuanYudi> seguros = new ArrayList<>();

        System.out.println("Seguros disponíveis:");
        imobiliaria.getSeguros().forEach(s ->
            System.out.println(s.getCodigoSeguro() + " - " + s.getTipo() + " : R$" + s.getValor())
        );

        System.out.print("Deseja adicionar seguros? (s/n): ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            while (true) {
                System.out.print("Codigo do seguro (0 para parar): ");
                int cod = Integer.parseInt(sc.nextLine());
                if (cod == 0) break;

                SeguroSimples_LuanYudi seg = imobiliaria.buscarSeguroPorCodigo(cod);
                if (seg != null) {
                    seguros.add(seg);
                    System.out.println("Adicionado: " + seg.getTipo());
                }
            }
        }

        float valorFinal = imovel.getValorAluguel();
        for (SeguroSimples_LuanYudi s : seguros) valorFinal += s.getValor();

        System.out.print("Forma de pagamento (1=dinheiro, 2=cartao): ");
        int f = Integer.parseInt(sc.nextLine());

        Pagamento_LuanYudi pagamento =
                (f == 1) ? PagamentoFactory_LuanYudi.criarPagamentoDinheiro()
                         : PagamentoFactory_LuanYudi.criarPagamentoCartao(
                                 "Cliente", "Visa", "0000-1111-2222-3333"
                         );

        Aluguel_LuanYudi aluguel = new Aluguel_LuanYudi(
                imobiliaria.gerarCodigoAluguel(),
                cliente, corretor, imovel,
                inicio, fim, pagMensal,
                valorFinal, pagamento,
                seguros, false, false
        );

        imobiliaria.cadastrarAluguel(aluguel);
        imovel.marcarComoAlugado();
        System.out.println("Aluguel realizado com sucesso!");
    }

    private static void realizarVenda(Imobiliaria_LuanYudi imobiliaria, Scanner sc) {

        System.out.print("CPF do cliente: ");
        Cliente_LuanYudi cliente = imobiliaria.buscarClientePorCpf(sc.nextLine());
        if (cliente == null) { System.out.println("Cliente não encontrado!"); return; }

        System.out.print("CPF do corretor: ");
        Corretor_LuanYudi corretor = imobiliaria.buscarCorretorPorCpf(sc.nextLine());
        if (corretor == null) { System.out.println("Corretor não encontrado!"); return; }

        System.out.print("Codigo do imovel: ");
        Imovel_LuanYudi imovel = imobiliaria.buscarImovelPorCodigo(Integer.parseInt(sc.nextLine()));
        if (imovel == null || !imovel.isDisponivel()) {
            System.out.println("Imovel não encontrado ou indisponível!");
            return;
        }

        System.out.print("Data da venda (AAAA MM DD): ");
        int ano = sc.nextInt(); int mes = sc.nextInt(); int dia = sc.nextInt(); sc.nextLine();
        LocalDate data = LocalDate.of(ano, mes, dia);

        System.out.print("Nome no cartão: ");
        String nome = sc.nextLine();

        System.out.print("Bandeira: ");
        String bandeira = sc.nextLine();

        System.out.print("Número do cartão: ");
        String numero = sc.nextLine();

        Pagamento_LuanYudi pagamento =
                PagamentoFactory_LuanYudi.criarPagamentoCartao(nome, bandeira, numero);

        Venda_LuanYudi venda = new Venda_LuanYudi(
                imobiliaria.gerarCodigoVenda(),
                cliente, corretor, imovel,
                data, pagamento, true
        );

        imobiliaria.cadastrarVenda(venda);
        imovel.marcarComoVendido();

        System.out.println("Venda realizada com sucesso!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //inicializa SINGLETONS
        Imobiliaria_LuanYudi imobiliaria = Imobiliaria_LuanYudi.getInstance();
        Configuracao_LuanYudi config = Configuracao_LuanYudi.getInstancia();

        // define arquivos .txt
        config.setArquivoAlugueis("alugueis.txt");
        config.setArquivoVendas("vendas.txt");
        config.setArquivoImoveis("imoveis.txt");
        config.setArquivoClientes("clientes.txt");
        config.setArquivoCorretores("corretores.txt");
        config.setArquivoSeguros("seguros.txt");

        //carrega seguros padrão
        imobiliaria.carregarSegurosPadrao();

        // cadastros iniciais para testes 
        Cliente_LuanYudi cli1 = UsuarioFactory_LuanYudi.criarCliente(
                LocalDate.of(2020, 5, 10), 1, "Joao Silva",
                "12345678900", "111111111",
                LocalDate.of(1990, 5, 10),
                "Rua do Cisne, 300", "19000300",
                "999998888", "joao@hotmail.com"
        );

        Cliente_LuanYudi cli2 = UsuarioFactory_LuanYudi.criarCliente(
                LocalDate.of(2020, 5, 11), 2, "Maria Antonia",
                "13579246801", "222222222",
                LocalDate.of(1995, 10, 31),
                "Rua das Flores, 150", "19000200",
                "911112222", "maria@hotmail.com"
        );

        imobiliaria.cadastrarCliente(cli1);
        imobiliaria.cadastrarCliente(cli2);

        // corretor
        Corretor_LuanYudi cor1 = UsuarioFactory_LuanYudi.criarCorretor(
                "11111", 4000f, "2", LocalDate.of(2020, 1, 9),
                3, "Carlos Eduardo", "11122233344", "333333333",
                LocalDate.of(1995, 9, 6),
                "Rua Souza, 400", "19000400",
                "932547698", "carlos@hotmail.com"
        );

        imobiliaria.cadastrarCorretor(cor1);

        // imoveis
        Imovel_LuanYudi casa1 = new CasaResidencial_LuanYudi(
                1, "Rua das Flores, 123", LocalDate.of(2020, 5, 10),
                250f, 200f, 3, 2, 2, 1200f, 350000f, 1800f
        );

        Imovel_LuanYudi predio1 = new PredioResidencial_LuanYudi(
                3, 100000f, 2, "Av. Central, 500",
                LocalDate.of(2018, 1, 15),
                800f, 780f, 10, 20, 5,
                5000f, 1500000f, 8000f
        );

        Imovel_LuanYudi loja1 = new Comercial_LuanYudi(
                50000f, 3, "Rua do Comercio, 50",
                LocalDate.of(2015, 3, 20),
                300f, 280f, 0, 2, 1,
                2500f, 600000f, 4000f
        );

        imobiliaria.cadastrarImovel(casa1);
        imobiliaria.cadastrarImovel(predio1);
        imobiliaria.cadastrarImovel(loja1);

        // pagamento via factory
        Pagamento_LuanYudi pagamentoVenda =
                PagamentoFactory_LuanYudi.criarPagamentoCartao("Maria Souza", "Visa", "1234-5678-9012-3456");

        // aluguel inicial
        ArrayList<SeguroSimples_LuanYudi> segurosAluguel = new ArrayList<>();
        segurosAluguel.add(imobiliaria.buscarSeguroPorCodigo(1));
        segurosAluguel.add(imobiliaria.buscarSeguroPorCodigo(2));

        float valorTotalAluguel = casa1.getValorAluguel();
        for (SeguroSimples_LuanYudi s : segurosAluguel)
            valorTotalAluguel += s.getValor();

        Aluguel_LuanYudi aluguel1 = new Aluguel_LuanYudi(
                imobiliaria.gerarCodigoAluguel(),
                cli1, cor1, casa1,
                LocalDate.of(2025, 1, 10),
                LocalDate.of(2025, 12, 10),
                LocalDate.of(2025, 10, 5),
                valorTotalAluguel,
                PagamentoFactory_LuanYudi.criarPagamentoDinheiro(),
                segurosAluguel,
                false, false
        );

        imobiliaria.cadastrarAluguel(aluguel1);
        casa1.marcarComoAlugado();

        // venda inicial
        Venda_LuanYudi venda1 = new Venda_LuanYudi(
                imobiliaria.gerarCodigoVenda(),
                cli2, cor1, loja1,
                LocalDate.of(2025, 9, 20),
                pagamentoVenda,
                false
        );

        imobiliaria.cadastrarVenda(venda1);
        loja1.marcarComoVendido();

        // MENU DO SISTEMA
        int opcao;

        do {
            System.out.println("\n===== MENU IMOBILIARIA =====");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Cadastrar Corretor");
            System.out.println("3. Cadastrar Imovel");
            System.out.println("4. Realizar Aluguel");
            System.out.println("5. Realizar Venda");
            System.out.println("6. Listar todos os imoveis");
            System.out.println("7. Listar imoveis disponiveis para locacao");
            System.out.println("8. Listar imoveis alugados");
            System.out.println("9. Listar imoveis disponiveis para venda");
            System.out.println("10. Listar imoveis vendidos");
            System.out.println("11. Listar clientes com aluguel em atraso");
            System.out.println("12. Listar alugueis finalizados");
            System.out.println("13. Listar alugueis ativos");
            System.out.println("14. Listar vendas realizadas");
            System.out.println("15. Listar imoveis com atraso no pagamento");
            System.out.println("16. Salvar todos os dados");
            System.out.println("17. Carregar dados de pasta");
            System.out.println("18. Salvar dados em pasta");
            System.out.println("0. Sair");
            System.out.print("Opcao: ");

            String entrada = sc.nextLine();
            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1 -> cadastrarCliente(imobiliaria, sc);
                case 2 -> cadastrarCorretor(imobiliaria, sc);
                case 3 -> cadastrarImovel(imobiliaria, sc);
                case 4 -> realizarAluguel(imobiliaria, sc);
                case 5 -> realizarVenda(imobiliaria, sc);
                case 6 -> imobiliaria.listarTodosImoveis();
                case 7 -> imobiliaria.listarDisponiveisParaLocacao();
                case 8 -> imobiliaria.listarAlugados();
                case 9 -> imobiliaria.listarParaVenda();
                case 10 -> imobiliaria.listarVendidos();
                case 11 -> {
                    var atrasados = imobiliaria.listarClientesComAtraso();
                    if (atrasados.isEmpty()) System.out.println("Nenhum cliente com atraso.");
                    else atrasados.forEach(System.out::println);
                }
                case 12 -> {
                    var finalizados = imobiliaria.listarAlugueisFinalizados();
                    if (finalizados.isEmpty()) System.out.println("Nenhum aluguel finalizado.");
                    else finalizados.forEach(System.out::println);
                }
                case 13 -> {
                    var ativos = imobiliaria.listarAlugueisAtivos();
                    if (ativos.isEmpty()) System.out.println("Nenhum aluguel ativo.");
                    else ativos.forEach(System.out::println);
                }
                case 14 -> imobiliaria.listarVendas();
                case 15 -> {
                    var comAtraso = imobiliaria.listarComAtraso();
                    if (comAtraso.isEmpty()) System.out.println("Nenhum imovel com atraso.");
                    else comAtraso.forEach(System.out::println);
                }
                case 16 -> config.salvarTodosDados(imobiliaria);
                case 17 -> {
                    System.out.print("Pasta: ");
                    config.carregarDePasta(sc.nextLine(), imobiliaria);
                }
                case 18 -> {
                    System.out.print("Pasta: ");
                    config.salvarNaPasta(sc.nextLine(), imobiliaria);
                }
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        sc.close();
    }

}
