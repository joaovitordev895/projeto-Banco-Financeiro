package Banco;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nome;
    private String email;
    private String cpf;
    private int numerodocliente;

    public Cliente(String nome, String email, String cpf, int numerodocliente) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.numerodocliente = numerodocliente;
    }

    private final List<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta conta) {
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public int getNumerodocliente() {
        return numerodocliente;
    }
}
