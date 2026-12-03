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
                
        super(nome, descricao, valor, data, Transacao.validarCategoria(
            categoria, TipoDeTransacao.DESPESAS
        ));
    }

    // Construtor sem data: utiliza a data atual
    public Despesa(String nome, String descricao, 
                   double valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, 
                   CategoriaNaoDefinidaException, 
                   ValorInvalidoException {
                
        super(nome, descricao, valor, LocalDate.now(), categoria);
      
    }

    // Tipo de transação esperado
    @Override
    protected TipoDeTransacao getTipoDeTransacaoEsperado(){
        return TipoDeTransacao.DISPESAS;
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
