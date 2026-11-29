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
        
        super(nome, descricao, valor, data, 
              Transacao.validarCategoria(
                 categoria, TipoDeTransacao.RECEITAS
        ));
      
    }

    // Construtor sem data: utiliza a data atual 
    public Receita(String nome, String descricao, 
                   double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {
                
        this (nome, descricao, valor, LocalDate.now(), categoria);
       
    }

    // Tipo de categoria esperado 
    @Override
    protected TipoDeTransacao getTipoDeTransacaoEsperado(){
        return TipoDeTransacao.RECEITAS;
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
