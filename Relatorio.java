
public class Relatorio {

    public static void estoque() {

        System.out.println("\n===== RELATORIO DE ESTOQUE =====");

        for (int i = 0; i < Produto.quant; i++) {

            double valorEstoque = Produto.estoq[i] * Produto.custo[i];

            double custoVendido = Produto.saidas[i] * Produto.custo[i];

            System.out.println("\nSabor: " + Produto.sabor[i]);

            System.out.println("Total de entradas: " + Produto.entr[i]);

            System.out.println("Total vendido: " + Produto.saidas[i]);

            System.out.println("Estoque atual: " + Produto.estoq[i]);

            System.out.printf("Valor do estoque: R$ %.2f%n",
                valorEstoque);

            System.out.printf("Custo das unidades vendidas: R$ %.2f%n",
                custoVendido);
        }
    }

    public static void vendas() {

        System.out.println("\n===== RELATORIO DE VENDAS =====");

        int totalUnidades = 0;

        double faturamento = 0;
        double custoVendas = 0;

        for (int i = 0; i < Pedido.quant; i++) {

            for (int j = 0; j < Pedido.intPorPed[i]; j++) {

                totalUnidades += Pedido.qtd[i][j];

                faturamento += Pedido.total[i][j];

                custoVendas +=
                    Pedido.custUnit[i][j] * Pedido.qtd[i][j];
            }
        }

        double resultadoBruto = faturamento - custoVendas;

        System.out.println("\nQuantidade de pedidos: " + Pedido.quant);

        System.out.println("Unidades vendidas: " + totalUnidades);

        System.out.printf("Faturamento: R$ %.2f%n", faturamento);

        System.out.printf("Custo dos produtos vendidos: R$ %.2f%n",
            custoVendas);

        System.out.printf("Resultado bruto: R$ %.2f%n",
            resultadoBruto);

        System.out.println("\n===== FORMAS DE PAGAMENTO =====");

        int maiorUso = 0;
        String maisUtilizada = "";

        for (int i = 0; i < Pagamento.quant; i++) {

            int quantidadePedidos = 0;
            double valorRecebido = 0;

            for (int j = 0; j < Pedido.quant; j++) {

                if (Pedido.pag[j].equals(Pagamento.tipo[i])) {

                    quantidadePedidos++;

                    for (int k = 0; k < Pedido.intPorPed[j]; k++) {

                        valorRecebido += Pedido.total[j][k];
                    }
                }
            }

            System.out.println("\nForma: " + Pagamento.tipo[i]);

            System.out.println("Quantidade de pedidos: " +
                quantidadePedidos);

            System.out.printf("Valor recebido: R$ %.2f%n",
                valorRecebido);

            if (quantidadePedidos > maiorUso) {

                maiorUso = quantidadePedidos;
                maisUtilizada = Pagamento.tipo[i];
            }
        }

        int pedidosAntigos = 0;
        double valorAntigo = 0;

        for (int i = 0; i < Pedido.quant; i++) {

            if (Pedido.pag[i].equals("Nao informado")) {

                pedidosAntigos++;

                for (int j = 0; j < Pedido.intPorPed[i]; j++) {

                    valorAntigo += Pedido.total[i][j];
                }
            }
        }

        if (pedidosAntigos > 0) {

            System.out.println("\nForma: Nao informado");
            System.out.println("Quantidade de pedidos: " + pedidosAntigos);

            System.out.printf("Valor recebido: R$ %.2f%n", valorAntigo);
        }

        System.out.println("\n==============================");

        if (maiorUso > 0) {

            System.out.println("Forma de pagamento mais utilizada: " +
                maisUtilizada);

            System.out.println("Quantidade de pedidos: " + maiorUso);

        } else if (pedidosAntigos > 0) {

            System.out.println("Nao ha dados suficientes para identificar " +
                "a forma mais utilizada.");

        } else {

            System.out.println("Ainda nao existem vendas registradas.");
        }
    }
}

