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
    
    // Armazena o titular responsável pela conta.
    private final Titular titular;

    private final double saldoInicial;
   // Guarda o saldo atual da conta.
    private double saldo;
     // Lista que armazena todas as receitas e despesas.
    private final List<Transacao> transacoes;

    // Construtor cria uma conta com saldo inicial igual a zero 
    public Conta(Titular titular) {
        if (tirular ==  null) {
            throw new IllegalArgumentException("A conta deve possuir um titular.");
        }
        
        this.titular = titular;
        this.saldoInicial = 0.0;
        this.saldo = 0.0;
        
        // Cria uma lista vazia para receber as transações.
        this.transacoes = new ArrayList<>();
    }
    
    // Construtor permite criar uma conta com saldo inicial informado.
    public Conta(Titular titular, double saldoInicial)
     throws ValorInvalidoException {

         if (titular == null) {
             throw new IllegalArgumentException("A conta deve possuir um titular.");
             {
        // Não permite começar a conta com saldo negativo.      
        if ( !Double.isFinite(saldoInicial) || saldoInicial < 0) {
            throw new ValorInvalidoException(
                "O saldo inicial da conta não pode ser negativo.");
        }
                 
        this.titular = titular;
        this.saldoInicial = saldoInicial;
        this.saldo = saldoInicial;
        this.transacoes = new ArrayList<>();
    }
    // Inserir uma transação de receita ou despesa na conta. 
    public void inserirTransacao(Transacao transacao) 
        throws ControleGastosException {

        // Verifica se a transação foi informada.
        if (transacao == null) {
            throw new ValorInvalidoException(
                "A transação não pode ser nula.");
        }

        // Calcula quanto essa transação vai alterar o saldo.
        double efeito = transacao.calcularEfeitoNoSaldo();
        double novoSaldo = this.saldo + efeito;

        // Impede que uma despesa deixe o saldo negativo.
        if (novoSaldo < 0) {
            throw new SaldoInsuficienteException(
                    String.format(
                        "Saldo insuficiente. Disponível: R$ %.2f | Valor pretendido: R$ %.2f",
                            this.saldo, 
                            transacao.getValor()));
        }

        // Se estiver tudo certo, adiciona a transação e atualiza o saldo.
        this.transacoes.add(transacao);
        this.saldo = novoSaldo;
    }

    // Atualiza os dados de uma transação que já está cadastrada.         
    public void atualizarTransacao(int id, String novoNome, String novaDescricao, double novoValor, LocalDate novaData, Categoria novaCategoria) 
        throws ControleGastosException {


        // Procura a transação pelo seu ID.
        Transacao alvo = buscarPorId(id);

        // Verifica se encontrou a transação. 
        if (alvo == null) {
            throw new ValorInvalidoException(
                "Transação com ID " + id + " não encontrada.");
        }

        // Calcula o efeito antigo e o efeito que a atualização terá no saldo.
        double efeitoAntigo = alvo.calcularEfeitoNoSaldo();
        
        double efeitoNovo; 

        if (alvo instanceof Receita){
            efeitoNovo == novoValor;
        } else {
            efeitoNovo = -novoValor;
        }

        // Simula o saldo que ficará depois da atualização. 
        double saldoSimulado = this.saldo - efeitoAntigo + efeitoNovo;


        // Verifica se atualização deixaria o saldo negativo.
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

        // Se a atualização for válida, confirma o novo saldo.
        this.saldo = saldoSimulado;
    }

    // Remover uma transação da conta usando o seu ID.
    public void removerTransacao(int id)
            throws ControleGastosException {

        // Procura a transação que será removida.
        Transacao alvo = buscarPorId(id);

        if (alvo == null) {
            throw new ValorInvalidoException(
                    "Transação com ID " + id + " não encontrada.");
        }

        // Calcula como ficará o saldo depois da remoção 
        double saldoSimulado =
                this.saldo - alvo.calcularEfeitoNoSaldo();

        // Verifica se a remoção deixaria o saldo negativo.
        if (saldoSimulado < 0) {
            throw new SaldoInsuficienteException(
                    String.format(
                            "Remoção recusada: remover a transação #%d deixaria o saldo negativo (R$ %.2f).",
                            id,
                            saldoSimulado
                    )
            );
        }

        // Remove a transação e atualiza o saldo.
        this.transacoes.remove(alvo);
        this.saldo = saldoSimulado;
    }

    // Buscar uma transação pelo ID
    public Transacao buscarPorId(int id) {

        for (Transacao t : transacoes) {

            // Compara o ID informado com o ID de cada transação.
            if (t.getId() == id) {
                return t;
            }
        }

        // Retorna null caso não encontr nenhuma transação 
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

        // Exibe o cabeçalho com as informações de cada coluna. 
        System.out.printf(
                "%-3s %-8s %-24s %-15s %12s %12s%n",
                "ID",
                "Tipo",
                "Nome",
                "Categoria",
                "Valor (R$)",
                "Saldo (R$)"
        );

        // Variável usada para calcular o saldo depois de cada transação. 
        double saldoAcumulado = saldoInicial;

        for (Transacao t : transacoes) {

            // Soma o efeito da receita ou despesa no saldo acumulado.
            double efeito = t.calcularEfeitoNoSaldo();

            saldoAcumulado += efeito;

            // Mostra os dados da transação.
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

        // Mostra o saldo atual da conta.
        System.out.printf(
                "SALDO FINAL: R$ %.2f%n%n",
                this.saldo
        );
    }

    // Imprimir extrato filtrado por categoria específica.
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

        // Armazena a soma dos valores encontrados na categoria.
        double totalCategoria = 0.0;

        for (Transacao t : transacoes) {

            boolean mesmaCategoria =
                    t.getCategoria().getNome().equalsIgnoreCase(
                            filtroCategoria.getNome())
                    && t.getCategoria().getTipoDeTrasacao()
                    == filtroCategoria.getTipoDeTrasacao();

            // Verifica se a categoria da transaçãi é igual à categoria escolhida.
            if (mesmaCategoria) {

                double efeito = t.calcularEfeitoNoSaldo();
                totalCategoria += efeito;

                // Mostra somente os dados das transações encontradas.
                System.out.printf(
                        "%2d  %-8s %-24s %+12.2f%n",
                        t.getId(), t.getTipoTexto(), t.getNome(), efeito
                );
            }
        }

             // Mostra o resultado da soma na categoria. 
             System.out.printf(
                "TOTAL NA CATEGORIA: R$ %.2f%n%n",
                totalCategoria
        );
    }
}
}
