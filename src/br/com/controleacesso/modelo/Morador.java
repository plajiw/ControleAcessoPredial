package br.com.controleacesso.modelo;

public class Morador extends Pessoa {

    private String bloco;
    private String apartamento;

    public Morador(String nome, String cpf, String bloco, String apartamento) {
        super(nome, cpf);
        if (bloco == null || bloco.isBlank()) {
            throw new IllegalArgumentException("O bloco não pode ser vazio.");
        }
        if (apartamento == null || apartamento.isBlank()) {
            throw new IllegalArgumentException("O apartamento não pode ser vazio.");
        }
        this.bloco = bloco.toUpperCase();
        this.apartamento = apartamento;
    }

    public String getBloco() {
        return bloco;
    }

    public String getApartamento() {
        return apartamento;
    }

    @Override
    public boolean podeAcessar(Area area) {
        if (area.getTipo() == TipoArea.AREA_COMUM) {
            return true;
        }
        return area.ehDoBloco(bloco);
    }

    @Override
    public String getTipo() {
        return "Morador";
    }

    @Override
    public String toString() {
        return super.toString() + " | Bloco: " + bloco + " | Apto: " + apartamento;
    }
}
