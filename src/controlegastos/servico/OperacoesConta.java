package controlegastos.servico;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.Transacao;
import java.time.LocalDate;

public interface OperacoesConta {
    void inserirTransacao(Transacao transacao) throws ControleGastosException;

    void atualizarTransacao(int id, String novoNome, String novaDescricao, double novoValor,
                            LocalDate novaData, Categoria novaCategoria) throws ControleGastosException;

    void removerTransacao(int id) throws ControleGastosException;

    double getSaldo();

    void imprimirExtrato();
}
