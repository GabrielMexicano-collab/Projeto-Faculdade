

import java.util.Scanner;
import java.util.Formatter;
import java.io.File;
import java.io.FileNotFoundException;

public class Produto {

    static int codigo[] = new int[100];
    static String sabor[] = new String[100];
    static double preco[] = new double[100];
    static double custo[] = new double[100];

    static int estoq[] = new int[100];
    static int entr[] = new int[100];
    static int saidas[] = new int[100];

    static int quant = 0;

    public static void cadastrar(Scanner sc) {

        if (quant >= 100) {
            System.out.println("Limite de produtos atingido!");
        } else {

            codigo[quant] = quant + 1;

            sc.nextLine();

            System.out.print("Digite o sabor: ");
            sabor[quant] = sc.nextLine();

            System.out.print("Digite o preco de venda: R$ ");
            preco[quant] = sc.nextDouble();

            System.out.print("Digite o custo por unidade: R$ ");
            custo[quant] = sc.nextDouble();

            System.out.print("Digite a quantidade inicial do estoque: ");
            estoq[quant] = sc.nextInt();

            entr[quant] = estoq[quant];
            saidas[quant] = 0;

            if (preco[quant] < 0 || custo[quant] < 0 ||
                estoq[quant] < 0) {

                System.out.println("Valores invalidos. Produto nao cadastrado!");

                estoq[quant] = 0;
                entr[quant] = 0;
                saidas[quant] = 0;

            } else {

                quant++;

                salvar();

                System.out.println("Produto cadastrado com sucesso!");
            }
        }
    }

    public static void listar() {

    System.out.println("\n========== PRODUTOS CADASTRADOS ==========");

    System.out.printf("%-10s %-30s %15s%n",
        "Codigo", "Produtos", "Valor");

    System.out.println("-----------------------------------------------");

    for (int i = 0; i < quant; i++) {

        System.out.printf("%-10d %-30s R$ %10.2f%n",
            codigo[i],
            sabor[i],
            preco[i]);
    }

    System.out.println("-----------------------------------------------");
    }

    public static int buscarIndice(int cod) {

        int indice = -1;

        for (int i = 0; i < quant; i++) {

            if (codigo[i] == cod) {
                indice = i;
            }
        }

        return indice;
    }

    public static void entradaEstoque(Scanner sc) {

        listar();

        System.out.print("\nDigite o codigo do produto: ");
        int cod = sc.nextInt();

        int indice = buscarIndice(cod);

        if (indice == -1) {

            System.out.println("Produto nao encontrado!");

        } else {

            System.out.print("Quantidade que deseja adicionar: ");
            int qtd = sc.nextInt();

            if (qtd > 0) {

                estoq[indice] += qtd;
                entr[indice] += qtd;

                salvar();

                System.out.println("Estoque atualizado!");

            } else {

                System.out.println("Quantidade invalida!");
            }
        }
    }

    public static void salvar() {

        try {

            Formatter arquivo = new Formatter("produtos.txt");

            for (int i = 0; i < quant; i++) {

                arquivo.format("%d;%s;%.2f;%.2f;%d;%d;%d%n",
                    codigo[i],
                    sabor[i],
                    preco[i],
                    custo[i],
                    estoq[i],
                    entr[i],
                    saidas[i]);
            }

            arquivo.close();

        } catch (FileNotFoundException e) {

            System.out.println("Erro ao salvar produtos!");
        }
    }

    public static void carregar() {

        try {

            Scanner arquivo = new Scanner(new File("produtos.txt"));

            while (arquivo.hasNextLine() && quant < 100) {

                String linha = arquivo.nextLine();
                String dados[] = linha.split(";");

                if (dados.length >= 3) {

                    codigo[quant] = Integer.parseInt(dados[0]);
                    sabor[quant] = dados[1];  
                    preco[quant] = Double.parseDouble(dados[2].replace(",", "."));

                    if (dados.length >= 7) {

                        custo[quant] = Double.parseDouble(dados[3].replace(",", "."));
                        estoq[quant] = Integer.parseInt(dados[4]);
                        entr[quant] = Integer.parseInt(dados[5]);
                        saidas[quant] = Integer.parseInt(dados[6]);

                    } else {

                        custo[quant] = 0;
                        estoq[quant] = 0;
                        entr[quant] = 0;
                        saidas[quant] = 0;
                    }

                    quant++;
                }
            }

            arquivo.close();

        } catch (FileNotFoundException e) {

            System.out.println("Arquivo de produtos ainda nao existe.");
        }
    }
}
