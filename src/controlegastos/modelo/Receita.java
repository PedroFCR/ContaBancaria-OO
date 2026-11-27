package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, double valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, data, categoria);
    }

    public Receita(String nome, String descricao, double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, categoria);
    }

    @Override
    protected void validarCompatibilidadeCategoria(Categoria categoria) throws CategoriaNaoDefinidaException {
        if (categoria.getTipoDeTrasacao() != TipoDeTransacao.RECEITAS) {
            throw new CategoriaNaoDefinidaException(
                    "Categoria '" + categoria.getNome() + "' é de despesa e não pode ser usada em uma Receita.");
        }
    }

    @Override
    public double calcularEfeitoNoSaldo() {
        return +this.valor;
    }

    @Override
    public String getTipoTexto() {
        return "RECEITA";
    }
}
