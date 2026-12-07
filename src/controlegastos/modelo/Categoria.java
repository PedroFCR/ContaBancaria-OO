package controlegastos.modelo;
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import java.util.Objects;
// Representa a categoria usada para classificar uma transação.
public class Categoria {
    // Os atributos não podem ser alterados depois da criação da categoria.
    private final String nome;
    private final TipoDeTransacao tipoDeTrasacao;
    // Construtor que recebe o nome e o tipo da categoria.
    public Categoria(String nome, TipoDeTransacao tipoDeTrasacao) throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException {
        // Verifica se o nome está preenchido.
        if (nome == null || nome.trim().equals("")){
            throw new NomeInvalidoOuNuloException("O nome da categoria não pode ser nulo ou vazio.");
        }
        // Verifica se o tipo da categoria foi informado.
        if  (tipoDeTrasacao == null){
            throw new CategoriaNaoDefinidaException("Tipo de trasanção não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
        this.tipoDeTrasacao = tipoDeTrasacao;
    }
    // Retorna o nome da categoria.
    public String getNome() {
        return nome;
    }
    // Retorna o tipo da categoria.
    public TipoDeTransacao getTipoDeTrasacao(){
        return tipoDeTrasacao;
    }
    // Categorias com o mesmo nome e tipo são consideradas iguais.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Categoria outra = (Categoria) obj;
        return nome.equals(outra.nome) && tipoDeTrasacao == outra.tipoDeTrasacao;
    }
    @Override
    // Gera um código de acordo com os mesmos atributos usados no equals.
    public int hashCode() {
        return Objects.hash(nome, tipoDeTrasacao);
    }
    @Override
    // Mostra o nome e o tipo da categoria.
    public String toString(){
        return nome + " (" + tipoDeTrasacao + ")";
    }
}
