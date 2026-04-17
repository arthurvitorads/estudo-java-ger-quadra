package controller;

import java.time.LocalDate;
import model.Cliente;
import model.Horario;
import model.Aluguel;

public class SistemaQuadra {
    private Cliente[] clientes;
    private Horario[] horarios;
    private Aluguel[] alugueis;
    private int totalClientes;
    private int totalHorarios;
    private int totalAlugueis;

    public SistemaQuadra() {
        this.clientes = new Cliente[100];
        this.horarios = new Horario[100];
        this.alugueis = new Aluguel[100];
        this.totalClientes = 0;
        this.totalHorarios = 0;
        this.totalAlugueis = 0;
    }

    public void cadastrarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido.");
        }
        if (totalClientes >= clientes.length) {
            throw new IllegalArgumentException("Limite de clientes atingido.");
        }
        clientes[totalClientes] = cliente;
        totalClientes++;
    }

    public void cadastrarHorario(Horario horario) {
        if (horario == null) {
            throw new IllegalArgumentException("Horário inválido.");
        }
        if (totalHorarios >= horarios.length) {
            throw new IllegalArgumentException("Limite de horários atingido.");
        }
        horarios[totalHorarios] = horario;
        totalHorarios++;
    }

    public Aluguel registrarAluguel(Cliente cliente, LocalDate data, Horario[] horariosEscolhidos, int quantidadeHorarios) {
        if (!horariosDisponiveis(data, horariosEscolhidos, quantidadeHorarios)) {
            throw new IllegalArgumentException("Um ou mais horários já estão ocupados na data selecionada.");
        }
        if (totalAlugueis >= alugueis.length) {
            throw new IllegalArgumentException("Limite de aluguéis atingido.");
        }
        Aluguel aluguel = new Aluguel(cliente, data, horariosEscolhidos, quantidadeHorarios);
        alugueis[totalAlugueis] = aluguel;
        totalAlugueis++;
        return aluguel;
    }

    public boolean horariosDisponiveis(LocalDate data, Horario[] horariosEscolhidos, int quantidadeHorarios) {
        if (data == null || horariosEscolhidos == null || quantidadeHorarios == 0) {
            return false;
        }

        for (int i = 0; i < totalAlugueis; i++) {
            Aluguel aluguel = alugueis[i];
            if (aluguel.getData().equals(data)) {
                Horario[] horariosOcupados = aluguel.getHorarios();
                int quantidadeOcupados = horariosOcupados.length;

                for (int j = 0; j < quantidadeOcupados; j++) {
                    for (int k = 0; k < quantidadeHorarios; k++) {
                        if (horariosOcupados[j].getDescricao().equalsIgnoreCase(horariosEscolhidos[k].getDescricao())) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public Aluguel[] consultarAlugueisPorData(LocalDate data) {
        Aluguel[] resultado = new Aluguel[100];
        int contador = 0;

        for (int i = 0; i < totalAlugueis; i++) {
            if (alugueis[i].getData().equals(data)) {
                resultado[contador] = alugueis[i];
                contador++;
            }
        }
        return resultado;
    }
}
