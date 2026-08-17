package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

class CarrinhoTest {

    private Carrinho carrinho;

    @BeforeEach
    void setUp() {
        carrinho = new Carrinho();
    }

    @Test
    void testAddItem() {
        Produto produto = new Produto("Coca Cola 2l", 10.0);

        carrinho.addItem(produto);

        assertEquals(1, carrinho.getQtdeItems());
    }

    @Test
    void testAddMaisDeUmItem() {
        Produto produto1 = new Produto("Coca Cola 2l", 10.0);
        Produto produto2 = new Produto("Macarrao", 5.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        assertEquals(2, carrinho.getQtdeItems());
    }

    @Test
    void testGetValorTotal() {
        Produto produto1 = new Produto("Coca Cola 2l", 10.0);
        Produto produto2 = new Produto("Macarrao", 5.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        assertEquals(15.0, carrinho.getValorTotal());
    }

    @Test
    void testRemoveItem() throws ProdutoNaoEncontradoException {
        Produto produto = new Produto("Coca Cola 2l", 10.0);

        carrinho.addItem(produto);
        carrinho.removeItem(produto);

        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    void testRemoveItemNaoEncontrado() {
        Produto produto = new Produto("Coca Cola 2l", 10.0);

        assertThrows(
            ProdutoNaoEncontradoException.class,
            () -> carrinho.removeItem(produto)
        );
    }

    @Test
    void testEsvazia() {
        Produto produto1 = new Produto("Coca Cola 2l", 10.0);
        Produto produto2 = new Produto("Macarrao", 5.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.esvazia();

        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    void testEsvaziaValorTotal() {
        Produto produto1 = new Produto("Coca Cola 2l", 10.0);
        Produto produto2 = new Produto("Macarrao", 5.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.esvazia();

        assertEquals(0.0, carrinho.getValorTotal());
    }
}