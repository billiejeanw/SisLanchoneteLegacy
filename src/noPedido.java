public class noPedido {

    Pedido pedido;
    noPedido proximo;

    public noPedido(Pedido pedido){
        this.pedido = pedido;
        this.proximo = null;
    }
}
