package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;

public abstract class Transacao {

    private static int contadorId = 1;

    private final int id;

    protected String nome;
    protected String descricao;
    protected double valor;
    protected LocalDate data;
    protected Categoria categoria;


    protected Transacao(String nome, String descricao, double valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        validarCampos(nome, descricao, valor, categoria);
        this.id = contadorId++;
        this.nome = nome.trim();
        this.descricao = descricao.trim();
        this.valor = valor;
        this.data = (data != null) ? data : LocalDate.now();
        this.categoria = categoria;
    }


    protected Transacao(String nome, String descricao, double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        this(nome, descricao, valor, LocalDate.now(), categoria);
    }


    private void validarCampos(String nome, String descricao, double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException("O nome da transação não pode ser nulo ou vazio.");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException("A descrição da transação não pode ser nula ou vazia.");
        }
        if (categoria == null) {
            throw new CategoriaNaoDefinidaException("A transação deve possuir uma categoria definida.");
        }
        validarCompatibilidadeCategoria(categoria);
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor da transação deve ser maior que zero. Valor informado: " + valor);
        }
    }


    void atualizarDados(String novoNome, String novaDescricao, double novoValor, LocalDate novaData, Categoria novaCategoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        validarCampos(novoNome, novaDescricao, novoValor, novaCategoria);
        this.nome = novoNome.trim();
        this.descricao = novaDescricao.trim();
        this.valor = novoValor;
        if (novaData != null) {
            this.data = novaData;
        }
        this.categoria = novaCategoria;
    }


    protected abstract void validarCompatibilidadeCategoria(Categoria categoria) throws CategoriaNaoDefinidaException;
    public abstract double calcularEfeitoNoSaldo();
    public abstract String getTipoTexto();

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

    @Override
    public String toString() {
        return String.format("#%d | %-7s | %-22s | %-14s | R$ %.2f (%s)",
                id, getTipoTexto(), nome, categoria.getNome(), valor, data);
    }
}
