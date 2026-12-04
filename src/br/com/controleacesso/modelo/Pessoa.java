package br.com.controleacesso.modelo;

public abstract class Pessoa {

    private String nome;
    private String cpf;
    private boolean bloqueado;

    public Pessoa(String nome, String cpf) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (!cpfValido(cpf)) {
            throw new IllegalArgumentException("O CPF deve ter 11 números.");
        }
        this.nome = nome;
        this.cpf = cpf;
        this.bloqueado = false;
    }

    private boolean cpfValido(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return false;
        }
        for (int i = 0; i < cpf.length(); i++) {
            if (!Character.isDigit(cpf.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void bloquear() {
        bloqueado = true;
    }

    public void desbloquear() {
        bloqueado = false;
    }

    public boolean estaBloqueado() {
        return bloqueado;
    }

    public abstract boolean podeAcessar(Area area);

    public abstract String getTipo();

    @Override
    public String toString() {
        String texto = getTipo() + ": " + nome;
        if (bloqueado) {
            texto = texto + " (BLOQUEADO)";
        }
        return texto + " | CPF: " + cpf;
    }
}
