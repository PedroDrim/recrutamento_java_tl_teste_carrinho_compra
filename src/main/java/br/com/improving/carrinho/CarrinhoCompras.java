package br.com.improving.carrinho;


import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe que representa o carrinho de compras de um cliente.
 */
public class CarrinhoCompras {

	// Identificador do cliente
	private String identificadorCliente;

	// Lista de itens contidas no carrinho de compras
	private Map<Long, Item> listaItens = new HashMap<>();

	/**
	 * Construtor público da classe
	 * @param identificadorCliente Identificador do cliente
	 */
	public CarrinhoCompras(String identificadorCliente) {
		this.identificadorCliente = identificadorCliente;
	}

	/**
     * Permite a adição de um novo item no carrinho de compras.
     *
     * Caso o item já exista no carrinho para este mesmo produto, as seguintes regras deverão ser seguidas:
     * - A quantidade do item deverá ser a soma da quantidade atual com a quantidade passada como parâmetro.
     * - Se o valor unitário informado for diferente do valor unitário atual do item, o novo valor unitário do item deverá ser
     * o passado como parâmetro.
     *
     * Devem ser lançadas subclasses de RuntimeException caso não seja possível adicionar o item ao carrinho de compras.
     *
     * @param produto Produto a ser adicionado ou editado
     * @param valorUnitario Valor por unidade do produto
     * @param quantidade Quantidade de produtos no item
     */
    public void adicionarItem(Produto produto, BigDecimal valorUnitario, int quantidade) {
		if(produto == null) throw new IllegalArgumentException("Parametro 'produto' invalido");
		if(valorUnitario == null || valorUnitario.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Parametro 'valorUnitario' invalido");
		if(quantidade <= 0) throw new IllegalArgumentException("Parametro 'quantidade' invalido");

		long codigo = produto.getCodigo();
		int adicional = this.listaItens.containsKey(codigo)? this.listaItens.get(codigo).getQuantidade() : 0;

		Item nItem = new Item(produto, valorUnitario, quantidade + adicional);
		this.listaItens.put(codigo, nItem);
    }

    /**
     * Permite a remoção do item que representa este produto do carrinho de compras.
     *
     * @param produto Produto a ser removido do carrinho
     * @return Retorna um boolean, tendo o valor true caso o produto exista no carrinho de compras e false
     * caso o produto não exista no carrinho.
     */
    public boolean removerItem(Produto produto) {
		if(produto == null) return false;
		return this.listaItens.remove(produto.getCodigo()) != null;
    }

    /**
     * Permite a remoção do item de acordo com a posição.
     * Essa posição deve ser determinada pela ordem de inclusão do produto na 
     * coleção, em que zero representa o primeiro item.
     *
     * @param posicaoItem Indice referenta a posicao na lista de itens
     * @return Retorna um boolean, tendo o valor true caso o produto exista no carrinho de compras e false
     * caso o produto não exista no carrinho.
     */
    public boolean removerItem(int posicaoItem) {
		boolean validation = posicaoItem >= 0 && posicaoItem < this.listaItens.size();
		if(!validation) return false;

		Long[] keys = this.listaItens.keySet().toArray(new Long[0]);
		return this.listaItens.remove(keys[posicaoItem]) != null;
    }

    /**
     * Retorna o valor total do carrinho de compras, que deve ser a soma dos valores totais
     * de todos os itens que compõem o carrinho.
     *
     * @return BigDecimal
     */
    public BigDecimal getValorTotal() {
		return this.listaItens.values().parallelStream().map(Item::getValorTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Retorna a lista de itens do carrinho de compras.
     *
     * @return itens
     */
    public Collection<Item> getItens() {
		return this.listaItens.values();
    }
}