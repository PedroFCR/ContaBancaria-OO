package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;

public abstract class Transacao {

    // Contador para gerar IDs automaticamente 
    private static int contadorId = 1;

    private final int id;

    // Atributos privados: encapsulamento 
    protected String nome;
    protected String descricao;
    protected double valor;
    protected LocalDate data;
    protected Categoria categoria;

    // Construtor principal
    protected Transacao(String nome, String descricao, double valor, 
                        LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {

        // Validação dos campos comuns 
        validarCampos(nome, descricao, valor, categoria);
                
        this.id = contadorId++;
                
        this.nome = nome.trim();
        this.descricao = descricao.trim();
        this.valor = valor;
    this.data = (data != null && !data.isBefore(LocalDate.now())) ? data : LocalDate.now();
        this.categoria = categoria;
    }


    // Construtor sobrecarregado: utiliza a data atual 
    protected Transacao(String nome, String descricao, double valor, 
                        Categoria categoria)
            throws NomeInvalidoOuNuloException,
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {
                
        this(nome, descricao, valor, LocalDate.now(), categoria);
    }


    // Valida campos comuns a qualquer transação 
    private void validarCampos(String nome, String descricao, 
                               double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {

                
        if (nome == null || nome.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException(
                "O nome da transação não pode ser nulo ou vazio."
            );
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException(
                "A descrição da transação não pode ser nula ou vazia."
            );
        }
        if (categoria == null) {
            throw new CategoriaNaoDefinidaException(
                "A transação deve possuir uma categoria definida."
            );
        }
    
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new ValorInvalidoException(
                "O valor da transação deve ser maior que zero. Valor informado: " + valor
            );
        }
    }

    // Validação da compatibilidade da categoria 
    protected static Categoria validarCategoria(
        Categoria categoria,
        TipoDeTrnsacao tipoEsperado)
        throws CategoriaNaoDefinidaException{

        if (categoria == null) {
            throw new CategoriaNaoDefinidaException(
                "A transação deve possuir uma categoria definida."
            );
        }

        if (tipoEsperado == null || 
             categoria.getTipoDeTransacao() != tipoEsperado) {

            throw new CategoriaNaoDefinidaException(
                "A categoria não é compatível com o tipo de transação."
            );
        }
            
            return categoria;
        }
    

    // Atualiza os dados da transação 
   public void atualizarDados(String novoNome, String novaDescricao, 
                        double novoValor, LocalDate novaData, Categoria novaCategoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {

        // Primeiro valida os campos comuns 
        validarCampos(novoNome, novaDescricao, novoValor, novaCategoria);

        // Depois valida a compatibilidade da categoria 
        validarCategoria(novaCategoria, getTipoDeTransacaoEsperado());

        // Somente depois das validações modifica os atributos
        this.nome = novoNome.trim();
        this.descricao = novaDescricao.trim();
        this.valor = novoValor;
                
        if (novaData != null) {
            this.data = novaData;
        }
                
        this.categoria = novaCategoria;
    }


    // Informa o tipo esperado pela classe filha 
    protected abstract TipoDeTransacaoEsperado();
    
    // Métodos abstratos implementados pelas classes filhas 
    public abstract double calcularEfeitoNoSaldo();
    public abstract String getTipoTexto();

    // Getters 
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    // Representação textual da transação 
    @Override
    public String toString() {
        return String.format(
            "#%d | %-7s | %-22s | %-14s | R$ %.2f (%s)",
                id, getTipoTexto(), nome, categoria.getNome(), valor, data
        );
    }
}
