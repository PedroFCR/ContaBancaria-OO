package controlegastos.modelo;
import controlegastos.excecoes.ControleGastosException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import controlegastos.servico.OperacoesConta;
// Classe responsável por controlar o saldo e as transações da conta.
public class Conta implements OperacoesConta {
    // Atributos que guardam o titular, os saldos e a lista de transações.
    private Titular titular;
    private final double saldoInicial;
    private double saldo;
    private final List<Transacao> transacoes;
    // Construtor para uma conta que começa com saldo zero.
    public Conta(Titular titular) {
        // Impede criar uma conta sem titular.
        if (titular == null) {
            throw new IllegalArgumentException("A conta deve possuir um titular.");
        }
        this.titular = titular;
        this.saldoInicial = 0.0;
        this.saldo = 0.0;
        this.transacoes = new ArrayList<>();
    }
    // Construtor sobrecarregado para informar um saldo inicial.
    public Conta(Titular titular, double saldoInicial) throws ValorInvalidoException {
        // Impede criar uma conta sem titular.
        if (titular == null) {
            throw new IllegalArgumentException("A conta deve possuir um titular.");
        }
        // Verifica se o saldo inicial é válido e não é negativo.
        if (!Double.isFinite(saldoInicial) || saldoInicial < 0) {
            throw new ValorInvalidoException("O saldo inicial deve ser finito e não negativo.");
        }
        this.titular = titular;
        this.saldoInicial = saldoInicial;
        this.saldo = saldoInicial;
        this.transacoes = new ArrayList<>();
    }
    @Override
    // Insere uma transação e atualiza o saldo se a operação for válida.
    public void inserirTransacao(Transacao transacao) throws ControleGastosException {
        if (transacao == null) {
            throw new ValorInvalidoException("A transação não pode ser nula.");
        }
        // Impede inserir a mesma transação mais de uma vez na conta.
        if (buscarPorId(transacao.getId()) != null) {
            throw new ValorInvalidoException("Já existe uma transação com esse ID.");
        }
        // Calcula o efeito de uma receita ou despesa no saldo.
        double efeito = transacao.calcularEfeitoNoSaldo();
        double novoSaldo = this.saldo + efeito;
        // Verifica se o resultado do cálculo é um número finito.
        if (!Double.isFinite(novoSaldo)) {
            throw new ValorInvalidoException("A operação produziria um saldo inválido.");
        }
        // Impede que a operação deixe a conta com saldo negativo.
        if (novoSaldo < 0) {
            throw new SaldoInsuficienteException(
                    String.format("Saldo insuficiente. Disponível: R$ %.2f | Valor pretendido: R$ %.2f",
                            this.saldo, transacao.getValor()));
        }
        // Adiciona a transação somente depois das validações.
        this.transacoes.add(transacao);
        this.saldo = novoSaldo;
    }
    @Override
    // Atualiza uma transação existente a partir do seu ID.
    public void atualizarTransacao(int id, String novoNome, String novaDescricao, double novoValor, LocalDate novaData, Categoria novaCategoria) throws ControleGastosException {
        // Procura a transação antes de realizar a operação.
        Transacao alvo = buscarPorId(id);
        if (alvo == null) {
            throw new ValorInvalidoException("Transação com ID " + id + " não encontrada.");
        }
        // Valida os novos dados e simula o saldo antes de alterar o objeto.
        alvo.validarCampos(novoNome, novaDescricao, novoValor, novaCategoria);
        // Retira o efeito antigo e considera o novo valor para simular o saldo.
        double efeitoAntigo = alvo.calcularEfeitoNoSaldo();
        double efeitoNovo = (alvo instanceof Receita) ? +novoValor : -novoValor;
        double saldoSimulado = this.saldo - efeitoAntigo + efeitoNovo;
        if (!Double.isFinite(saldoSimulado)) {
            throw new ValorInvalidoException("A atualização produziria um saldo inválido.");
        }
        if (saldoSimulado < 0) {
            throw new SaldoInsuficienteException(
                    String.format("Atualização recusada: deixaria o saldo negativo (R$ %.2f). Saldo atual: R$ %.2f",
                            saldoSimulado, this.saldo));
        }
        // Altera a transação somente depois de confirmar o saldo simulado.
        alvo.atualizarDados(novoNome, novaDescricao, novoValor, novaData, novaCategoria);
        this.saldo = saldoSimulado;
    }
    @Override
    // Remove uma transação e desfaz seu efeito no saldo.
    public void removerTransacao(int id) throws ControleGastosException {
        // Procura a transação antes de realizar a operação.
        Transacao alvo = buscarPorId(id);
        if (alvo == null) {
            throw new ValorInvalidoException("Transação com ID " + id + " não encontrada.");
        }
        // Simula o saldo caso a transação seja removida.
        double saldoSimulado = this.saldo - alvo.calcularEfeitoNoSaldo();
        if (!Double.isFinite(saldoSimulado)) {
            throw new ValorInvalidoException("A remoção produziria um saldo inválido.");
        }
        if (saldoSimulado < 0) {
            throw new SaldoInsuficienteException(
                    String.format("Remoção recusada: remover a transação #%d deixaria o saldo negativo (R$ %.2f).",
                            id, saldoSimulado));
        }
        // Remove a transação e atualiza o saldo após as verificações.
        this.transacoes.remove(alvo);
        this.saldo = saldoSimulado;
    }
    // Percorre a lista para encontrar a transação pelo ID.
    public Transacao buscarPorId(int id) {
        for (Transacao t : transacoes) {
            if (t.getId() == id) {
                return t;
            }
        }
        // Retorna null quando a transação não é encontrada.
        return null;
    }
    @Override
    // Retorna o saldo atual da conta.
    public double getSaldo() {
        return saldo;
    }
    // Retorna o titular da conta.
    public Titular getTitular() {
        return titular;
    }
    // Retorna a lista sem permitir inserções ou remoções por quem a consulta.
    public List<Transacao> getTransacoes() {
        return Collections.unmodifiableList(transacoes);
    }
    @Override
    // Mostra todas as transações e a evolução do saldo.
    public void imprimirExtrato() {
        System.out.println("==================== EXTRATO — " + titular.getNome() + " ====================");
        System.out.printf("%-3s %-8s %-24s %-15s %12s %12s%n",
                "ID", "Tipo", "Nome", "Categoria", "Valor (R$)", "Saldo (R$)");
        // Começa com o saldo que a conta tinha ao ser criada.
        double saldoAcumulado = saldoInicial;
        for (Transacao t : transacoes) {
            double efeito = t.calcularEfeitoNoSaldo();
            saldoAcumulado += efeito;
            System.out.printf("%2d  %-8s %-24s %-15s %+12.2f %12.2f%n",
                    t.getId(),
                    t.getTipoTexto(),
                    t.getNome(),
                    t.getCategoria().getNome(),
                    efeito,
                    saldoAcumulado);
        }
        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("SALDO FINAL: R$ %.2f%n%n", this.saldo);
    }
    // Sobrecarga que mostra apenas as transações de uma categoria.
    public void imprimirExtrato(Categoria filtroCategoria) {
        if (filtroCategoria == null) {
            throw new IllegalArgumentException("A categoria do filtro não pode ser nula.");
        }
        System.out.println("====== EXTRATO FILTRADO (" + filtroCategoria.getNome() + ") — " + titular.getNome() + " ======");
        double totalCategoria = 0.0;
        for (Transacao t : transacoes) {
            // Compara o nome e o tipo da categoria usando equals.
            if (t.getCategoria().equals(filtroCategoria)) {
                double efeito = t.calcularEfeitoNoSaldo();
                totalCategoria += efeito;
                System.out.printf("%2d  %-8s %-24s %+12.2f%n",
                        t.getId(), t.getTipoTexto(), t.getNome(), efeito);
            }
        }
        System.out.printf("TOTAL NA CATEGORIA: R$ %.2f%n%n", totalCategoria);
    }
}
