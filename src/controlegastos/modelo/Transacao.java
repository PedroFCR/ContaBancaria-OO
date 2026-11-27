package controlegastos.modelo;
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.time.LocalDate;

public class Transacao {
    private String descricao;
    private double valor;
    private LocalDate data;
    private Categoria categoria;

    public Transacao(String descricao, double valor, LocalDate data, Categoria categoria)throws NomeInvalidoOuNuloException, ValorInvalidoException, CategoriaNaoDefinidaException {
        if (descricao == null || descricao.trim().equals("")) {
            throw new NomeInvalidoOuNuloException("A descrição da transação não pode ser nula ou vazia.");
        }
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor da trasação não poder ser menor ou igual a zero.");
        }
        if (categoria == null){
            throw new CategoriaNaoDefinidaException("A Categoria não pode ser nulo ou vazio");
        }
        if (data == null){
            throw new NomeInvalidoOuNuloException("A data não pode ser nulo ou vazio");
        }
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }
    public String getDescricao() {
        return descricao;
    }
    public double getValor() {
        return valor;
    }
    public LocalDate getData() {
        return data;
    }
    public Categoria getCategoria() {
        return categoria;
    }
  @Override
    public String toString() {
        return data + " - " + descricao + " | " + categoria + " | R$ " + valor;
  }
}
