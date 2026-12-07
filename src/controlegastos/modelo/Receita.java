package controlegastos.modelo;
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;
// Classe filha que representa uma receita da conta.
public class Receita extends Transacao {
    // Construtor com data, que utiliza o construtor da classe mãe.
    public Receita(String nome, String descricao, double valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, data, categoria);
    }
    // Construtor sem data informada.
    public Receita(String nome, String descricao, double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, categoria);
    }
    @Override
    // Verifica se a categoria é do tipo receita.
    protected void validarCompatibilidadeCategoria(Categoria categoria) throws CategoriaNaoDefinidaException {
        if (categoria.getTipoDeTrasacao() != TipoDeTransacao.RECEITAS) {
            throw new CategoriaNaoDefinidaException(
                    "Categoria '" + categoria.getNome() + "' é de despesa e não pode ser usada em uma Receita.");
        }
    }
    @Override
    // Uma receita aumenta o saldo da conta.
    public double calcularEfeitoNoSaldo() {
        return +this.valor;
    }
    @Override
    // Retorna o tipo da transação para a exibição no extrato.
    public String getTipoTexto() {
        return "RECEITA";
    }
}
