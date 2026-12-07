# RELATÓRIO TÉCNICO - CONTROLE DE GASTOS


## 1. Identificação do grupo
| Integrante | Matrícula |
| - | - | 
| João Paulo Cardoso da Silva | 261032614 |
| Maria Clara Vilela de Sena | 261021791 |
| Pedro Franco Cavalcanti Rêgo | 251027423 |


## 2. Sobre o Trabalho Prático
O projeto Controle de Gastos é uma aplicação desenvolvida em Java para representar uma conta, seu titular e as
movimentações financeiras associadas. O sistema diferencia receitas e despesas, classifica transações por categorias e
permite inserir, atualizar, remover e consultar movimentações. Também calcula o saldo, apresenta extratos e trata situações
inválidas por meio de exceções.

O código está organizado em pacotes com responsabilidades distintas: 
- **controlegastos.app** contém a classe de execução
Main; 
- **controlegastos.modelo** reúne as classes do domínio; 
- **controlegastos.servico** contém a interface OperacoesConta;
- **controlegastos.repositorio** contém a classe genérica Repositorio; 
- e **controlegastos.excecoes** concentra as exceções
personalizadas.


## 3. Mapa Conceitual
### 3.1 Classes e Objetos
As classes definem estruturas e comportamentos que representam elementos do domínio. *Titular* representa a pessoa
responsável pela conta; *Conta* mantém o saldo e as transações; *Categoria* classifica uma movimentação; e *Transacao* reúne
características comuns a *receitas* e *despesas*. Objetos são instâncias concretas dessas classes.
```java
Titular titular = new Titular("Maria Souza", "000.000.000-00"); 
Conta conta = new Conta(titular);
Transacao t1 = new Receita("Empresa Alfa Ltda", "Salário", 3500, salarios); 
```
Trecho de **Main.java**. O operador *new* instancia objetos das classes indicadas. A referência *t1* é declarada com o tipo *Transacao*,
mas recebe uma instância de *Receita*, ilustrando também a relação de herança e o uso de uma referência de supertipo.


### 3.2 Encapsulamento
```java
private double saldo;
private final List<Transacao> transacoes;
public double getSaldo() { return saldo; }
public List<Transacao> getTransacoes() {
    return Collections.unmodifiableList(transacoes);
} 
``` 

Em **Conta.java**, os atributos *saldo* e *transacoes* são privados. O saldo é consultado por *getSaldo()*, e as movimentações são
alteradas por operações próprias da classe. O método *getTransacoes()* fornece uma visão não modificável da lista, impedindo
que o chamador altere diretamente a estrutura retornada. O encapsulamento, portanto, restringe o acesso ao estado interno e
centraliza operações e validações.


### 3.3 Pacotes, interfaces e modificadores
Os pacotes agrupam classes por responsabilidade e organizam o código. A interface OperacoesConta, em
controlegastos.servico, define operações que uma conta deve oferecer; Conta implementa esse contrato. Isso permite utilizar
as operações sem depender necessariamente da classe concreta.
```java
public interface OperacoesConta {
    void inserirTransacao(Transacao transacao) 
        throws ControleGastosException;
    void removerTransacao(int id) 
        throws ControleGastosException;
    double getSaldo();
    void imprimirExtrato();
}

public class Conta implements OperacoesConta { ... }
```
O modificador **private** restringe o acesso à própria classe;
**protected** permite acesso no pacote e por subclasses; 
**public** disponibiliza o elemento a partir de outros pacotes;
e a ausência de modificador estabelece acesso de pacote.
No projeto, métodos como *validarCampos()* e *atualizarDados()* em *Transacao* não são públicos: seu acesso fica restrito ao pacote *modelo*


### 3.4  Modificadores de escopo: estáticos e dinâmicos
```java
private static int contadorId = 1;
private final int id;

this.id = contadorId++
```
Em *Transacao.java*, *contadorId* é **static** e pertence à classe, sendo compartilhado pelas instâncias para gerar identificadores
sequenciais. O atributo *id* pertence a cada objeto e é *final*, não sendo reassinalado após sua inicialização. O método *main*
também é estático, como ponto de entrada convencional da aplicação.

### 3.5 Herança simples
```java
public class Receita extends Transacao { ... }
public class Despesa extends Transacao { ... }
```
*Receita* e *Despesa* **herdam** diretamente de *Transacao*, caracterizando herança simples: cada subclasse possui uma única
**superclasse** direta. A classe abstrata Transacao concentra dados e operações comuns, enquanto as subclasses especializam o
comportamento de acordo com o tipo de movimentação.


### 3.6 Polimorfismo por Sobrescrita
```java
@Override
public double calcularEfeitoNoSaldo() {
    return -this.valor; // Despesa
}
@Override
public double calcularEfeitoNoSaldo() {
    return +this.valor; // Receita
}
```
Em **Despesa.java** e **Receita.java**, o método abstrato *calcularEfeitoNoSaldo()* é implementado de maneiras diferentes. A
sobrescrita também ocorre em *getTipoTexto()* e *validarCompatibilidadeCategoria()*. A anotação **@Override** indica que o método
redefine uma declaração herdada. Assim, Conta pode chamar *calcularEfeitoNoSaldo()* por meio de uma referência *Transacao*.

### 3.7 Polimorfismo por sobrecarga
```java
public Conta(Titular titular) { ... }
public Conta(Titular titular, double saldoInicial) { ... }

public void imprimirExtrato() { ... }
public void imprimirExtrato(Categoria filtroCategoria) { ... }
```
Em **Conta.java**, há construtores com listas de parâmetros diferentes e duas versões de *imprimirExtrato()*: uma apresenta todas
as transações e outra recebe uma Categoria para filtrar o extrato. Construtores sobrecarregados também aparecem em
*Transacao*, *Receita* e *Despesa*.


### 3.8 Polimorfismo por coerção
No código de **Main.java**, o literal inteiro 3500 é passado a um parâmetro declarado como *double* nos construtores de transação.
A linguagem Java realiza uma conversão primitiva de alargamento de *int* para *double*. É importante distinguir essa coerção numérica da
atribuição de um objeto *Receita* a uma referência do tipo *Transacao*, que caracteriza polimorfismo por inclusão.


### 3.9 Polimorfismo por inclusão
```java
Conta conta = new Conta(titular);
OperacoesConta operacoes = conta;
```
Em *Main.java*, uma referência do tipo *OperacoesConta* recebe um objeto *Conta*. Como Conta implementa a interface, pode ser
tratada por meio desse tipo mais geral. As chamadas realizadas pela referência utilizam o contrato da interface e são
executadas pela implementação de *Conta*.



## 3.10 Polimorfismo paramétrico
```java
public class Repositorio<T extends Transacao> {
    private final List<T> itens;
    public T buscarPorId(int id) { ... }
}
```
Em **Repositorio.java**, *T* é um parâmetro de tipo genérico. A restrição *T extends Transacao* permite que o repositório trabalhe com
*Transacao* ou qualquer subtipo, preservando a verificação de tipos em tempo de compilação.


### 3.11 Exceções
```java
public class ControleGastosException extends Exception { ... }
public class SaldoInsuficienteException
    extends ControleGastosException { ... }
```
O pacote **controlegastos.excecoes** define uma hierarquia própria. *ControleGastosException* estende *Exception* e funciona
como classe-base para exceções específicas, como *CategoriaNaoDefinidaException, NomeInvalidoOuNuloException,*
*SaldoInsuficienteException* e *ValorInvalidoException*. Os métodos declaram seu possível lançamento com **throws**, e os pontos de chamada devem tratá-las ou propagá-las.

Em **Main.java**, blocos *try/catch* tratam situações como saldo insuficiente, valor inválido, nome vazio, categoria nula e
incompatibilidade entre categoria e tipo de transação. Também há uso de *IllegalArgumentException* para argumentos inválidos,
como a criação de Conta sem titular.

## 4. Decisões do Projeto
A escolha dos *modificadores de acesso* foi sendo construída durante a implementação, à medida que o grupo aprendia sobre
encapsulamento e o que garantiria a proteção de dados. O entendimento inicial sobre proteção era ainda geral e nem sempre era fácil visualizar
como ela ocorria na prática. Por isso, o grupo procurou restringir o acesso aos atributos e métodos o máximo possível. Quando
havia dúvida sobre qual restrição seria adequada ou sobre a necessidade de acesso por outras partes do programa, optou-se
por deixar o elemento menos restrito, evitando impedir seu uso no funcionamento do projeto.

A classe *Transacao* foi definida como abstrata porque reúne características comuns, mas não representa, por si só, uma
movimentação concreta. Seus métodos abstratos exigem que *Receita* e *Despesa* definam como cada tipo afeta o saldo e quais
categorias aceita. O *contadorId* é estático para compartilhar a sequência de identificadores, enquanto *id* é *final* para preservar o identificador de cada transação.

A interface *OperacoesConta* estabelece um contrato para as operações da conta, e a classe *Conta* fornece sua implementação.
Já *Repositorio* permite realizar consultas com diferentes tipos de transação sem criar um repositório separado para cada
subtipo. As exceções específicas tornam os erros mais identificáveis e permitem tratamentos conforme a causa.

## 5. Divisão de tarefas
A divisão de tarefas não foi claramente acordada entre o grupo, mas todos fizeram o suficiente para a devida entrega do trabalho em sua completude e prazo correto. A tabela abaixo indica, em termos gerais, a contribuição mais relevante de cada um no trabalho.
| integrante | Atividades Desenvolvidas |
| :-: | :-: |
| João Paulo Cardoso da Silva | Auxiliou no desenvolvimento do código, realizou alguns commits e colaborou com a organização do trabalho. |
| Maria Clara Vilela de Sena | Desenvolveu a maior parte do código e liderou a organização do repositório e do controle de versão no GitHub. |
| Pedro Franco Cavalcanti Rêgo | Auxiliou na elaboração do diagrama de classes, realizou alguns commits e colaborou com a organização do trabalho. |
| Todos | Acompanharam o progresso em conjunto, discutiram o código e trabalharam coletivamente na identificação e correção de erros |


## 6. Limitações Conhecidas
Uma limitação do processo foi a concentração do conhecimento prático sobre GitHub em uma integrante. Embora Pedro e João
também tenham realizado alguns commits, Maria liderou essa parte do trabalho, de modo que a experiência com o controle de
versão não ficou igualmente distribuída entre os integrantes.

Outra limitação foi o conhecimento ainda inicial da linguagem Java e de recursos de programação orientada a objetos. Durante
a concepção do projeto, algumas decisões precisaram ser revistas à medida que o grupo conhecia melhor os recursos da
linguagem. Um exemplo foi o modificador *final*, cuja utilidade para a aplicação é relevante, porém não era conhecido no início do desenvolvimento do projeto.


## 7.  Uso de inteligência artificial
A inteligência artificial foi utilizada como ferramenta de apoio em três frentes durante o desenvolvimento e a preparação da
entrega. 
- A primeira foi a identificação e correção de erros de digitação no código que poderiam impedir a compilação, como a
escrita incorreta de um identificador — por exemplo, “trnsacao” no lugar de “transacao”. 
- A segunda foi o esclarecimento de
dúvidas sobre possibilidades e recursos da linguagem Java, incluindo a utilização da palavra reservada *final* e seus efeitos no código. 
- A terceira foi o apoio à concepção e à organização deste relatório final, a partir das informações do projeto e das
contribuições relatadas pelo grupo.

A utilização da ferramenta teve caráter auxiliar: as sugestões foram consideradas no contexto do código e das decisões do
grupo, não substituindo a participação dos integrantes no desenvolvimento, nas discussões e na revisão do trabalho.

## 8. O que o Grupo faria diferente

Ao refletir sobre possíveis evoluções do projeto, o grupo identificou algumas mudanças que poderiam aproximar a aplicação de um cenário de uso mais próximo de um sistema bancário real.

Utilização de uma estrutura de dados baseada em identificadores. Em vez de armazenar as transações apenas em uma lista, poderia ser utilizado um Hashtable ou outra estrutura de mapeamento, utilizando o identificador da transação como chave. Essa abordagem facilitaria a localização de registros específicos e permitiria explorar melhor a função dos identificadores. Em uma aplicação real, a identificação única também é importante para organizar consultas, alterações e controles de acesso.

Criação de um usuário com permissões administrativas. O sistema poderia distinguir o titular de uma conta de um usuário responsável pela administração do banco. Algumas operações não deveriam ser realizadas diretamente pelo titular, como a alteração de uma transação já registrada. Nesse cenário, o titular poderia solicitar a correção, enquanto um usuário autorizado do banco analisaria a solicitação e, caso fosse considerada válida, efetuaria a atualização. Essa separação permitiria definir responsabilidades e níveis diferentes de permissão.

Gerenciamento centralizado das contas e transações. Outra possibilidade seria manter uma estrutura que reunisse todas as contas cadastradas e suas respectivas transações. Dessa forma, o banco teria uma visão mais ampla das movimentações, podendo acompanhar os registros de maneira centralizada e organizar melhor o controle das operações realizadas.

Por fim, o grupo entende que essas decisões dependem da aplicação real a que o software se destina e da interface por meio da qual será utilizado. A escolha das funcionalidades, das permissões e das estruturas de dados deve considerar as necessidades do cliente e os requisitos do sistema. Portanto, não existe uma única solução ideal independente do contexto: o projeto deve ser desenvolvido de acordo com o problema que pretende resolver.
