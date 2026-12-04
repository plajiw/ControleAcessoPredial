package br.com.controleacesso.contrato;

import java.time.LocalTime;

public interface HorarioRestrito {

    boolean estaNoHorarioPermitido(LocalTime horario);

    String getHorarioPermitido();
}
