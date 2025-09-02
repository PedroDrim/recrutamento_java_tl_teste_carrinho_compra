package br.com.improving.carrinho;

import java.util.Objects;

/**
 * Classe que representa um produto que pode ser adicionado
 * como item ao carrinho de compras.
 *
 * Importante: Dois produtos são considerados iguais quando ambos possuem o
 * mesmo código.
 */
public class Produto {

	// Codigo do produto
    private Long codigo;

	// Descricao do produto
    private String descricao;

    /**
     * Construtor da classe Produto.
     *
     * @param codigo Codigo do produto
     * @param descricao Descricao do produto
     */
    public Produto(Long codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
    }

    /**
     * Retorna o código da produto.
     *
     * @return Long
     */
    public Long getCodigo() {
		return this.codigo;
    }

    /**
     * Retorna a descrição do produto.
     *
     * @return String
     */
    public String getDescricao() {
		return this.descricao;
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

		final Produto produto = (Produto) o;
		return Objects.equals(codigo, produto.codigo);
	}
}