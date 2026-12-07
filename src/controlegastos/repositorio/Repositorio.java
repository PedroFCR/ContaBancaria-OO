package controlegastos.repositorio;

import controlegastos.modelo.Transacao;
import java.util.Collections;
import java.util.List;

// Polimorfismo paramétrico: o repositório aceita tipos de Transacao.
public class Repositorio<T extends Transacao> {
    // Guarda uma referência para a lista de transações consultada.
    private final List<T> itens;

    // Recebe a lista e impede alterações diretas em sua estrutura.
    public Repositorio(List<T> itens) {
        this.itens = Collections.unmodifiableList(itens);
    }

    // Busca uma transação sem alterar a lista da conta.
    public T buscarPorId(int id) {
        for (T item : itens) {
            if (item.getId() == id) {
                return item;
            }
        }
        // Retorna null se não encontrar o ID informado.
        return null;
    }

    // Retorna a lista disponível para consulta.
    public List<T> listar() {
        return itens;
    }
}
