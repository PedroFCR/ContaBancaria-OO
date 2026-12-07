package controlegastos.excecoes;
// Exceção utilizada quando a categoria não foi definida ou é incompatível.
public class CategoriaNaoDefinidaException extends ControleGastosException {
    // Envia a mensagem de erro para o construtor da classe mãe.
    public CategoriaNaoDefinidaException(String mensagem) {
        super(mensagem);
    }
}
