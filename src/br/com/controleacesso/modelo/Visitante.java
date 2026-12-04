package br.com.controleacesso.modelo;

import java.time.LocalTime;

import br.com.controleacesso.contrato.HorarioRestrito;

public class Visitante extends Pessoa implements HorarioRestrito {

    private static final LocalTime INICIO = LocalTime.of(8, 0);
    private static final LocalTime FIM = LocalTime.of(22, 0);

    private Morador moradorResponsavel;

    public Visitante(String nome, String cpf, Morador moradorResponsavel) {
        super(nome, cpf);
        if (moradorResponsavel == null) {
            throw new IllegalArgumentException("O visitante precisa de um morador responsável.");
        }
        this.moradorResponsavel = moradorResponsavel;
    }

    public Morador getMoradorResponsavel() {
        return moradorResponsavel;
    }

    @Override
    public boolean podeAcessar(Area area) {
        if (area.getTipo() == TipoArea.AREA_COMUM) {
            return true;
        }
        return area.ehDoBloco(moradorResponsavel.getBloco());
    }

    @Override
    public boolean estaNoHorarioPermitido(LocalTime horario) {
        return !horario.isBefore(INICIO) && !horario.isAfter(FIM);
    }

    @Override
    public String getHorarioPermitido() {
        return INICIO + " às " + FIM;
    }

    @Override
    public String getTipo() {
        return "Visitante";
    }

    @Override
    public String toString() {
        return super.toString() + " | Visita: " + moradorResponsavel.getNome() + " (Bloco " + moradorResponsavel.getBloco()
                + ", Apto " + moradorResponsavel.getApartamento() + ")";
    }
}
