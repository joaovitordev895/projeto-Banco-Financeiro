package Banco;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ContaPoupanca extends Conta {
    private static final BigDecimal TAXA_DE_RENDIMENTO = new BigDecimal("0.005");

    public ContaPoupanca(int numConta, BigDecimal saldo, String tipodeconta, int agencia) {
        super(numConta, saldo, tipodeconta, agencia);
    }

    public void aplicarRendimento() {
        BigDecimal rendimento = getSaldo().multiply(TAXA_DE_RENDIMENTO);
        setSaldo(getSaldo().add(rendimento));
    }
}
