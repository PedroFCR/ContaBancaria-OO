package controlegastos.modelo;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;


import java.util.ArrayList;
import java.util.List;

public class Conta {
 private Titular titular;
 private double saldo;
 private List<Transacao> transacoes;

 public Conta(Titular titular) throws NomeInvalidoOuNuloException {
      if (titular == null) {
          throw new NomeInvalidoOuNuloException("O titular não pode ser nulo");
      }
      this.titular = titular;
      this.saldo = 0.0;
      this.transacoes = new ArrayList<>();
 }
 public double registrarTransacao(Transacao transacao)throws ValorInvalidoException, SaldoInsuficienteException {
     if  (transacao == null) {
         throw new ValorInvalidoException ("A trasação não pode ser nula.");
     }
     if (transacao.getCategoria().getTipoDeTrasacao() == TipoDeTransacao.RECEITAS){
         this.saldo += transacao.getValor();
     }
     else if  (transacao.getCategoria().getTipoDeTrasacao() == TipoDeTransacao.DISPESAS){
         if (transacao.getValor() > this.saldo){
             throw new SaldoInsuficienteException("O saldo da conta é insuficiente");
         }
         this.saldo -= transacao.getValor();
     }
     this.transacoes.add(transacao);
     return this.saldo;
 }
    public Titular getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }

    @Override
    public String toString() {
        return "Conta de " + titular.getNome() + " | Saldo: R$ " + saldo + " | Transações: " + transacoes.size();
    }
}
