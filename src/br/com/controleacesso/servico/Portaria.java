package br.com.controleacesso.servico;

import java.time.LocalTime;
import java.util.ArrayList;

import br.com.controleacesso.contrato.HorarioRestrito;
import br.com.controleacesso.excecao.AcessoNegadoException;
import br.com.controleacesso.excecao.PessoaNaoEncontradaException;
import br.com.controleacesso.modelo.Area;
import br.com.controleacesso.modelo.Pessoa;
import br.com.controleacesso.modelo.RegistroAcesso;
import br.com.controleacesso.modelo.Visitante;

public class Portaria {

    private ArrayList<Pessoa> pessoas = new ArrayList<>();
    private ArrayList<Area> areas = new ArrayList<>();
    private ArrayList<RegistroAcesso> registros = new ArrayList<>();

    public void cadastrarPessoa(Pessoa pessoa) {
        for (Pessoa p : pessoas) {
            if (p.getCpf().equals(pessoa.getCpf())) {
                throw new IllegalArgumentException("Já existe uma pessoa com o CPF " + pessoa.getCpf());
            }
        }
        pessoas.add(pessoa);
    }

    public void cadastrarArea(Area area) {
        areas.add(area);
    }

    public Pessoa buscarPessoa(String cpf) throws PessoaNaoEncontradaException {
        for (Pessoa p : pessoas) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        throw new PessoaNaoEncontradaException(cpf);
    }

    public Area buscarArea(String nome) {
        for (Area a : areas) {
            if (a.getNome().equalsIgnoreCase(nome)) {
                return a;
            }
        }
        return null;
    }

    public boolean existeBloco(String bloco) {
        for (Area a : areas) {
            if (a.ehDoBloco(bloco)) {
                return true;
            }
        }
        return false;
    }

    public void registrarAcesso(String cpf, String nomeArea, LocalTime horario)
            throws AcessoNegadoException, PessoaNaoEncontradaException {
        Pessoa pessoa = buscarPessoa(cpf);
        Area area = buscarArea(nomeArea);
        if (area == null) {
            throw new AcessoNegadoException("Área não encontrada: " + nomeArea);
        }

        if (pessoa.estaBloqueado()) {
            negar(pessoa, area, horario, "Pessoa bloqueada");
        }
        if (pessoa instanceof Visitante) {
            Visitante visitante = (Visitante) pessoa;
            if (visitante.getMoradorResponsavel().estaBloqueado()) {
                negar(pessoa, area, horario, "Morador responsável está bloqueado");
            }
        }
        if (pessoa instanceof HorarioRestrito) {
            HorarioRestrito restrito = (HorarioRestrito) pessoa;
            if (!restrito.estaNoHorarioPermitido(horario)) {
                negar(pessoa, area, horario, "Fora do horário permitido (" + restrito.getHorarioPermitido() + ")");
            }
        }
        if (!pessoa.podeAcessar(area)) {
            negar(pessoa, area, horario, pessoa.getTipo() + " não tem permissão para entrar em " + area.getNome());
        }

        registros.add(new RegistroAcesso(pessoa, area, horario, true, "Acesso permitido"));
    }

    private void negar(Pessoa pessoa, Area area, LocalTime horario, String motivo) throws AcessoNegadoException {
        registros.add(new RegistroAcesso(pessoa, area, horario, false, motivo));
        throw new AcessoNegadoException(motivo);
    }

    public void bloquearPessoa(String cpf) throws PessoaNaoEncontradaException {
        Pessoa pessoa = buscarPessoa(cpf);
        pessoa.bloquear();
    }

    public void desbloquearPessoa(String cpf) throws PessoaNaoEncontradaException {
        Pessoa pessoa = buscarPessoa(cpf);
        pessoa.desbloquear();
    }

    public ArrayList<RegistroAcesso> listarHistorico() {
        return new ArrayList<>(registros);
    }

    public ArrayList<Pessoa> listarPessoas() {
        return new ArrayList<>(pessoas);
    }

    public ArrayList<Area> listarAreas() {
        return new ArrayList<>(areas);
    }
}
