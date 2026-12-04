package br.com.controleacesso;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import br.com.controleacesso.excecao.AcessoNegadoException;
import br.com.controleacesso.excecao.PessoaNaoEncontradaException;
import br.com.controleacesso.modelo.Area;
import br.com.controleacesso.modelo.Morador;
import br.com.controleacesso.modelo.Pessoa;
import br.com.controleacesso.modelo.Prestador;
import br.com.controleacesso.modelo.RegistroAcesso;
import br.com.controleacesso.modelo.TipoArea;
import br.com.controleacesso.modelo.Visitante;
import br.com.controleacesso.servico.Portaria;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Portaria portaria = new Portaria();

    public static void main(String[] args) {
        carregarDadosIniciais();
        int opcao = -1;
        while (opcao != 0) {
            limparTela();
            mostrarMenu();
            try {
                opcao = Integer.parseInt(lerTexto("Escolha uma opção: "));
                executarOpcao(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite apenas números.");
            } catch (DateTimeParseException e) {
                System.out.println("Erro: horário inválido. Use o formato HH:mm, por exemplo 14:30.");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            if (opcao != 0) {
                lerTexto("\nPressione Enter para continuar...");
            }
        }
        System.out.println("Sistema encerrado.");
    }

    private static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("CONTROLE DE ACESSO PREDIAL");
        System.out.println("1 - Cadastrar morador");
        System.out.println("2 - Cadastrar visitante");
        System.out.println("3 - Cadastrar prestador");
        System.out.println("4 - Tentar acesso");
        System.out.println("5 - Bloquear pessoa");
        System.out.println("6 - Desbloquear pessoa");
        System.out.println("7 - Listar pessoas");
        System.out.println("8 - Ver histórico de acessos");
        System.out.println("0 - Sair");
    }

    private static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                cadastrarMorador();
                break;
            case 2:
                cadastrarVisitante();
                break;
            case 3:
                cadastrarPrestador();
                break;
            case 4:
                tentarAcesso();
                break;
            case 5:
                bloquearPessoa();
                break;
            case 6:
                desbloquearPessoa();
                break;
            case 7:
                listarPessoas();
                break;
            case 8:
                verHistorico();
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void cadastrarMorador() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF (só números): ");
        String bloco = lerTexto("Bloco (A ou B): ");
        if (!portaria.existeBloco(bloco)) {
            System.out.println("Esse bloco não existe no condomínio.");
            return;
        }
        String apartamento = lerTexto("Apartamento: ");
        portaria.cadastrarPessoa(new Morador(nome, cpf, bloco, apartamento));
        System.out.println("Morador cadastrado.");
    }

    private static void cadastrarVisitante() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF (só números): ");
        String cpfMorador = lerTexto("CPF do morador responsável: ");
        try {
            Pessoa responsavel = portaria.buscarPessoa(cpfMorador);
            if (!(responsavel instanceof Morador)) {
                System.out.println("O responsável precisa ser um morador.");
                return;
            }
            portaria.cadastrarPessoa(new Visitante(nome, cpf, (Morador) responsavel));
            System.out.println("Visitante cadastrado.");
        } catch (PessoaNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void cadastrarPrestador() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF (só números): ");
        String servico = lerTexto("Serviço (ex: entrega, manutenção): ");
        System.out.println("Local do serviço:");
        Area area = escolherArea();

        if (area == null) {
            return;
        }

        portaria.cadastrarPessoa(new Prestador(nome, cpf, servico, area));
        System.out.println("Prestador cadastrado.");
    }

    private static void tentarAcesso() {
        String cpf = lerTexto("CPF (só números): ");
        try {
            Pessoa pessoa = portaria.buscarPessoa(cpf);
            System.out.println("Pessoa: " + pessoa.getNome() + " (" + pessoa.getTipo() + ")");
            System.out.println("Área desejada:");
            Area area = escolherArea();
            if (area == null) {
                return;
            }
            LocalTime horario = lerHorario();
            portaria.registrarAcesso(cpf, area.getNome(), horario);
            System.out.println("Acesso liberado para " + pessoa.getNome() + " em " + area.getNome() + ".");
        } catch (PessoaNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (AcessoNegadoException e) {
            System.out.println("Acesso negado: " + e.getMessage());
        }
    }

    private static void bloquearPessoa() {
        String cpf = lerTexto("CPF da pessoa a bloquear: ");
        try {
            portaria.bloquearPessoa(cpf);
            System.out.println("Pessoa bloqueada.");
        } catch (PessoaNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void desbloquearPessoa() {
        String cpf = lerTexto("CPF da pessoa a desbloquear: ");
        try {
            portaria.desbloquearPessoa(cpf);
            System.out.println("Pessoa desbloqueada.");
        } catch (PessoaNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarPessoas() {
        ArrayList<Pessoa> pessoas = portaria.listarPessoas();
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
    }

    private static void verHistorico() {
        ArrayList<RegistroAcesso> registros = portaria.listarHistorico();
        if (registros.isEmpty()) {
            System.out.println("Nenhum acesso registrado.");
            return;
        }
        for (RegistroAcesso r : registros) {
            System.out.println(r);
        }
    }

    private static Area escolherArea() {
        ArrayList<Area> areas = portaria.listarAreas();
        for (int i = 0; i < areas.size(); i++) {
            System.out.println((i + 1) + " - " + areas.get(i));
        }
        int numero = Integer.parseInt(lerTexto("Número da área: "));
        if (numero < 1 || numero > areas.size()) {
            System.out.println("Área inválida.");
            return null;
        }
        return areas.get(numero - 1);
    }

    private static LocalTime lerHorario() {
        String texto = lerTexto("Horário (HH:mm): ");
        return LocalTime.parse(texto, DateTimeFormatter.ofPattern("HH:mm"));
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static void carregarDadosIniciais() {
        Area blocoA = new Area("Bloco A", TipoArea.BLOCO, "A");
        Area blocoB = new Area("Bloco B", TipoArea.BLOCO, "B");
        Area piscina = new Area("Piscina", TipoArea.AREA_COMUM, null);
        Area salao = new Area("Salão de Festas", TipoArea.AREA_COMUM, null);
        Area garagem = new Area("Garagem", TipoArea.AREA_COMUM, null);
        portaria.cadastrarArea(blocoA);
        portaria.cadastrarArea(blocoB);
        portaria.cadastrarArea(piscina);
        portaria.cadastrarArea(salao);
        portaria.cadastrarArea(garagem);

        Morador ana = new Morador("Ana Souza", "12345678900", "A", "101");
        Morador carlos = new Morador("Carlos Lima", "98765432100", "B", "202");
        portaria.cadastrarPessoa(ana);
        portaria.cadastrarPessoa(carlos);
        portaria.cadastrarPessoa(new Visitante("João Pereira", "45678912300", ana));
        portaria.cadastrarPessoa(new Prestador("Roberto Alves", "32165498700", "Manutenção do portão", garagem));
    }
}
