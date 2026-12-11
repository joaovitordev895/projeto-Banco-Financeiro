package Banco;
import java.math.BigDecimal;

public class Conta {
    private int numConta;
    private BigDecimal saldo;
    private String tipodeconta;
    private int agencia;

    public Conta(int numConta, BigDecimal saldo, String tipodeconta, int agencia) {
        this.numConta = numConta;
        this.saldo = saldo;
        this.tipodeconta = tipodeconta;
        this.agencia = agencia;



        if (saldo == null || saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo ou nulo.");
        }

        if (agencia <= 0) {
            throw new IllegalArgumentException("O número da agência deve ser positivo.");
        }

if (numConta <= 0){
    throw new IllegalArgumentException("O número da conta deve ser positivo.");
}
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
        if ( saldo.compareTo(valor) < 0) {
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
            throw new IllegalArgumentException("O valor deve ser positivo, e não nulo.");
        }
    }


    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        if(numConta <= 0) {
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
        if (agencia <= 0) {
            throw new IllegalArgumentException("O número da agência deve ser positivo.");
        }

        this.agencia = agencia;
    }

}
