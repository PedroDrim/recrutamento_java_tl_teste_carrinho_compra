package br.com.improving.carrinho;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

public class CarrinhoComprasFactoryTest {

	@Test
	public void mustBeInstanciableByDefault() {
		assertDoesNotThrow(CarrinhoComprasFactory::new, "1. O construtor devera ser instanciavel.");
	}

	@Test
	public void mustCreateNewCarrinhoIfNotExists() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();
		CarrinhoCompras carrinho = factory.criar("cliente1");

		assertNotNull(carrinho, "2. Deve criar um novo carrinho se nao existir para o cliente.");
	}

	@Test
	public void mustReturnSameCarrinhoIfAlreadyExists() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();
		CarrinhoCompras carrinho1 = factory.criar("cliente1");
		CarrinhoCompras carrinho2 = factory.criar("cliente1");

		assertArrayEquals(carrinho1.getItens().toArray(), carrinho2.getItens().toArray(), "3. Deve retornar o mesmo carrinho se ja existir.");
	}

	@Test
	public void mustCalculateTicketMedioCorrectlySingleCarrinho() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();
		CarrinhoCompras carrinho = factory.criar("cliente1");
		Produto produto = new Produto(1L, "Caneta");
		carrinho.adicionarItem(produto, BigDecimal.valueOf(10), 2); // total 20

		assertEquals(BigDecimal.valueOf(20.00).setScale(2, RoundingMode.HALF_UP), factory.getValorTicketMedio(), "4. Ticket medio deve ser valor total do unico carrinho.");
	}

	@Test
	public void mustCalculateTicketMedioCorrectlyMultipleCarrinhos() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();

		CarrinhoCompras c1 = factory.criar("cliente1");
		c1.adicionarItem(new Produto(1L, "Caneta"), BigDecimal.valueOf(10), 2); // 20

		CarrinhoCompras c2 = factory.criar("cliente2");
		c2.adicionarItem(new Produto(2L, "Lapis"), BigDecimal.valueOf(5), 4); // 20

		BigDecimal expected = BigDecimal.valueOf(20).setScale(2, RoundingMode.HALF_UP); // (20+20)/2 = 20.00

		assertEquals(expected, factory.getValorTicketMedio(), "5. Ticket medio deve ser a soma dos carrinhos dividido pela quantidade.");
	}

	@Test
	public void mustRoundTicketMedioCorrectlyUp() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();

		CarrinhoCompras c1 = factory.criar("cliente1");
		Produto produto1 = new Produto(1L, "Caneta");
		c1.adicionarItem(produto1, BigDecimal.valueOf(1.005), 1);

		CarrinhoCompras c2 = factory.criar("cliente2");
		Produto produto2 = new Produto(2L, "Lapis");
		c2.adicionarItem(produto2, BigDecimal.valueOf(1.005), 1);

		BigDecimal expected = BigDecimal.valueOf(1.01);
		assertEquals(expected.compareTo(factory.getValorTicketMedio()), 0, "6. Ticket medio deve arredondar corretamente com duas casas decimais para cima.");
	}

	@Test
	public void mustRoundTicketMedioCorrectlyDown() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();

		CarrinhoCompras c1 = factory.criar("cliente1");
		Produto produto1 = new Produto(1L, "Caneta");
		c1.adicionarItem(produto1, BigDecimal.valueOf(1.004), 1);

		CarrinhoCompras c2 = factory.criar("cliente2");
		Produto produto2 = new Produto(2L, "Lapis");
		c2.adicionarItem(produto2, BigDecimal.valueOf(1.004), 1);

		BigDecimal expected = BigDecimal.valueOf(1.00);
		assertEquals(expected.compareTo(factory.getValorTicketMedio()), 0, "7. Ticket medio deve arredondar corretamente com duas casas decimais para baixo.");
	}

	@Test
	public void mustInvalidateExistingCarrinho() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();
		factory.criar("cliente1");

		boolean removed = factory.invalidar("cliente1");
		assertTrue(removed, "8. Carrinho existente deve ser invalidado corretamente.");
	}

	@Test
	public void mustReturnFalseWhenInvalidateNonExistingCarrinho() {
		CarrinhoComprasFactory factory = new CarrinhoComprasFactory();
		boolean removed = factory.invalidar("cliente1");
		assertFalse(removed, "9. Tentativa de invalidar carrinho inexistente deve retornar false.");
	}
}
