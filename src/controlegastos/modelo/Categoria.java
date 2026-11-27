package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;

public class Categoria {
    private String nome;
    private TipoDeTransacao tipoDeTrasacao;

    public Categoria(String nome, TipoDeTransacao tipoDeTrasacao) throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException {
        if (nome == null || nome.trim().equals("")){
            throw new NomeInvalidoOuNuloException("O nome da categoria não pode ser nulo ou vazio.");
        }
        if  (tipoDeTrasacao == null){
            throw new CategoriaNaoDefinidaException("Tipo de trasanção não pode ser nulo ou vazio.");
        }
        this.nome = nome;
        this.tipoDeTrasacao = tipoDeTrasacao;
    }

    public String getNome() {
        return nome;
    }
    public TipoDeTransacao getTipoDeTrasacao(){
        return tipoDeTrasacao;
    }

    @Override
    public String toString(){
        return nome + " (" + tipoDeTrasacao + ")";
    }
}
