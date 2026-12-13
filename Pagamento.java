
import java.util.Scanner;
import java.util.Formatter;
import java.io.File;
import java.io.FileNotFoundException;

public class Pagamento {

    static String tipo[] = new String[30];
    static int quant = 0;

    public static void carregar() {

        try {

            Scanner arquivo = new Scanner(new File("pagamentos.txt"));

            while (arquivo.hasNextLine() && quant < 30) {

                tipo[quant] = arquivo.nextLine();

                if (!tipo[quant].equals("")) {
                    quant++;
                }
            }

            arquivo.close();

        } catch (FileNotFoundException e) {

            tipo[0] = "Dinheiro";
            tipo[1] = "Pix";
            tipo[2] = "Cartao de Debito";
            tipo[3] = "Cartao de Credito";

            quant = 4;

            salvar();
        }
    }

    public static void listar() {

        System.out.println("\n===== FORMAS DE PAGAMENTO =====");

        for (int i = 0; i < quant; i++) {

            System.out.println((i + 1) + " - " + tipo[i]);
        }
    }

    public static void cadastrar(Scanner sc) {

        System.out.print("Digite a nova forma de pagamento: ");
        String novo = sc.nextLine();

        if (novo.equals("") || novo.contains(";")) {
            System.out.println("Nome invalido!");
        } else {
            int existe = 0;
            for (int i = 0; i < quant; i++) {
                if (tipo[i].equalsIgnoreCase(novo)) {
                    existe = 1;
                }
            }
            if (existe == 0) {
                tipo[quant] = novo;
                quant++;

                salvar();

                System.out.println("Forma de pagamento cadastrada!");

            } else {

                System.out.println("Essa forma de pagamento ja existe!");
            }
        }
    }

    public static String escolher(Scanner sc) {

        listar();

        System.out.print("\nEscolha a forma de pagamento: ");
        int opcao = sc.nextInt();

        if (opcao >= 1 && opcao <= quant) {

            return tipo[opcao - 1];

        } else {

            System.out.println("Opcao invalida!");
            return "";
        }
    }

    public static void salvar() {

        try {

            Formatter arquivo = new Formatter("pagamentos.txt");

            for (int i = 0; i < quant; i++) {

                arquivo.format("%s%n", tipo[i]);
            }

            arquivo.close();

        } catch (FileNotFoundException e) {

            System.out.println("Erro ao salvar formas de pagamento!");
        }
    }
}

