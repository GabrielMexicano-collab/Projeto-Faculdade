
import java.util.Scanner;

public class Pastelaria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Produto.carregar();
        Pagamento.carregar();
        Pedido.carregar();

        int opcao;

        do {

            System.out.println("\n===== PASTELARIA FACIL =====");

            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Entrada de estoque");
            System.out.println("4 - Relatorio de estoque");
            System.out.println("5 - Registrar pedido");
            System.out.println("6 - Listar pedidos");
            System.out.println("7 - Cadastrar forma de pagamento");
            System.out.println("8 - Listar formas de pagamento");
            System.out.println("9 - Relatorio de vendas");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha uma opcao: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    Produto.cadastrar(sc);
                    break;

                case 2:
                    Produto.listar();
                    break;

                case 3:
                    Produto.entradaEstoque(sc);
                    break;

                case 4:
                    Relatorio.estoque();
                    break;

                case 5:
                    Pedido.cadastrar(sc);
                    break;

                case 6:
                    Pedido.listar();
                    break;

                case 7:
                    Pagamento.cadastrar(sc);
                    break;

                case 8:
                    Pagamento.listar();
                    break;

                case 9:
                    Relatorio.vendas();
                    break;

                case 0:
                    System.out.println("Sistema encerrado!");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
