package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;

public class Categoria {
    
    private final String nome;
    private final  TipoDeTransacao tipoDeTransacao;

    // Construtor 
    public Categoria(String nome, TipoDeTransacao tipoDeTransacao) 
    throws NomeInvalidoOuNuloException, 
           CategoriaNaoDefinidaException {
        
        if (nome == null || nome.trim().isEmpty()){
            throw new NomeInvalidoOuNuloException(
                "O nome da categoria não pode ser nulo ou vazio."
            );
        }
        if  (tipoDeTransacao == null){
            throw new CategoriaNaoDefinidaException(
                "Tipo de trasanção não pode ser nulo ou vazio."
            );
        }
        this.nome = nome.trim();
        this.tipoDeTransacao = tipoDeTransacao;
    }

    // Retrona o nome da categoria 
    public String getNome() {
        return nome;
    }
    
    // Retorna o tipo de transação 
    public TipoDeTransacao getTipoDeTransacao(){
        return tipoDeTransacao;
    }

    // Representação textual
    @Override
    public String toString(){
        return nome + " (" + tipoDeTransacao + ")";
    }
}
