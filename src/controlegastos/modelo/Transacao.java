package controlegastos.modelo;
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;
// Classe mãe que reúne os dados e comportamentos de receitas e despesas.
public abstract class Transacao {
    // Contador compartilhado para gerar o ID de cada transação.
    private static int contadorId = 1;
    // O ID não muda depois que a transação é criada.
    private final int id;
    // Atributos comuns que também podem ser acessados pelas classes filhas.
    protected String nome;
    protected String descricao;
    protected double valor;
    protected LocalDate data;
    protected Categoria categoria;
    // Construtor principal, usado quando a data é informada.
    protected Transacao(String nome, String descricao, double valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        // Valida os dados antes de gerar o ID e preencher os atributos.
        validarCampos(nome, descricao, valor, categoria);
        this.id = contadorId++;
        this.nome = nome.trim();
        this.descricao = descricao.trim();
        this.valor = valor;
        this.data = (data != null) ? data : LocalDate.now();
        this.categoria = categoria;
    }
    // Construtor sobrecarregado que usa a data atual.
    protected Transacao(String nome, String descricao, double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        this(nome, descricao, valor, LocalDate.now(), categoria);
    }
    // A Conta também usa esta validação antes de simular uma atualização.
    final void validarCampos(String nome, String descricao, double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        // Verifica se o nome e a descrição estão preenchidos.
        if (nome == null || nome.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException("O nome da transação não pode ser nulo ou vazio.");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException("A descrição da transação não pode ser nula ou vazia.");
        }
        // Verifica se existe uma categoria antes de conferir o tipo.
        if (categoria == null) {
            throw new CategoriaNaoDefinidaException("A transação deve possuir uma categoria definida.");
        }
        validarCompatibilidadeCategoria(categoria);
        // Impede valores negativos, zero, NaN e infinito.
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new ValorInvalidoException("O valor da transação deve ser finito e maior que zero. Valor informado: " + valor);
        }
    }
    // Atualiza os dados da transação sem alterar o ID.
    void atualizarDados(String novoNome, String novaDescricao, double novoValor, LocalDate novaData, Categoria novaCategoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        validarCampos(novoNome, novaDescricao, novoValor, novaCategoria);
        this.nome = novoNome.trim();
        this.descricao = novaDescricao.trim();
        this.valor = novoValor;
        // Mantém a data anterior quando não é informada uma nova.
        if (novaData != null) {
            this.data = novaData;
        }
        this.categoria = novaCategoria;
    }
    // Cada classe filha define quais categorias aceita.
    protected abstract void validarCompatibilidadeCategoria(Categoria categoria) throws CategoriaNaoDefinidaException;
    // Cada tipo de transação define seu efeito no saldo.
    public abstract double calcularEfeitoNoSaldo();
    // Retorna o texto que identifica o tipo da transação.
    public abstract String getTipoTexto();
    // Getters para consultar os dados da transação.
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public Categoria getCategoria() { return categoria; }
    // Monta uma representação da transação para exibição.
    @Override
    public String toString() {
        return String.format("#%d | %-7s | %-22s | %-14s | R$ %.2f (%s)",
                id, getTipoTexto(), nome, categoria.getNome(), valor, data);
    }
}
