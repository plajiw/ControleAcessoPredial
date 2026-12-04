package br.com.controleacesso.modelo;

public class Area {

    private String nome;
    private TipoArea tipo;
    private String bloco;

    public Area(String nome, TipoArea tipo, String bloco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da área não pode ser vazio.");
        }
        if (tipo == TipoArea.BLOCO && (bloco == null || bloco.isBlank())) {
            throw new IllegalArgumentException("Área do tipo bloco precisa ter o bloco informado.");
        }
        this.nome = nome;
        this.tipo = tipo;
        this.bloco = bloco;
    }

    public String getNome() {
        return nome;
    }

    public TipoArea getTipo() {
        return tipo;
    }

    public String getBloco() {
        return bloco;
    }

    public boolean ehDoBloco(String bloco) {
        return tipo == TipoArea.BLOCO && this.bloco.equalsIgnoreCase(bloco);
    }

    @Override
    public String toString() {
        return nome + " (" + tipo + ")";
    }
}
