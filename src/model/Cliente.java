package model;

public class Cliente implements IPrint {
    private String nome;
    private String telefone;

    public Cliente(String nome, String telefone) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do cliente não pode ser vazio.");
        }
        this.nome = nome.trim();
        this.telefone = telefone != null ? telefone.trim() : "";
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String exibir() {
        return "Cliente: " + nome + " | Telefone: " + telefone;
    }
}
