import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        filaPedidos f = new filaPedidos();

        int opcao;
        int numeroPedido = 1;

        do {
            IO.println("1 - Adicionar Pedido");
            IO.println("2 - Mostrar Proximo Pedido");
            IO.println("3 - Listar Pedidos");
            IO.println("4 - Atender Pedido");
            IO.println("0 - Sair");
            opcao = scan.nextInt();
            scan.nextLine();

            if (opcao == 1) {
                IO.println("Digite nome do cliente: ");
                String nome = scan.nextLine();

                IO.println("Descrição do pedido: ");
                String descricao = scan.nextLine();

                IO.println("Valor total: ");
                double valorTotal = scan.nextDouble();

                Pedido pedido = new Pedido(numeroPedido, nome, descricao, valorTotal);

                f.addPedido(pedido);
                numeroPedido++;
            } else if (opcao == 2) {
                f.mostrarProximoPedido();
            } else if (opcao == 3) {
                f.listarPedidos();
            } else if (opcao == 4) {
                f.atenderPedido();
            } else if (opcao == 0) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        scan.close();
    }
}

