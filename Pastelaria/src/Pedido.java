
import java.util.Scanner;
import java.util.Formatter;
import java.io.File;
import java.io.FileNotFoundException;

public class Pedido {

    static int numero[] = new int[500];
    static int codProd[][] = new int[500][100];
    static String sabor[][] = new String[500][100];
    static int qtd[][] = new int[500][100];
    static double valUnit[][] = new double[500][100];
    static double custUnit[][] = new double[500][100];
    static double total[][] = new double[500][100];
    static String pag[] = new String[500];
    static int intPorPed[] = new int[500];
    static int quant = 0;
    static int ultNum = 0;

    public static void cadastrar(Scanner sc) {
        if (quant >= 500) {
            System.out.println("Limite de pedidos atingido!");
        } else {

            int cod;
            int indice;
            int qtdProd;
            int itens = 0;
            int codTemp[] = new int[100];
            int qtdTemp[] = new int[100];
            int indTemp[] = new int[100];
            double totPedido = 0;

            System.out.println("\n===== NOVO PEDIDO =====");
            Produto.listar();

            System.out.println("\nDigite 0 para finalizar a escolha dos sabores.");
            do {

                System.out.print("\nCodigo do produto: ");
                cod = sc.nextInt();
                if (cod != 0) {
                    indice = Produto.buscarIndice(cod);
                    if (indice == -1) {
                        System.out.println("Produto nao encontrado!");
                    } else {
                        System.out.print("Quantidade desejada: ");
                        qtdProd = sc.nextInt();

                        int quatEscol = qtdProd;
                        for (int i = 0; i < itens; i++) {
                            if (indTemp[i] == indice) {
                                quatEscol += qtdTemp[i];
                            }
                        }
                        if (qtdProd <= 0) {
                            System.out.println("Quantidade invalida!");

                        } else if (quatEscol > Produto.estoq[indice]) {
                            System.out.println("Estoque insuficiente!");
                            System.out.println("Disponivel: " + Produto.estoq[indice]);

                        } else if (itens < 100) {
                            indTemp[itens] = indice;
                            codTemp[itens] = cod;
                            qtdTemp[itens] = qtdProd;

                            itens++;

                            System.out.println("Produto adicionado ao pedido!");
                        }
                    }
                }

            } while (cod != 0);

            if (itens > 0) {
                String forma = "";

                while (forma.equals("")) {
                    forma = Pagamento.escolher(sc);
                }

                ultNum++;
                numero[quant] = ultNum;
                pag[quant] = forma;

                for (int i = 0; i < itens; i++) {
                    int pos = indTemp[i];
                    codProd[quant][i] = codTemp[i];
                    sabor[quant][i] = Produto.sabor[pos];
                    qtd[quant][i] = qtdTemp[i];
                    valUnit[quant][i] = Produto.preco[pos];
                    custUnit[quant][i] = Produto.custo[pos];
                    total[quant][i] = Produto.preco[pos] * qtdTemp[i];
                    totPedido += total[quant][i];
                    Produto.estoq[pos] -= qtdTemp[i];
                    Produto.saidas[pos] += qtdTemp[i];
                }

                intPorPed[quant] = itens;
                quant++;

                Produto.salvar();
                salvar();

                System.out.println("\nPedido registrado com sucesso!");
                System.out.println("Numero do pedido: " + ultNum);
                System.out.println("Pagamento: " + forma);
                System.out.printf("Total: R$ %.2f%n", totPedido);

            } else {
                System.out.println("Pedido nao registrado!");
            }
        }
    }

    public static void listar() {

        System.out.println("\n===== PEDIDOS REGISTRADOS =====");
        double totVendas = 0;

        for (int i = 0; i < quant; i++) {
            double totPed = 0;

            System.out.println("\nPedido: " + numero[i]);
            System.out.println("Pagamento: " + pag[i]);

            for (int j = 0; j < intPorPed[i]; j++) {
                System.out.println("\nSabor: " + sabor[i][j]);
                System.out.println("Quantidade: " + qtd[i][j]);

                System.out.printf("Valor unitario: R$ %.2f%n", valUnit[i][j]);
                System.out.printf("Subtotal: R$ %.2f%n", total[i][j]);

                totPed += total[i][j];
            }
            System.out.printf("Total do pedido: R$ %.2f%n", totPed);
            totVendas += totPed;
        }

        System.out.println("\n==============================");
        System.out.printf("TOTAL DE VENDAS: R$ %.2f%n", totVendas);
    }

    public static void salvar() {

        try {
            Formatter arquivo = new Formatter("pedidos.txt");

            for (int i = 0; i < quant; i++) {
                for (int j = 0; j < intPorPed[i]; j++) {
                    arquivo.format("%d;%d;%s;%d;%.2f;%.2f;%s;%.2f%n", numero[i], codProd[i][j],sabor[i][j], 
                    qtd[i][j], valUnit[i][j], total[i][j], pag[i], custUnit[i][j]);
                }
            }
            arquivo.close();
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao salvar pedidos!");
        }
    }

    public static void carregar() {

        try {
            Scanner arquivo = new Scanner(new File("pedidos.txt"));

            while (arquivo.hasNextLine()) {
                String linha = arquivo.nextLine();
                String dados[] = linha.split(";");

                if (dados.length >= 6) {
                    int num = Integer.parseInt(dados[0]);
                    if (quant == 0 ||
                        numero[quant - 1] != num) {
                        if (quant >= 500) {
                            break;
                        }
                        numero[quant] = num;
                        intPorPed[quant] = 0;
                        pag[quant] = "Nao informado";
                        quant++;
                    }

                    int posPedido = quant - 1;
                    int posItem = intPorPed[posPedido];

                    if (posItem < 100) {
                        codProd[posPedido][posItem] = Integer.parseInt(dados[1]);
                        sabor[posPedido][posItem] = dados[2];
                        qtd[posPedido][posItem] = Integer.parseInt(dados[3]);
                        valUnit[posPedido][posItem] = Double.parseDouble(dados[4]);
                        total[posPedido][posItem] = Double.parseDouble(dados[5]);

                        if (dados.length >= 7) {
                            pag[posPedido] = dados[6];
                        }
                        if (dados.length >= 8) {
                            custUnit[posPedido][posItem] = Double.parseDouble(dados[7]);
                        } else {
                            custUnit[posPedido][posItem] = 0;
                        }
                        intPorPed[posPedido]++;
                        if (num > ultNum) {
                            ultNum = num;
                        }
                    }
                }
            }
            arquivo.close();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de pedidos ainda nao existe.");
        }
    }
}


