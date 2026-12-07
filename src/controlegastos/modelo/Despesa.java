package controlegastos.modelo;
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;
// Classe filha que representa uma despesa da conta.
public class Despesa extends Transacao {
    // Construtor com data, que utiliza o construtor da classe mãe.
    public Despesa(String nome, String descricao, double valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, data, categoria);
    }
    // Construtor sem data informada.
    public Despesa(String nome, String descricao, double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, categoria);
    }
    @Override
    // Verifica se a categoria é do tipo despesa.
    protected void validarCompatibilidadeCategoria(Categoria categoria) throws CategoriaNaoDefinidaException {
        if (categoria.getTipoDeTrasacao() != TipoDeTransacao.DISPESAS) {
            throw new CategoriaNaoDefinidaException(
                    "Categoria '" + categoria.getNome() + "' é de receita e não pode ser usada em uma Despesa.");
        }
    }
    @Override
    // Uma despesa diminui o saldo da conta.
    public double calcularEfeitoNoSaldo() {
        return -this.valor;
    }
    @Override
    // Retorna o tipo da transação para a exibição no extrato.
    public String getTipoTexto() {
        return "DESPESA";
    }
}
