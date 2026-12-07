package controlegastos.excecoes;
// Exceção utilizada quando um dado textual obrigatório está inválido.
public class NomeInvalidoOuNuloException extends ControleGastosException {
    // Envia a mensagem de erro para o construtor da classe mãe.
    public NomeInvalidoOuNuloException(String mensagem) {
        super(mensagem);
    }
}
