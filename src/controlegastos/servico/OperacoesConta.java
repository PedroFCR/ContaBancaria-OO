package controlegastos.servico;
import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.Transacao;
import java.time.LocalDate;
// Define as operações que uma classe de conta deve implementar.
public interface OperacoesConta {
    // Adiciona uma transação à conta.
    void inserirTransacao(Transacao transacao) throws ControleGastosException;
    // Atualiza os dados de uma transação existente.
    void atualizarTransacao(int id, String novoNome, String novaDescricao, double novoValor,
                            LocalDate novaData, Categoria novaCategoria) throws ControleGastosException;
    // Remove uma transação pelo ID.
    void removerTransacao(int id) throws ControleGastosException;
    // Consulta o saldo atual.
    double getSaldo();
    // Exibe o extrato completo.
    void imprimirExtrato();
}
