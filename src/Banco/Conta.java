package Banco;

import java.math.BigDecimal;

public class Conta {
    private int numConta;
    private BigDecimal saldo;
    private String tipoDeConta;
    private int agencia;

    public Conta(int numConta, BigDecimal saldo, String tipoDeConta, int agencia) {
        if (saldo == null || saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo ou nulo.");
        }
        if (agencia <= 0) {
            throw new IllegalArgumentException("O número da agência deve ser positivo.");
        }
        if (numConta <= 0) {
            throw new IllegalArgumentException("O número da conta deve ser positivo.");
        }

        this.numConta = numConta;
        this.saldo = saldo;
        this.tipoDeConta = tipoDeConta;
        this.agencia = agencia;
    }

    public void depositar(BigDecimal valor) {
        validarValorPositivo(valor);
        saldo = saldo.add(valor);
    }

    public boolean sacar(BigDecimal valor) {
        validarValorPositivo(valor);
        if (saldo.compareTo(valor) < 0) {
            return false;
        }
        saldo = saldo.subtract(valor);
        return true;
    }

    public boolean transferir(BigDecimal valor, Conta contaDestino) {
        if (contaDestino == null) {
            throw new IllegalArgumentException("A conta de destino não pode ser nula.");
        }

        if (contaDestino == this) {
            throw new IllegalArgumentException("Não é possível transferir para a mesma conta.");
        }
        validarValorPositivo(valor);
        if (saldo.compareTo(valor) < 0) {
            return false;
        }
        saldo = saldo.subtract(valor);
        contaDestino.depositar(valor);
        return true;
    }

    public BigDecimal consultarSaldo() {
        return saldo;
    }

    private void validarValorPositivo(BigDecimal valor) {
        if (valor == null || (valor.compareTo(BigDecimal.ZERO) <= 0)) {
            throw new IllegalArgumentException("O valor deve ser positivo e não nulo.");
        }
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        if (numConta <= 0) {
            throw new IllegalArgumentException("O número da conta deve ser positivo.");
        }
        this.numConta = numConta;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        if (saldo == null || saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O saldo não pode ser negativo ou nulo.");
        }
        this.saldo = saldo;
    }

    public String getTipoDeConta() {
        return tipoDeConta;
    }

    public void setTipoDeConta(String tipoDeConta) {
        this.tipoDeConta = tipoDeConta;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        if (agencia <= 0) {
            throw new IllegalArgumentException("O número da agência deve ser positivo.");
        }

        this.agencia = agencia;
    }

}
