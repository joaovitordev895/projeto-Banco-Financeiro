package Banco;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private final List<Cliente> clientes = new ArrayList<>();

    public void adicionarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("O cliente não pode ser nulo.");
        }
        if (buscarCliente(cliente.getNumerodocliente()) != null) {
            throw new IllegalArgumentException("Já existe um cliente com esse número.");
        }

        clientes.add(cliente);
    }

    public boolean removerCliente(int numero) {
        return clientes.removeIf(cliente -> cliente.getNumerodocliente() == numero);
    }

    public List<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    public Cliente buscarCliente(int numero) {
        for (Cliente cliente : clientes) {
            if (cliente.getNumerodocliente() == numero) {
                return cliente;
            }
        }
        return null;
    }
}
