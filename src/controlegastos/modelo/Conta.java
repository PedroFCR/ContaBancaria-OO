package controlegastos.modelo;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.servico.OperacoesConta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Conta implements OperacoesConta {
    
    private final Titular titular;
    private final double saldoInicial;
    private double saldo;
    private final List<Transacao> transacoes;

    // Construtor com saldo inicial igual a zero 
    public Conta(Titular titular) {
        if (tirular ==  null) {
            throw new IllegalArgumentException("A conta deve possuir um titular.");
        }
        
        this.titular = titular;
        this.saldoInicial = 0.0;
        this.saldo = 0.0;
        this.transacoes = new ArrayList<>();
    }
    
    // Construtor com saldo inicial informado
    public Conta(Titular titular, double saldoInicial)
     throws ValorInvalidoException {

         if (titular == null) {
             throw new IllegalArgumentException("A conta deve possuir um titular.");
             {
                 
        if ( !Double.isFinite(saldoInicial) || saldoInicial < 0) {
            throw new ValorInvalidoException(
                "O saldo inicial da conta não pode ser negativo.");
        }
                 
        this.titular = titular;
        this.saldoInicial = saldoInicial;
        this.saldo = saldoInicial;
        this.transacoes = new ArrayList<>();
    }

    // Inserir uma transação 
    public void inserirTransacao(Transacao transacao) 
        throws ControleGastosException {
        
        if (transacao == null) {
            throw new ValorInvalidoException(
                "A transação não pode ser nula.");
        }
        
        double efeito = transacao.calcularEfeitoNoSaldo();
        double novoSaldo = this.saldo + efeito;

        if (novoSaldo < 0) {
            throw new SaldoInsuficienteException(
                    String.format(
                        "Saldo insuficiente. Disponível: R$ %.2f | Valor pretendido: R$ %.2f",
                            this.saldo, 
                            transacao.getValor()));
        }

        this.transacoes.add(transacao);
        this.saldo = novoSaldo;
    }

    public void atualizarTransacao(int id, String novoNome, String novaDescricao, double novoValor, LocalDate novaData, Categoria novaCategoria) 
        throws ControleGastosException {
        
        Transacao alvo = buscarPorId(id);
        
        if (alvo == null) {
            throw new ValorInvalidoException(
                "Transação com ID " + id + " não encontrada.");
        }

        double efeitoAntigo = alvo.calcularEfeitoNoSaldo();
        
        double efeitoNovo; 

        if (alvo instanceof Receita){
            efeitoNovo == novoValor;
        } else {
            efeitoNovo = -novoValor;
        }
        
        double saldoSimulado = this.saldo - efeitoAntigo + efeitoNovo;

         if (saldoSimulado < 0) {
            throw new SaldoInsuficienteException(
                    String.format(
                            "Atualização recusada: deixaria o saldo negativo (R$ %.2f). Saldo atual: R$ %.2f",
                            saldoSimulado,
                            this.saldo
                    )
            );
        }

        // Atualiza os dados somente depois das validações
        alvo.atualizarDados(
                novoNome,
                novaDescricao,
                novoValor,
                novaData,
                novaCategoria
        );

        this.saldo = saldoSimulado;
    }

    // Remover uma transação
    public void removerTransacao(int id)
            throws ControleGastosException {

        Transacao alvo = buscarPorId(id);

        if (alvo == null) {
            throw new ValorInvalidoException(
                    "Transação com ID " + id + " não encontrada.");
        }

        double saldoSimulado =
                this.saldo - alvo.calcularEfeitoNoSaldo();

        if (saldoSimulado < 0) {
            throw new SaldoInsuficienteException(
                    String.format(
                            "Remoção recusada: remover a transação #%d deixaria o saldo negativo (R$ %.2f).",
                            id,
                            saldoSimulado
                    )
            );
        }

        this.transacoes.remove(alvo);
        this.saldo = saldoSimulado;
    }

    // Buscar uma transação pelo ID
    public Transacao buscarPorId(int id) {

        for (Transacao t : transacoes) {
            if (t.getId() == id) {
                return t;
            }
        }

        return null;
    }

    // Getters
    public double getSaldo() {
        return saldo;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public Titular getTitular() {
        return titular;
    }

    public List<Transacao> getTransacoes() {
        return Collections.unmodifiableList(transacoes);
    }

    // Imprimir extrato completo
    public void imprimirExtrato() {

        System.out.println(
                "==================== EXTRATO — "
                + titular.getNome()
                + " ===================="
        );

        System.out.printf(
                "%-3s %-8s %-24s %-15s %12s %12s%n",
                "ID",
                "Tipo",
                "Nome",
                "Categoria",
                "Valor (R$)",
                "Saldo (R$)"
        );

        double saldoAcumulado = saldoInicial;

        for (Transacao t : transacoes) {

            double efeito = t.calcularEfeitoNoSaldo();

            saldoAcumulado += efeito;

            System.out.printf(
                    "%2d  %-8s %-24s %-15s %+12.2f %12.2f%n",
                    t.getId(),
                    t.getTipoTexto(),
                    t.getNome(),
                    t.getCategoria().getNome(),
                    efeito,
                    saldoAcumulado
            );
        }

        System.out.println(
                "-------------------------------------------------------------------------------"
        );

        System.out.printf(
                "SALDO FINAL: R$ %.2f%n%n",
                this.saldo
        );
    }

    // Imprimir extrato filtrado por categoria
    public void imprimirExtrato(Categoria filtroCategoria) {

        if (filtroCategoria == null) {
            throw new IllegalArgumentException(
                    "A categoria do filtro não pode ser nula.");
        }

        System.out.println(
                "====== EXTRATO FILTRADO ("
                + filtroCategoria.getNome()
                + ") — "
                + titular.getNome()
                + " ======"
        );

        double totalCategoria = 0.0;

        for (Transacao t : transacoes) {

            boolean mesmaCategoria =
                    t.getCategoria().getNome().equalsIgnoreCase(
                            filtroCategoria.getNome())
                    && t.getCategoria().getTipoDeTrasacao()
                    == filtroCategoria.getTipoDeTrasacao();

            if (mesmaCategoria) {

                double efeito = t.calcularEfeitoNoSaldo();

                totalCategoria += efeito;

                System.out.printf(
                        "%2d  %-8s %-24s %+12.2f%n",
                        t.getId(),
                        t.getTipoTexto(),
                        t.getNome(),
                        efeito
                );
            }
        }

        System.out.printf(
                "TOTAL NA CATEGORIA: R$ %.2f%n%n",
                totalCategoria
        );
    }
}
}
