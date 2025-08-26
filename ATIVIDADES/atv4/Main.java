package atv4;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        pedido.adicionarItem("Arroz", 2, 10.0);
        pedido.adicionarItem("Feijão", 3, 7.5);
        pedido.adicionarItem("Macarrão", 1, 5.0);

        pedido.removerItem("Feijão");

        System.out.println("Valor total do pedido: " + pedido.valorTotal());
    }
}