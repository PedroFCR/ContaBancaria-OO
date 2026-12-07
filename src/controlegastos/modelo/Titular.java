package controlegastos.modelo;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
// Representa a pessoa responsável pela conta.
public class Titular {
    // Atributos que armazenam os dados pessoais do titular.
    private  String nome;
    private String cpf;
    // Construtor que recebe e valida os dados do titular.
    public Titular(String nome, String cpf) throws NomeInvalidoOuNuloException {
        // Verifica se o nome está preenchido.
        if (nome == null || nome.trim().equals("")) {
            throw new NomeInvalidoOuNuloException("O nome do titular não pode ser nulo ou vazio.");
        }
        // Verifica se o CPF está preenchido, sem validar seus dígitos.
        if (cpf == null || cpf.trim().equals("")) {
            throw new NomeInvalidoOuNuloException ("O CPF do titular não pode ser nulo ou vazio.");
        }
        this.nome = nome;
        this.cpf = cpf;
    }
     // Retorna o nome do titular.
     public String getNome() {
        return this.nome;
     }
     // Retorna o CPF do titular.
     public String getCpf() {
        return this.cpf;
     }
     // Mostra os dados do titular em formato de texto.
     @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
     }
}
