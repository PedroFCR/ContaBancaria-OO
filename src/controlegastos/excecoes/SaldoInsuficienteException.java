package controlegastos.excecoes;
// Exceção utilizada quando uma operação deixaria o saldo negativo.
public class SaldoInsuficienteException extends ControleGastosException {
    // Envia a mensagem de erro para o construtor da classe mãe.
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
