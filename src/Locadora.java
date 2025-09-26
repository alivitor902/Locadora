import java.util.ArrayList;

public class Locadora {
    private ArrayList<Carro> carros = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();

    // Cadastrar carro
    public void cadastrarCarro(Carro c) {
        carros.add(c);
        System.out.println("Carro cadastrado!");
    }

    // Cadastrar cliente
    public void cadastrarCliente(Cliente c) {
        clientes.add(c);
        System.out.println("Cliente cadastrado!");
    }

    // Alugar carro
    public void alugarCarro(String modelo) {
        for (Carro c : carros) {
            if (c.getModelo().equalsIgnoreCase(modelo)) {
                if (c.isDisponivel()) {
                    c.setDisponivel(false);
                    System.out.println("Carro alugado!");
                    return;
                } else {
                    System.out.println("Carro não disponível.");
                    return;
                }
            }
        }
        System.out.println("Carro não encontrado.");
    }

    // Devolver carro
    public void devolverCarro(String modelo) {
        for (Carro c : carros) {
            if (c.getModelo().equalsIgnoreCase(modelo)) {
                if (!c.isDisponivel()) {
                    c.setDisponivel(true);
                    System.out.println("Carro devolvido!");
                    return;
                } else {
                    System.out.println("Carro já estava disponível.");
                    return;
                }
            }
        }
        System.out.println("Carro não encontrado.");
    }

    // Listar carros disponíveis
    public void listarCarrosDisponiveis() {
        System.out.println("\nCarros disponíveis:");
        boolean tem = false;
        for (Carro c : carros) {
            if (c.isDisponivel()) {
                System.out.println(c);
                tem = true;
            }
        }
        if (!tem) {
            System.out.println("Nenhum carro disponível.");
        }
    }
}
