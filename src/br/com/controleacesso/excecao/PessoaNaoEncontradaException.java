package br.com.controleacesso.excecao;

public class PessoaNaoEncontradaException extends Exception {

    public PessoaNaoEncontradaException(String cpf) {
        super("Nenhuma pessoa cadastrada com o CPF " + cpf);
    }
}
