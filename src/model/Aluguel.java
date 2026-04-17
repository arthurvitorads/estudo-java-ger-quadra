package model;

import java.time.LocalDate;

public class Aluguel implements IPrint {
    private Cliente cliente;
    private LocalDate data;
    private Horario[] horarios;
    private int quantidadeHorarios;
    private double valorTotal;

    public Aluguel(Cliente cliente, LocalDate data, Horario[] horarios, int quantidadeHorarios) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo.");
        }
        if (data == null) {
            throw new IllegalArgumentException("Data do aluguel não pode ser nula.");
        }
        if (horarios == null || quantidadeHorarios == 0) {
            throw new IllegalArgumentException("Deve ser escolhido ao menos um horário para o aluguel.");
        }

        this.cliente = cliente;
        this.data = data;
        this.horarios = new Horario[quantidadeHorarios];
        this.quantidadeHorarios = quantidadeHorarios;

        for (int i = 0; i < quantidadeHorarios; i++) {
            this.horarios[i] = horarios[i];
        }

        calcularValorTotal();
    }

    private void calcularValorTotal() {
        this.valorTotal = 0;
        for (int i = 0; i < quantidadeHorarios; i++) {
            this.valorTotal += horarios[i].getValorPorHora();
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getData() {
        return data;
    }

    public Horario[] getHorarios() {
        return horarios;
    }

    public String exibir() {
        String texto = "Aluguel em " + data + "\n";
        texto += "Cliente: " + cliente.getNome() + " | Telefone: " + cliente.getTelefone() + "\n";
        texto += "Horários:";
        for (int i = 0; i < quantidadeHorarios; i++) {
            texto += "\n  - " + horarios[i].exibir();
        }
        texto += "\nValor total: R$ " + String.format("%.2f", valorTotal);
        return texto;
    }
}
