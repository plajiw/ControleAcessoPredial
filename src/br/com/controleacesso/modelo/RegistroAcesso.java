package br.com.controleacesso.modelo;

import java.time.LocalTime;

public class RegistroAcesso {

    private Pessoa pessoa;
    private Area area;
    private LocalTime horario;
    private boolean liberado;
    private String motivo;

    public RegistroAcesso(Pessoa pessoa, Area area, LocalTime horario, boolean liberado, String motivo) {
        this.pessoa = pessoa;
        this.area = area;
        this.horario = horario;
        this.liberado = liberado;
        this.motivo = motivo;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public Area getArea() {
        return area;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public boolean isLiberado() {
        return liberado;
    }

    public String getMotivo() {
        return motivo;
    }

    @Override
    public String toString() {
        String situacao = liberado ? "LIBERADO" : "NEGADO";
        return horario + " | " + pessoa.getNome() + " (" + pessoa.getTipo() + ") | "
                + area.getNome() + " | " + situacao + " | " + motivo;
    }
}
