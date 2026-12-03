package controlegastos.modelo;
import controlegastos.excecoes.NomeInvalidoOuNuloException;

public class Titular {

    // Atributos que armazenam os dados pessoais do titular.
    // O private impede o acesso direto de outras classes.
    // O final evita que esses dados sejam modificados depois da criação.
    private final String nome;
    private final String cpf;

    // Construtor reponsável por receber o nome e o CPF do titular.
    public Titular(String nome, String cpf) 
    throws NomeInvalidoOuNuloException {

        // Verifica se o nome foi imformado corretamente.
        // O trim() remove espaços extras e o isEmpty() verifica se ficou vazio.
        if (nome == null || nome.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException(
                "O nome do titular não pode ser nulo ou vazio."
            );
        }

        // Verifica se o CPF foi informado. 
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException(
                "O CPF do titular não pode ser nulo ou vazio."
            );
        }

        // Armazena os dados sem espaços desnecessários nas extremidades. 
        this.nome = nome.trim();
        this.cpf = cpf.trim();
    }
    
     // Retorna o nome do titular.
     public String getNome() {
        return nome;
     }

    // Rtorna o CPF do titular.
     public String getCpf() {
        return cpf;
     }

    // Retorna os dados do titular em formato de texto.
    // Esse método faculita a exibição das informações do objeto.
     @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
     }
}

