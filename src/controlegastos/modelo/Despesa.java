package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;

public class Despesa extends Transacao {

    // Construtor com data
    public Despesa(String nome, String descricao, double valor, 
                   LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {
                
        super(nome, descricao, valor, data, categoria);
        validarCompatibilidadeCategoria(categoria);
    }

    // Construtor sem data: utiliza a data atual
    public Despesa(String nome, String descricao, 
                   double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {
                
        super(nome, descricao, valor, categoria);
        validarCompatibilidadeCategoria(categoria);
    }

    // Verifica se a categoria pertence a uma despesa
    @Override
    protected void validarCompatibilidadeCategoria(Categoria categoria) 
     throws CategoriaNaoDefinidaException {
         
        if (categoria.getTipoDeTrasacao() != TipoDeTransacao.DISPESAS) {
            
            throw new CategoriaNaoDefinidaException(
                    "Categoria '" + categoria.getNome()
                + "' é de receita e não pode ser usada em uma Despesa."
            );
        }
    }

    // Despesa diminui o saldo 
    @Override
    public double calcularEfeitoNoSaldo() {
        return -getValor();
    }

    // Retorna o tipo da transação 
    @Override
    public String getTipoTexto() {
        return "DESPESA";
    }
}
