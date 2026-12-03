# ByteBank

Projeto de um banco digital desenvolvido em Java como exercício prático de Programação Orientada a Objetos (POO), no contexto dos estudos de Java e do Bootcamp Itaú em parceria com a DIO.

O projeto modela clientes e contas bancárias, com operações básicas de depósito, saque e transferência entre contas.

## Funcionalidades

- Cadastro de cliente com validação de nome, idade e formato do CPF.
- Criação de contas corrente e poupança.
- Definição de saldo inicial, sem permitir valores negativos.
- Depósito de valores positivos.
- Saque com verificação de saldo disponível.
- Transferência entre contas, com validação da conta de destino, do valor e do saldo.
- Identificação do tipo de conta.

As operações inválidas lançam exceções `IllegalArgumentException`.

## Conceitos de orientação a objetos

O projeto utiliza os quatro pilares da POO:

- **Encapsulamento:** os atributos das classes são privados e o saldo é consultado por meio de um método de acesso.
- **Herança:** `ContaCorrente` e `ContaPoupanca` herdam os atributos e comportamentos comuns de `Conta`.
- **Abstração:** `Conta` é uma classe abstrata e define o método abstrato `getTipo()`.
- **Polimorfismo:** as subclasses implementam `getTipo()` de maneiras diferentes e podem ser utilizadas por meio de referências do tipo `Conta`.

Exemplo de polimorfismo:

```java
Conta contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
Conta contaPoupanca = new ContaPoupanca(2L, cliente, new BigDecimal("100.00"));

System.out.println(contaCorrente.getTipo()); // Conta Corrente
System.out.println(contaPoupanca.getTipo()); // Conta Poupança
```

## Tecnologias utilizadas

- Java 21
- Maven
- JUnit 5

O saldo e as movimentações são mantidos em memória. O projeto não utiliza banco de dados, API ou interface gráfica.

## Estrutura do projeto

```text
bytebank/
├── pom.xml
└── src/
    ├── main/
    │   └── java/br/com/bytebank/
    │       ├── App.java
    │       └── model/
    │           ├── Cliente.java
    │           ├── Conta.java
    │           ├── ContaCorrente.java
    │           └── ContaPoupanca.java
    └── test/
        └── java/br/com/bytebank/
            ├── AppTest.java
            └── model/
                ├── ClienteTest.java
                ├── ContaTest.java
                ├── ContaCorrenteTest.java
                └── ContaPoupancaTest.java
```

## Pré-requisitos

- JDK 21 ou superior.
- Maven instalado e disponível no terminal.

Confira as instalações com:

```bash
java -version
mvn -version
```

## Como executar

Clone o repositório:

```bash
git clone https://github.com/Luandrone/bytebank.git
cd bytebank
```

Compile o projeto:

```bash
mvn compile
```

Execute a aplicação:

```bash
java -cp target/classes br.com.bytebank.App
```

A classe `App` contém uma demonstração das contas, de validações de operações e da identificação dos tipos de conta.

## Como executar os testes

Na raiz do projeto, execute:

```bash
mvn test
```

Os testes automatizados verificam as validações de clientes, a criação de contas, depósitos, saques, transferências e o comportamento específico de cada tipo de conta.

## Observação sobre a validação do CPF

A validação implementada verifica se o CPF informado contém exatamente 11 dígitos numéricos. Ela não calcula nem confere os dígitos verificadores oficiais do documento.

---

Projeto desenvolvido para fins educacionais e prática de Java e Programação Orientada a Objetos.
