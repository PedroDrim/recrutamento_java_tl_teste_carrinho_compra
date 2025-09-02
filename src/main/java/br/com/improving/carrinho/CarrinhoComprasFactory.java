package br.com.improving.carrinho;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe responsável pela criação e recuperação dos carrinhos de compras.
 */
public class CarrinhoComprasFactory {

	// Lista por Hash dos carrinhos de compras
	private Map<String, CarrinhoCompras> listaCarrinhoCompras = new HashMap<>();

    /**
     * Cria e retorna um novo carrinho de compras para o cliente passado como parâmetro.
     *
     * Caso já exista um carrinho de compras para o cliente passado como parâmetro, este carrinho deverá ser retornado.
     *
     * @param identificacaoCliente Identificador do cliente a ser criado ou recuperado
     * @return CarrinhoCompras Carrinho criado ou recuperado do cliente
     */
    public CarrinhoCompras criar(String identificacaoCliente) {
		if(!this.listaCarrinhoCompras.containsKey(identificacaoCliente))
			this.listaCarrinhoCompras.put(identificacaoCliente, new CarrinhoCompras(identificacaoCliente));
		return this.listaCarrinhoCompras.get(identificacaoCliente);
    }

    /**
     * Retorna o valor do ticket médio no momento da chamada ao método.
     * O valor do ticket médio é a soma do valor total de todos os carrinhos de compra dividido
     * pela quantidade de carrinhos de compra.
     * O valor retornado deverá ser arredondado com duas casas decimais, seguindo a regra:
     * 0-4 deve ser arredondado para baixo e 5-9 deve ser arredondado para cima.
     *
     * @return BigDecimal
     */
    public BigDecimal getValorTicketMedio() {
		BigDecimal size = BigDecimal.valueOf(this.listaCarrinhoCompras.size());
		return this.listaCarrinhoCompras.values().parallelStream()
				.map(CarrinhoCompras::getValorTotal)
				.reduce(BigDecimal.ZERO, BigDecimal::add)
				.divide(size, 2, RoundingMode.HALF_UP);
    }

    /**
     * Invalida um carrinho de compras quando o cliente faz um checkout ou sua sessão expirar.
     * Deve ser efetuada a remoção do carrinho do cliente passado como parâmetro da listagem de carrinhos de compras.
     *
     * @param identificacaoCliente Identificador do carrinho do cliente
     * @return Retorna um boolean, tendo o valor true caso o cliente passado como parämetro tenha um carrinho de compras e
     * e false caso o cliente não possua um carrinho.
     */
    public boolean invalidar(String identificacaoCliente) {
		if(identificacaoCliente == null) return false;
		return this.listaCarrinhoCompras.remove(identificacaoCliente) != null;
    }
}
