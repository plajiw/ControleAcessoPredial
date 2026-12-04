package br.com.controleacesso.modelo;

import java.time.LocalTime;

import br.com.controleacesso.contrato.HorarioRestrito;

public class Prestador extends Pessoa implements HorarioRestrito {

    private static final LocalTime INICIO = LocalTime.of(8, 0);
    private static final LocalTime FIM = LocalTime.of(18, 0);

    private String servico;
    private Area areaServico;

    public Prestador(String nome, String cpf, String servico, Area areaServico) {
        super(nome, cpf);
        if (servico == null || servico.isBlank()) {
            throw new IllegalArgumentException("O serviço não pode ser vazio.");
        }
        if (areaServico == null) {
            throw new IllegalArgumentException("O prestador precisa de uma área de serviço.");
        }
        this.servico = servico;
        this.areaServico = areaServico;
    }

    public String getServico() {
        return servico;
    }

    public Area getAreaServico() {
        return areaServico;
    }

    @Override
    public boolean podeAcessar(Area area) {
        return area.getNome().equals(areaServico.getNome());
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
        return "Prestador";
    }

    @Override
    public String toString() {
        return super.toString() + " | Serviço: " + servico + " | Local: " + areaServico.getNome();
    }
}
