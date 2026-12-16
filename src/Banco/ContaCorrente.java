package Banco;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {
    private static final BigDecimal TAXA_MENSAL = new BigDecimal("15.00");

    public ContaCorrente(int numConta, BigDecimal saldo, String tipodeconta, int agencia) {
        super(numConta, saldo, tipodeconta, agencia);
    }

    public void aplicarTaxaMensal() {
        BigDecimal novoSaldo = getSaldo().subtract(TAXA_MENSAL);

        if (novoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O saldo não pode ser negativo após a aplicação da taxa.");
        }
        setSaldo(novoSaldo);
    }
}
