package controlegastos.modelo;
import controlegastos.excecoes.NomeInvalidoOuNuloException;

public class Titular {
    private  String nome;
    private String cpf;

    public Titular(String nome, String cpf) throws NomeInvalidoOuNuloException {

        if (nome == null || nome.trim().equals("")) {
            throw new NomeInvalidoOuNuloException("O nome do titular não pode ser nulo ou vazio.");
        }
        if (cpf == null || cpf.trim().equals("")) {
            throw new NomeInvalidoOuNuloException ("O CPF do titular não pode ser nulo ou vazio.");
        }
        this.nome = nome;
        this.cpf = cpf;
    }
     public String getNome() {
        return this.nome;
     }
     public String getCpf() {
        return this.cpf;
     }
     @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
     }
}

