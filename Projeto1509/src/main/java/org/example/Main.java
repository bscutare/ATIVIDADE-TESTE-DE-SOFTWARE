package org.example;

public class Main {
    public static void main(String[] args) {

        Pedido pedido = new Pedido();
        pedido.setValorItens(180.0);
        pedido.setFrete(25.0);
        pedido.setCupom(true);
        pedido.setExpirado(false);
        pedido.setDesconto(60.0);
        pedido.setEletronico(true);

        RegrasNegocio regras = new RegrasNegocio();
        double totalCalculado = regras.calcularPedido(pedido);

        System.out.println("Total calculado: R$ " + totalCalculado);

    }
}