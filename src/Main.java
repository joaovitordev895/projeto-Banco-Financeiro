import Banco.*;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Cliente cliente = new Cliente(
            "João",
            "joao@gmail.com",
            "12345678901",
            1
        );

        ContaPoupanca poupanca = new ContaPoupanca(
            1001,
            new BigDecimal("1000.00"),
            "Poupanca",
            1
        );
        ContaCorrente corrente = new ContaCorrente(
            1002,
            new BigDecimal("500.00"),
            "Corrente",
            1
        );

        banco.adicionarCliente(cliente);
        cliente.adicionarConta(poupanca);
        cliente.adicionarConta(corrente);

        poupanca.aplicarRendimento();
        corrente.aplicarTaxaMensal();

        boolean transferenciaRealizada = corrente.transferir(
            new BigDecimal("50.00"),
            poupanca
        );
        boolean saqueRealizado = corrente.sacar(new BigDecimal("1000.00"));
        Cliente clienteEncontrado = banco.buscarCliente(1);

        System.out.println("Cliente encontrado: " + clienteEncontrado.getNome());
        System.out.println("Transferência de R$ 50,00 realizada: " + transferenciaRealizada);
        System.out.println("Saque de R$ 1.000,00 realizado: " + saqueRealizado);
        System.out.println("Contas:");
        for (Conta conta : cliente.listarContas()) {
            System.out.println(
                conta.getTipoDeConta() + " #" + conta.getNumConta()
                    + " - saldo: R$ " + conta.consultarSaldo().toPlainString()
            );
        }
    }
}