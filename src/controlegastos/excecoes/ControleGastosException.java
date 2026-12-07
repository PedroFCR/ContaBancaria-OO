package controlegastos.excecoes;
// Classe mãe das exceções personalizadas do sistema.
public class ControleGastosException extends Exception {
    // Envia a mensagem de erro para o construtor da classe mãe.
    public ControleGastosException(String mensagem) {
        super(mensagem);
    }
}
