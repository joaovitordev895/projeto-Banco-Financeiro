package Banco;

public class Conta {
    private int numConta;
    private Double saldo;
    private String tipodeconta;
    private int agencia;

    public Conta(int numConta, Double saldo, String tipodeconta, int agencia) {
        this.numConta = numConta;
        this.saldo = saldo;
        this.tipodeconta = tipodeconta;
        this.agencia = agencia;
    }


    public void depositar(double valor) {
        validarValorPositivo(valor);
        saldo += valor;
    }

    public boolean sacar(double valor) {
        validarValorPositivo(valor);
        if (saldo < valor) {
            return false;
        }

        saldo -= valor;
        return true;
    }

    public boolean transferir(double valor, Conta contaDestino) {
        if (contaDestino == null) {
            throw new IllegalArgumentException("A conta de destino não pode ser nula.");
        }
        validarValorPositivo(valor);
        if (saldo < valor) {
            return false;
        }
        if (contaDestino == this) {
            return true;
        }

        saldo -= valor;
        contaDestino.depositar(valor);
        return true;
    }

    public Double consultarSaldo() {
        return saldo;
    }

    private void validarValorPositivo(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo e finito.");
        }
    }


    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public String getTipodeconta() {
        return tipodeconta;
    }

    public void setTipodeconta(String tipodeconta) {
        this.tipodeconta = tipodeconta;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

}
