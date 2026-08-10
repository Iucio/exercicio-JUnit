package carrinho;

import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

public class CarrinhoTest {
	
	private Carrinho carrinho;

	@BeforeEach
	public void inicializa() {
	    carrinho = new Carrinho();
	}

	@Test
	public void testAdditem() {
	    Produto produto = new Produto("Coca Cola 2l", 11.0);

	    carrinho.addItem(produto);

	    Assertions.assertEquals(1, carrinho.getQtdeItems());
	}

	@Test
	public void testAddMaisDeUmItem() {
	    Produto produto1 = new Produto("Coca Cola 2l", 11.0);
	    Produto produto2 = new Produto("Macarrao", 9.0);

	    carrinho.addItem(produto1);
	    carrinho.addItem(produto2);

	    Assertions.assertEquals(2, carrinho.getQtdeItems());
	}

	@Test
	public void testGetValorTotal() {
	    Produto produto1 = new Produto("Coca Cola 2l", 11.0);
	    Produto produto2 = new Produto("Macarrao", 9.0);

	    carrinho.addItem(produto1);
	    carrinho.addItem(produto2);

	    Assertions.assertEquals(20.0, carrinho.getValorTotal());
	}

	@Test
	public void testRemoveitem() throws ProdutoNaoEncontradoException {
	    Produto produto = new Produto("Trident", 2.0);

	    carrinho.addItem(produto);
	    carrinho.removeItem(produto);

	    Assertions.assertEquals(0, carrinho.getQtdeItems());
	}

	@Test
	public void testRemoveItemNaoEncontrado() {
	    Produto produto = new Produto("Arroz", 10.0);

	    Assertions.assertThrows(ProdutoNaoEncontradoException.class, () -> {
	        carrinho.removeItem(produto);
	    });
	}

	@Test
	public void testGetQtdeItems() {
	    Produto produto1 = new Produto("Coca Cola 2l", 11.0);
	    Produto produto2 = new Produto("Macarrao", 9.0);
	    Produto produto3 = new Produto("Trident", 2.0);

	    carrinho.addItem(produto1);
	    carrinho.addItem(produto2);
	    carrinho.addItem(produto3);

	    Assertions.assertEquals(3, carrinho.getQtdeItems());
	}

	@Test
	public void testEsvazia() {
	    Produto produto1 = new Produto("Coca Cola 2l", 11.0);
	    Produto produto2 = new Produto("500 gramas queijo mussarela", 25.0);

	    carrinho.addItem(produto1);
	    carrinho.addItem(produto2);

	    carrinho.esvazia();

	    Assertions.assertEquals(0, carrinho.getQtdeItems());
	}



}
