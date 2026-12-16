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
        for (Cliente clienteExistente : clientes) {
            if (clienteExistente.getCpf().equals(cliente.getCpf())) {
                throw new IllegalArgumentException("Já existe um cliente com esse CPF.");
            }
        }
        clientes.add(cliente);
    }

    public boolean removerCliente(int numero) {
        Cliente cliente = buscarCliente(numero);
        if (cliente == null) {
            throw new IllegalArgumentException("Não existe um cliente com esse número.");
        }
        return clientes.remove(cliente);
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
