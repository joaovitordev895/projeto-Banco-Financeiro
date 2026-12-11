package Banco;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nome;
    private String email;
    private String cpf;
    private int numerodocliente;

    public Cliente(String nome, String email, String cpf, int numerodocliente) {
        validarTextoObrigatorio(nome, "O nome");
        validarTextoObrigatorio(email, "O email");
        validarTextoObrigatorio(cpf, "O CPF");
        if (numerodocliente <= 0) {
            throw new IllegalArgumentException("O número do cliente deve ser positivo.");
        }

        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.numerodocliente = numerodocliente;
    }

    private final List<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("A conta não pode ser nula.");
        }
        if (buscarConta(conta.getNumConta()) != null) {
            throw new IllegalArgumentException("O cliente já possui uma conta com esse número.");
        }

        contas.add(conta);
    }

    public boolean removerConta(int numero) {
        return contas.removeIf(conta -> conta.getNumConta() == numero);
    }

    public List<Conta> listarContas() {
        return new ArrayList<>(contas);
    }

    public Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumConta() == numero) {
                return conta;
            }
        }
        return null;
    }

    private void validarTextoObrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ser nulo ou vazio.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarTextoObrigatorio(nome, "O nome");
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validarTextoObrigatorio(email, "O email");
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public int getNumerodocliente() {
        return numerodocliente;
    }
}
