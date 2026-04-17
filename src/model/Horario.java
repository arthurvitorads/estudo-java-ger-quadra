package model;

public class Horario implements IPrint {
    private String descricao;
    private double valorPorHora;

    public Horario(String descricao, double valorPorHora) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição do horário não pode ser vazia.");
        }
        if (valorPorHora < 0) {
            throw new IllegalArgumentException("Valor do horário não pode ser negativo.");
        }
        this.descricao = descricao.trim();
        this.valorPorHora = valorPorHora;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValorPorHora() {
        return valorPorHora;
    }

    public String exibir() {
        return descricao + " | R$ " + String.format("%.2f", valorPorHora);
    }
}
