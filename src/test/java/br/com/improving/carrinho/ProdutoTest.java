package br.com.improving.carrinho;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

public class ProdutoTest {

	@Test
	public void mustBeInstanciableByDefault() {
		assertDoesNotThrow(() -> new Produto(1L, "Caneta"), "1. O construtor nao e instanciavel.");
	}

	@Test
	public void mustBeInstanciableWithCodigoNull() {
		assertDoesNotThrow(() -> new Produto(null, "Caneta"), "2. O construtor nao e instanciavel com codigo null.");
	}

	@Test
	public void mustBeInstanciableWithDescricaoNull() {
		assertDoesNotThrow(() -> new Produto(1L, null), "3. O construtor nao e instanciavel com descricao null.");
	}

	@Test
	public void mustGetCodigo() {
		long codigo = 100;
		Produto produto = new Produto(codigo, "Caneta");
		assertEquals(codigo, produto.getCodigo(), "4. 'getCodigo()' devera retornar o valor correto.");
	}

	@Test
	public void mustGetDescricao() {
		String descricao = "Produto de teste";
		Produto produto = new Produto(1L, descricao);
		assertEquals(descricao, produto.getDescricao(), "5. 'getDescricao()' devera retornar o valor correto.");
	}

	@Test
	public void mustBeEqualsWithSameCodigo() {
		long codigo = 255;
		Produto produto1 = new Produto(codigo, "Caneta");
		Produto produto2 = new Produto(codigo, "Marca-texto");
		assertEquals(produto1, produto2, "6. Deverao ser iguais se possuirem mesmo codigo.");
	}

	@Test
	public void mustBeEqualsWithSameNullCodigo() {
		Produto produto1 = new Produto(null, "Produto1");
		Produto produto2 = new Produto(null, "Produto2");
		assertEquals(produto1, produto2, "7. Deverao ser iguais mesmo com ambos os codigos null.");
	}

	@Test
	public void mustBeDifferentWithDifferentCodigo() {
		String descricao = "Caneca";
		Produto produto1 = new Produto(255L, descricao);
		Produto produto2 = new Produto(256L, descricao);
		assertNotEquals(produto1, produto2, "8. Deverao ser diferentes se possuirem codigo diferente.");
	}

}
