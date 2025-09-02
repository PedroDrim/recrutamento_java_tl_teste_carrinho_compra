package br.com.improving.carrinho;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {

	@Test
	public void mustBeInstanciableByDefault() {
		Produto produto = new Produto(1L, "Caneta");
		assertDoesNotThrow(() -> new Item(produto, BigDecimal.TEN, 1), "1. O construtor nao e instanciavel.");
	}

	@Test
	public void mustBeInstanciableWithProdutoNull() {
		assertDoesNotThrow(() -> new Item(null, BigDecimal.TEN, 1), "2. O construtor nao e instanciavel com produto null.");
	}

	@Test
	public void mustBeInstanciableWithValorUnitarioNull() {
		Produto produto = new Produto(1L, "Caneta");
		assertDoesNotThrow(() -> new Item(produto, null, 1), "3. O construtor nao e instanciavel com valorUnitario null.");
	}

	@Test
	public void mustBeInstanciableWithQuantidadeZero() {
		Produto produto = new Produto(1L, "Caneta");
		assertDoesNotThrow(() -> new Item(produto, BigDecimal.TEN, 0), "4. O construtor nao e instaciavel com quantidade zero.");
	}

	@Test
	public void mustBeInstanciableWithQuantidadeNegative() {
		Produto produto = new Produto(1L, "Caneta");
		assertDoesNotThrow(() -> new Item(produto, BigDecimal.TEN, -1), "5. O construtor nao e instaciavel com quantidade negativa.");
	}

	@Test
	public void mustGetProduto() {
		Produto produto = new Produto(1L, "Caneta");
		Item item = new Item(produto, BigDecimal.TEN, 2);
		assertEquals(produto, item.getProduto(), "6. 'getProduto()' devera retornar o valor correto.");
	}

	@Test
	public void mustGetValorUnitario() {
		BigDecimal valor = BigDecimal.valueOf(12.50);
		Produto produto = new Produto(1L, "Caneta");
		Item item = new Item(produto, valor, 2);
		assertEquals(valor, item.getValorUnitario(), "7. 'getValorUnitario()' devera retornar o valor correto.");
	}

	@Test
	public void mustGetQuantidade() {
		int quantidade = 5;
		Produto produto = new Produto(1L, "Caneta");
		Item item = new Item(produto, BigDecimal.TEN, quantidade);
		assertEquals(quantidade, item.getQuantidade(), "8. 'getQuantidade()' devera retornar o valor correto.");
	}

	@Test
	public void mustGetValorTotal() {
		Produto produto = new Produto(1L, "Caneta");
		BigDecimal valorUnitario = new BigDecimal("3.50");
		int quantidade = 4;
		Item item = new Item(produto, valorUnitario, quantidade);
		BigDecimal expectedTotal = valorUnitario.multiply(BigDecimal.valueOf(quantidade));
		assertEquals(expectedTotal, item.getValorTotal(), "9. 'getValorTotal()' devera retornar o valor unitario * quantidade.");
	}

	@Test
	public void mustBeEqualsWithSameProduto() {
		Produto produto = new Produto(100L, "Caneta");
		Item item1 = new Item(produto, BigDecimal.TEN, 1);
		Item item2 = new Item(produto, new BigDecimal("20.0"), 5);
		assertEquals(item1, item2, "10. Deverao ser iguais se possuirem mesmo produto.");
	}

	@Test
	public void mustBeEqualsWithProdutoNull() {
		Item item1 = new Item(null, BigDecimal.TEN, 1);
		Item item2 = new Item(null, new BigDecimal("20.0"), 5);
		assertEquals(item1, item2, "11. Deverao ser iguais se ambos os produtos forem null.");
	}

	@Test
	public void mustBeDifferentWithDifferentProduto() {
		Produto produto1 = new Produto(1L, "Caneta");
		Produto produto2 = new Produto(2L, "Lapis");
		Item item1 = new Item(produto1, BigDecimal.TEN, 1);
		Item item2 = new Item(produto2, BigDecimal.TEN, 1);
		assertNotEquals(item1, item2, "12. Deverao ser diferentes se possuirem produtos diferentes.");
	}
}
