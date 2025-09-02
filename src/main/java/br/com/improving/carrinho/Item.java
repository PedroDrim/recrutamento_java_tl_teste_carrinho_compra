package br.com.improving.carrinho;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Classe que representa um item no carrinho de compras.
 */
public class Item {

	// Produto contido no item
    private Produto produto;

	// Valor unitário do produto
    private BigDecimal valorUnitario;

	// Quantidade de produtos no item
    private int quantidade;

    /**
     * Construtor da classe Item.
     * 
     * @param produto Produto contido no item
     * @param valorUnitario Valor unitario do produto
     * @param quantidade Quantidade de produtos no item
     */
    public Item(Produto produto, BigDecimal valorUnitario, int quantidade) {
		this.produto = produto;
		this.valorUnitario = valorUnitario;
		this.quantidade = quantidade;
    }

    /**
     * Retorna o produto.
     *
     * @return Produto
     */
    public Produto getProduto() {
		return this.produto;
    }

    /**
     * Retorna o valor unitário do item.
     *
     * @return BigDecimal
     */
    public BigDecimal getValorUnitario() {
		return this.valorUnitario;
    }

    /**
     * Retorna a quantidade dos item.
     *
     * @return int
     */
    public int getQuantidade() {
		return this.quantidade;
    }

    /**
     * Retorna o valor total do item.
     *
     * @return BigDecimal
     */
    public BigDecimal getValorTotal() {
		return this.valorUnitario.multiply(BigDecimal.valueOf(this.quantidade));
    }

	/**
	 * Sobrescrita do metodo padrão "equals"
	 * @param o Objeto a ser comparado
	 * @return Flag validando se o objeto é igual com base no código
	 */
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;

		if (o == null || getClass() != o.getClass())
			return false;

		final Item item = (Item) o;
		return Objects.equals(produto, item.produto);
	}
}
