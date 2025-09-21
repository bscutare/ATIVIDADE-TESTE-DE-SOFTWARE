package org.example;

public class RegrasNegocio {

    private static final double tetoDesconto = 50.0;
    private static final double impostoEletronico = 0.18;
    private static final double freteGratis = 200.0;
    private static final double cashback = 0.1;

    public double calcularPedido(Pedido pedido){
        double total = 0.0;

        validar(pedido);

        total+= pedido.getValorItens();

        //IMPOSTO ELETRONICO
        if(pedido.isEletronico()) {
            total += pedido.getValorItens()*impostoEletronico;
        }

        //FRETE
        if(total < freteGratis){
            total+= pedido.getFrete();
        }

        //CUPOM
        if(pedido.isCupom()){
            if(!pedido.isExpirado()){
                if(pedido.getDesconto()>tetoDesconto) {
                    total -= tetoDesconto;
                }else{
                    total-= pedido.getDesconto();
                }
            }
        }

        //CASHBACK
        if(!pedido.isCupom()){
            total -= total*cashback;
        }

        pedido.setTotal(total);

        return total;
    }

    private  void validar (Pedido pedido){
        if (pedido.isInativo()) throw new
                IllegalArgumentException("Produto inativo");
        if (pedido.getEstoque() < 100)
            throw new IllegalArgumentException("O estoque não é suficiente");
        if (pedido.getValorItens() < 10)
            throw new IllegalArgumentException("O total é muito baixo");
    }
}

