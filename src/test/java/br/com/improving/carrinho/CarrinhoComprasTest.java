package br.com.improving.carrinho;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class CarrinhoComprasTest {

	@Test
	public void mustBeInstanciableByDefault() {
		assertDoesNotThrow(() -> new CarrinhoCompras("cliente1"), "1. O construtor nao e instanciavel.");
	}

	@Test
	public void mustAddNewItem() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		carrinho.adicionarItem(produto, BigDecimal.ONE, 2);

		Collection<Item> itens = carrinho.getItens();
		Item item = itens.iterator().next();

		assertEquals(1, itens.size(), "2. O carrinho deve conter exatamente 1 item.");
	}

	@Test
	public void mustAddNewItemWithCorrectProduto() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		carrinho.adicionarItem(produto, BigDecimal.ONE, 2);

		Item item = carrinho.getItens().iterator().next();
		assertEquals(produto, item.getProduto(), "3. Produto deve ser adicionado corretamente.");
	}

	@Test
	public void mustAddNewItemWithCorrectQuantidade() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		int quantidade = 2;
		carrinho.adicionarItem(produto, BigDecimal.ONE, quantidade);

		Item item = carrinho.getItens().iterator().next();
		assertEquals(quantidade, item.getQuantidade(), "4. Quantidade deve ser o valor correto.");
	}

	@Test
	public void mustAddNewItemWithCorrectValorUnitario() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		BigDecimal valor = BigDecimal.ONE;
		carrinho.adicionarItem(produto, valor, 2);

		Item item = carrinho.getItens().iterator().next();
		assertEquals(valor, item.getValorUnitario(), "5. Valor unitario deve ser o valor correto.");
	}

	@Test
	public void mustUpdateQuantidadeWhenItemAlreadyExists() {
		int quantidade1 = 2;
		int quantidade2 = 3;

		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		carrinho.adicionarItem(produto, BigDecimal.ONE, quantidade1);
		carrinho.adicionarItem(produto, BigDecimal.ONE, quantidade2);

		Item item = carrinho.getItens().iterator().next();
		assertEquals(quantidade1 + quantidade2, item.getQuantidade(), "6. Quantidade deve ser soma das existentes e novas.");
	}

	@Test
	public void mustUpdateValorUnitarioWhenItemAlreadyExists() {
		int quantidade1 = 2;
		int quantidade2 = 3;
		BigDecimal valor1 = BigDecimal.valueOf(15);
		BigDecimal valor2 = BigDecimal.valueOf(10);

		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		carrinho.adicionarItem(produto, valor1, quantidade1);
		carrinho.adicionarItem(produto, valor2, quantidade2);

		Item item = carrinho.getItens().iterator().next();
		assertEquals(valor2, item.getValorUnitario(), "7. Valor unitario deve ser atualizado para o novo valor.");
	}

	@Test
	public void mustThrowExceptionForNullProduto() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarItem(null, BigDecimal.ONE, 1), "8. Produto null deve lançar IllegalArgumentException.");
	}

	@Test
	public void mustThrowExceptionForNullValorUnitario() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarItem(produto, null, 1), "9. Valor unitario null deve lançar IllegalArgumentException.");
	}

	@Test
	public void mustThrowExceptionForNegativeValorUnitario() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarItem(produto, BigDecimal.valueOf(-1), 1), "10. Valor unitario negativo deve lançar IllegalArgumentException.");
	}

	@Test
	public void mustThrowExceptionForZeroQuantidade() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarItem(produto, BigDecimal.TEN, 0), "11. Quantidade zero deve lançar IllegalArgumentException.");
	}

	@Test
	public void mustThrowExceptionForNegativeQuantidade() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarItem(produto, BigDecimal.TEN, -5), "12. Quantidade negativa deve lançar IllegalArgumentException.");
	}

	@Test
	public void mustRemoveItemByProduto() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		carrinho.adicionarItem(produto, BigDecimal.TEN, 2);

		boolean removed = carrinho.removerItem(produto);
		assertTrue(removed, "13. Produto existente deve ser removido corretamente.");
	}

	@Test
	public void mustRemoveItemByProdutoNull() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		boolean removed = carrinho.removerItem(null);
		assertFalse(removed, "14. Produto null deve ser considerado falso.");
	}

	@Test
	public void mustBeEmptyAfterRemoveItemByProduto() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		carrinho.adicionarItem(produto, BigDecimal.TEN, 2);
		carrinho.removerItem(produto);

		assertEquals(0, carrinho.getItens().size(), "15. Carrinho deve ficar vazio apos remocao.");
	}

	@Test
	public void mustRemoveItemByIndex() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto1 = new Produto(1L, "Caneta");
		Produto produto2 = new Produto(2L, "Lapis");
		carrinho.adicionarItem(produto1, BigDecimal.valueOf(10), 2);
		carrinho.adicionarItem(produto2, BigDecimal.valueOf(8), 5);

		assertTrue(carrinho.removerItem(0), "16. Produto na posicao 0 deve ser removido.");
	}

	@Test
	public void mustHaveCorrectSizeAfterRemoveByIndex() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto1 = new Produto(1L, "Caneta");
		Produto produto2 = new Produto(2L, "Lapis");
		carrinho.adicionarItem(produto1, BigDecimal.valueOf(10), 2);
		carrinho.adicionarItem(produto2, BigDecimal.valueOf(8), 5);
		carrinho.removerItem(0);

		assertEquals(1, carrinho.getItens().size(), "17. Carrinho deve conter apenas 1 item apos remocao.");
	}

	@Test
	public void mustReturnFalseWhenRemoveByInvalidIndex() {
		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		assertFalse(carrinho.removerItem(-1), "18. Index negativo deve retornar false.");
		assertFalse(carrinho.removerItem(10), "19. Index fora do tamanho da lista deve retornar false.");
	}

	@Test
	public void mustCalculateValorTotalCorrectly() {
		int quantidade1 = 2;
		int quantidade2 = 3;
		BigDecimal valor1 = BigDecimal.valueOf(2.5);
		BigDecimal valor2 = BigDecimal.valueOf(3);

		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto1 = new Produto(1L, "Caneta");
		Produto produto2 = new Produto(2L, "Lapis");
		carrinho.adicionarItem(produto1, valor1, quantidade1); // 5.0
		carrinho.adicionarItem(produto2, valor2, quantidade2); // 9.0

		BigDecimal total1 = BigDecimal.valueOf(quantidade1).multiply(valor1);
		BigDecimal total2 = BigDecimal.valueOf(quantidade2).multiply(valor2);
		assertEquals(total1.add(total2), carrinho.getValorTotal(), "20. Valor total do carrinho deve ser soma de todos os itens.");
	}

	@Test
	public void mustReturnAllItens() {
		int quantidade1 = 2;
		int quantidade2 = 3;
		BigDecimal valor1 = BigDecimal.valueOf(2.5);
		BigDecimal valor2 = BigDecimal.valueOf(3);

		CarrinhoCompras carrinho = new CarrinhoCompras("cliente1");
		Produto produto1 = new Produto(1L, "Caneta");
		Produto produto2 = new Produto(2L, "Lapis");
		carrinho.adicionarItem(produto1, valor1, quantidade1); // 5.0
		carrinho.adicionarItem(produto2, valor2, quantidade2); // 9.0

		assertEquals(2, carrinho.getItens().size(), "21. getItens() deve retornar todos os itens adicionados.");
	}
}
