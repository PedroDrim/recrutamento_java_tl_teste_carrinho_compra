Nesta prova será necessário implementar os métodos das classes conforme descrições dos Javadocs correpondentes.

Você poderá criar novos atributos e métodos, mas é proibido mover as classes de pacote. Também é proibido mudar a assinatura dos métodos e construtores já existentes, exceto o construtor da classe CarrinhoCompras.

A prova deve ser resolvida utilizando obrigatoriamente Java 8. Não será necessário implementar nenhum tipo de interface gráfica ou mecanismo de persistência.

Todos os requisitos funcionais tem que ser atendidos 100% para que sua solução seja aprovada. Sua prova precisa compilar via Maven, impreterivelmente - não basta rodar apenas via sua IDE.

## Notas de Edição:

Nome: Pedro Henrique Silva Farias

Segue aqui uma nota contendo algumas sugestões e decisões tomadas bem como motivo delas.

### Uso de Recors no lugar de classes model

As classes *Item.java* e *Produto.java* podem ser convertidas em records se o java for atualizado de *8* para *16*.

O motivo? Record são classes focadas para dados e possuem uma sintaxe mais fácil e rápida de gerar e utilizando menos código.

E métodos extras como o *getValorTotal()* em *Item.java* ou @overides podem ser gerados de forma igual.

### NULL POINTER EXCEPTION

Os javadocs não possuem descrição me permitindo validar parametros com throws, dessa forma o erro NPE pode existir caso passem null em parametros.

Apesar que essas validações são realizadas no método *adicionarItem()* em *CarrinhoCompras.java*, a possibilidade de um NPE ainda existe em caso de serialização incorreta 
(o que não é o escopo deste projeto, portanto está contido aqui).

### Testes unitários e otimizacao

Alterei o pom.xml para incluir o Junit para executar casos de teste e para identificar testes no wrapper do maven. Como as regras dizem apenas á respeito de 
alterações em pacotes Java e assinatura de métodos, alterar o pom e criar casos de teste estão válidos.

Todos os metodos possuem testes automatizados de validação e benchmark. A idéia é otimizar o máximo possivel o código com o tempo que possuí.

### Execução do Maven

Coloquei um wrapper do maven *./mvnw* dessa forma não se torna necessário a instalação do maven na máquina para executar os comandos de install, build, tests 
bem como quaisquer outros definidos pelo maven.

Por exemplo:
> ./mvnw clean install test
