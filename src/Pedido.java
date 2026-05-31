public class Pedido {

    int numero;                //aq cria os espaços ond vai guardar os dados/valores.
    String nomeCliente;
    String descricao;
    double valorTotal;
    String status;

    public Pedido(int numero, String nomeCliente, String descricao, double valorTotal){
        this.numero = numero;
        this.nomeCliente = nomeCliente;
        this.descricao = descricao;            //aqui puxa os dados/valores que vem do pedido e que vem acima.
        this.valorTotal = valorTotal;
        this.status = "Pendente";
    }

    public void mostrarPedido(){
        IO.println("Numero do Pedido: " + this.numero);
        IO.println("Cliente: " + nomeCliente);
        IO.println("Pedido: " + descricao);                   //aq vai mostrar os dados/valores que vem do pedido.
        IO.println("Valor Total: " + valorTotal);
        IO.println("Status: " + status);
    }
}
