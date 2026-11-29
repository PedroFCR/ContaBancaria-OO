package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;

public class Receita extends Transacao {

    // Construtor com data 
    public Receita(String nome, String descricao, double valor, 
                   LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException,
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {
                
        super(nome, descricao, valor, data, categoria);
                
        validarCompatibilidadeCategoria(categoria);
    }

    // Construtor sem data: utiliza a data atual
    public Receita(String nome, String descricao, 
                   double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {
                
        super(nome, descricao, valor, categoria);

        validarCompatibilidadeCategoria(categoria);
    }

    // Verifica se a categoria pertence a uma receita 
    @Override
    protected void validarCompatibilidadeCategoria(Categoria categoria) 
    throws CategoriaNaoDefinidaException {
        
        if (categoria.getTipoDeTrasacao() != TipoDeTransacao.RECEITAS) {
            throw new CategoriaNaoDefinidaException(
                    "Categoria '" + categoria.getNome() 
                + "' é de despesa e não pode ser usada em uma Receita."
            );
        }
    }

    // Receita aumenta o saldo 
    @Override
    public double calcularEfeitoNoSaldo() {
        return getValor();
    }

    // Retorna o tipo da transação 
    @Override
    public String getTipoTexto() {
        return "RECEITA";
    }
}
