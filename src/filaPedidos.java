public class filaPedidos {

    private noPedido inicio;
    private noPedido fim;

    public filaPedidos() {
        inicio = null;
        fim = null;
    }

    public void addPedido(Pedido pedido) {
        noPedido novo = new noPedido(pedido);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        IO.println("Pedido adicionado com sucesso!");
    }

    public void atenderPedido() {
        if (inicio == null) {
            IO.println("Nao tem pedidos na fila.");
            return;
        }

        Pedido pedidoAtendido = inicio.pedido;
        pedidoAtendido.status = "Entregue";

        IO.println("Pedido Atendido");
        pedidoAtendido.mostrarPedido();

        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

    }

    public void mostrarProximoPedido() {
        if (inicio == null) {
            IO.println("Nao tem pedidos na fila.");
        } else {
            IO.println("Proximo pedido:");
            inicio.pedido.mostrarPedido();
        }
    }

    public void listarPedidos(){
        if (inicio == null) {
            IO.println("Nao tem pedidos na fila.");
            return;
        }

        noPedido atual = inicio;
        IO.println("Lista de Pedidos:");

        while (atual != null) {
            atual.pedido.mostrarPedido();
            atual = atual.proximo;
        }
    }
}
