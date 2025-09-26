public class Carro {
    private String modelo;
    private int ano;
    private String cor;
    private boolean disponivel;

    // Construtor
    public Carro(String modelo, int ano, String cor) {
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.disponivel = true;
    }

    // Getters e Setters
    public String getModelo() {
        return modelo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    // Mostrar informações do carro
    public String toString() {
        return modelo + " - " + ano + " - " + cor + " - " + (disponivel ? "Disponível" : "Alugado");
    }
}
