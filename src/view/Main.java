package view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import model.Cliente;
import model.Horario;
import model.Aluguel;
import controller.SistemaQuadra;

public class Main {
    public static void main(String[] args) {
        SistemaQuadra sistema = new SistemaQuadra();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("=== Sistema de Controle de Aluguel de Quadra ===\n");

        Cliente cliente1 = new Cliente("Ana Silva", "(11) 98765-4321");
        Cliente cliente2 = new Cliente("Bruno Costa", "(11) 91234-5678");
        sistema.cadastrarCliente(cliente1);
        sistema.cadastrarCliente(cliente2);

        System.out.println("Clientes cadastrados:");
        System.out.println(cliente1.exibir());
        System.out.println(cliente2.exibir());

        Horario horario1 = new Horario("18:00 às 19:00", 80.0);
        Horario horario2 = new Horario("19:00 às 20:00", 90.0);
        Horario horario3 = new Horario("20:00 às 21:00", 70.0);
        sistema.cadastrarHorario(horario1);
        sistema.cadastrarHorario(horario2);
        sistema.cadastrarHorario(horario3);

        System.out.println("\nHorários cadastrados:");
        System.out.println(horario1.exibir());
        System.out.println(horario2.exibir());
        System.out.println(horario3.exibir());

        LocalDate dataAluguel = LocalDate.of(2026, 4, 17);
        Horario[] horariosDoAluguel = new Horario[2];
        horariosDoAluguel[0] = horario1;
        horariosDoAluguel[1] = horario2;

        System.out.println("\nTentando registrar aluguel para " + cliente1.getNome() + " em " + formato.format(dataAluguel) + "...");
        try {
            Aluguel aluguel1 = sistema.registrarAluguel(cliente1, dataAluguel, horariosDoAluguel, 2);
            System.out.println("Aluguel registrado com sucesso:");
            System.out.println(aluguel1.exibir());
        } catch (IllegalArgumentException erro) {
            System.out.println("Falha ao registrar aluguel: " + erro.getMessage());
        }

        Horario[] tentativaConflito = new Horario[1];
        tentativaConflito[0] = horario2;
        System.out.println("\nTentando registrar aluguel conflitante para " + cliente2.getNome() + " em " + formato.format(dataAluguel) + "...");
        try {
            sistema.registrarAluguel(cliente2, dataAluguel, tentativaConflito, 1);
            System.out.println("Aluguel registrado com sucesso para horário conflitante.");
        } catch (IllegalArgumentException erro) {
            System.out.println("Falha ao registrar aluguel: " + erro.getMessage());
        }

        System.out.println("\nConsultando aluguéis para " + formato.format(dataAluguel) + ":");
        Aluguel[] alugueisNaData = sistema.consultarAlugueisPorData(dataAluguel);
        boolean encontrou = false;
        for (int i = 0; i < alugueisNaData.length; i++) {
            if (alugueisNaData[i] == null) {
                break;
            }
            encontrou = true;
            System.out.println(alugueisNaData[i].exibir());
            System.out.println("------------------------------");
        }
        if (!encontrou) {
            System.out.println("Não há aluguéis registrados para esta data.");
        }

        System.out.println("\nFim da simulação do sistema.");
    }
}
