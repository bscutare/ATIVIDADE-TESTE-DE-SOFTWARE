import org.example.Pedido;
import org.example.RegrasNegocio;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class TesteRegras {

    @Test
    public void testPedidoValidoComCupomNaoExpiradoDescontoMenorQueTeto() {
        Pedido pedido = new Pedido();
        pedido.setValorItens(180.0);
        pedido.setFrete(25.0);
        pedido.setCupom(true);
        pedido.setExpirado(false);
        pedido.setDesconto(40.0);
        pedido.setEletronico(true);

        RegrasNegocio regras = new RegrasNegocio();
        double total = regras.calcularPedido(pedido);

        assertEquals(172.4, total, 0.01);
    }

    @Test
    public void testPedidoComCupomExpiradoNaoAplicaDesconto() {
        Pedido pedido = new Pedido();
        pedido.setValorItens(100.0);
        pedido.setFrete(20.0);
        pedido.setCupom(true);
        pedido.setExpirado(true);  // cupom expirado
        pedido.setDesconto(50.0);
        pedido.setEletronico(false);

        RegrasNegocio regras = new RegrasNegocio();
        double total = regras.calcularPedido(pedido);

        assertEquals(120.0, total, 0.01);
    }

    @Test
    public void testPedidoSemCupomAplicaCashback() {
        Pedido pedido = new Pedido();
        pedido.setValorItens(150.0);
        pedido.setFrete(15.0);
        pedido.setCupom(false);
        pedido.setEletronico(false);

        RegrasNegocio regras = new RegrasNegocio();
        double total = regras.calcularPedido(pedido);

        assertEquals(148.5, total, 0.01);
    }

    @Test
    public void testPedidoComDescontoMaiorQueTeto() {
        Pedido pedido = new Pedido();
        pedido.setValorItens(180.0);
        pedido.setFrete(25.0);
        pedido.setCupom(true);
        pedido.setExpirado(false);
        pedido.setDesconto(80.0);
        pedido.setEletronico(true);

        RegrasNegocio regras = new RegrasNegocio();
        double total = regras.calcularPedido(pedido);

        assertEquals(162.4, total, 0.01);
    }

    @Test
    public void testProdutoInativo() {
        Pedido pedido = new Pedido();
        pedido.setValorItens(100.0);
        pedido.setFrete(10.0);
        pedido.setInativo(true);

        RegrasNegocio regras = new RegrasNegocio();

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            regras.calcularPedido(pedido);
        });

        assertEquals("Produto inativo", exception.getMessage());
    }

    @Test
    public void testEstoqueInsuficiente() {
        Pedido pedido = new Pedido();
        pedido.setValorItens(100.0);
        pedido.setFrete(10.0);
        pedido.setEstoque(50.0);

        RegrasNegocio regras = new RegrasNegocio();

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            regras.calcularPedido(pedido);
        });

        assertEquals("O estoque não é suficiente", exception.getMessage());
    }

    @Test
    public void testValorItensMuitoBaixo() {
        Pedido pedido = new Pedido();
        pedido.setValorItens(5.0);  // menor que 10
        pedido.setFrete(5.0);

        RegrasNegocio regras = new RegrasNegocio();

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            regras.calcularPedido(pedido);
        });

        assertEquals("O total é muito baixo", exception.getMessage());
    }
}
