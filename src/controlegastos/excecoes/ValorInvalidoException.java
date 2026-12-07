package controlegastos.excecoes;
// Exceção utilizada quando um valor ou uma operação é inválida.
public class ValorInvalidoException extends ControleGastosException {
    // Envia a mensagem de erro para o construtor da classe mãe.
    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}
