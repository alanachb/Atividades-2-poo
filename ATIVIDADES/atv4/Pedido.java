package atv4;

import java.util.ArrayList;

public class Pedido {
    public ArrayList<ItemPedido> itens;

    public Pedido() {
        itens = new ArrayList<>();
    }


    public class ItemPedido {
       public String produto;
        public int quantidade;
        public double precoUnitario;

        public ItemPedido(String produto, int quantidade, double precoUnitario) {
            this.produto = produto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public double valor() {
            return quantidade * precoUnitario;
        }

        public String getProduto() {
            return produto;
        }
    }

    public void adicionarItem(String produto, int quantidade, double precoUnitario) {
        itens.add(new ItemPedido(produto, quantidade, precoUnitario));
    }

    public void removerItem(String produto) {
        itens.removeIf(i -> i.getProduto().equals(produto));
    }

    public double valorTotal() {
        double total = 0.0;
        for (ItemPedido i : itens) {
            total += i.valor();
        }
        return total;
    }
}