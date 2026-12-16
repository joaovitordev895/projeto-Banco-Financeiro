# Banco Financeiro

Projeto de estudo em Java que representa clientes, contas bancárias e algumas
operações financeiras básicas. O exemplo executável está na classe `Main`.

## Requisitos

- JDK 11 ou superior.
- Não há dependências externas nem ferramenta de build como Maven ou Gradle.

## Estrutura do projeto

```text
src/
├── Main.java
└── Banco/
    ├── Banco.java
    ├── Cliente.java
    ├── Conta.java
    ├── ContaCorrente.java
    └── ContaPoupanca.java
```

- `Main`: exemplo de criação de banco, cliente e contas; executa operações e
  imprime os resultados no terminal.
- `Banco`: mantém os clientes cadastrados.
- `Cliente`: guarda os dados do cliente e gerencia suas contas.
- `Conta`: classe-base com dados e operações comuns a todos os tipos de conta.
- `ContaCorrente`: especializa `Conta` e oferece a cobrança manual da taxa mensal.
- `ContaPoupanca`: especializa `Conta` e oferece a aplicação manual do rendimento.

## Regras e operações

### Banco

- `adicionarCliente(Cliente)`: rejeita cliente nulo, número de cliente repetido
  ou CPF já cadastrado.
- `buscarCliente(int)`: retorna o cliente pelo número ou `null` se não existir.
- `removerCliente(int)`: remove o cliente pelo número; lança
  `IllegalArgumentException` se não existir.
- `listarClientes()`: devolve uma cópia da lista atual.

### Cliente

- O construtor exige nome e email preenchidos, email contendo `@gmail.com`,
  CPF composto por exatamente 11 dígitos e número de cliente positivo.
- CPF e número do cliente são imutáveis após a criação.
- `adicionarConta(Conta)`: rejeita conta nula e número de conta duplicado para
  esse cliente.
- `buscarConta(int)`: retorna a conta encontrada ou `null`.
- `removerConta(int)`: remove pelo número e retorna `true` se removeu ou
  `false` se não encontrou.
- `listarContas()`: devolve uma cópia da lista.
- Nome e email podem ser alterados pelos setters, que repetem as validações.

### Conta

- Usa `BigDecimal` para valores monetários.
- O construtor exige número de conta e agência positivos e saldo inicial não
  nulo e não negativo.
- `depositar(BigDecimal)`: aceita somente valores positivos.
- `sacar(BigDecimal)`: aceita somente valores positivos; retorna `false` se o
  saldo for insuficiente e não altera o saldo nesse caso.
- `transferir(BigDecimal, Conta)`: rejeita destino nulo e transferência para a
  própria conta. Retorna `false` se não houver saldo suficiente; se conseguir,
  debita a origem e credita o destino.
- `consultarSaldo()`: retorna o saldo atual.
- O setter de saldo também rejeita valores nulos e negativos; o setter da
  agência e o setter do número da conta exigem valores positivos.

### Tipos específicos

- `ContaPoupanca.aplicarRendimento()`: aplica uma taxa fixa de `0.005` (0,5%)
  ao saldo atual. A chamada é manual; não há calendário ou aplicação automática
  mensal.
- `ContaCorrente.aplicarTaxaMensal()`: desconta R$ 15,00 do saldo. Se a cobrança
  deixar o saldo negativo, lança `IllegalArgumentException`. Também é uma
  chamada manual, sem controle automático de mês.
- As duas classes herdam de `Conta`, então podem ser adicionadas à lista de
  contas de um `Cliente`.

## Compilar e executar

Na raiz do projeto, execute:

```bash
mkdir -p out
javac -d out src/Banco/*.java src/Main.java
java -cp out Main
```

No IntelliJ IDEA, abra `src/Main.java` e execute o método
`public static void main(String[] args)`.

## Exemplo da saída atual

```text
Cliente encontrado: João
Transferência de R$ 50,00 realizada: true
Saque de R$ 1.000,00 realizado: false
Contas:
Poupanca #1001 - saldo: R$ 1055.00000
Corrente #1002 - saldo: R$ 435.00
```

O formato de `BigDecimal` preserva a escala resultante das operações; por isso
o saldo da poupança pode ser impresso com casas decimais além de duas.

## Limitações atuais

- Os dados ficam somente na memória e são perdidos ao encerrar o programa.
- `Main` é uma demonstração fixa, não um menu interativo.
- As taxas são chamadas manualmente, sem medição de períodos mensais.
- Não há cheque especial.
- A validação do CPF verifica apenas formato e quantidade de dígitos; não
  verifica os dígitos verificadores.
- O email está restrito a endereços que contenham `@gmail.com`.
- Não há testes automatizados configurados.
