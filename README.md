# Simulador de Caixa Eletrônico (ATM) em Java

Um simulador de ATM de console simples, criado para demonstrar e praticar conceitos fundamentais de Programação Orientada a Objetos (POO) em Java.

## Funcionalidades

* **Menu Interativo:** Interface de console para interação do usuário.
* **Saque:** Permite sacar valores, validando se o saldo é suficiente.
* **Depósito:** Permite depositar valores positivos.
* **Extrato:** Exibe o tipo da conta, número e o saldo atual.

## Conceitos de POO Aplicados

Este projeto foi estruturado para focar nos seguintes pilares da POO:

1.  **Herança:**
    * A classe abstrata `Account` define a estrutura base e os comportamentos comuns de uma conta (saldo, número, sacar, depositar).
    * As classes `CheckingAccount` (Conta Corrente) e `SavingsAccount` (Conta Poupança) herdam de `Account`, implementando métodos abstratos como `getAccountType()`.

2.  **Polimorfismo:**
    * A classe `ATM` opera sobre a abstração `Account`. Ela não precisa saber se está lidando com uma `CheckingAccount` ou `SavingsAccount`.
    * Isso permite que o sistema seja facilmente extensível (por exemplo, adicionar uma `InvestmentAccount`) sem modificar a classe `ATM`.

3.  **Encapsulamento:**
    * Os atributos das contas (como `balance`) são protegidos (protected/private) e só podem ser acessados ou modificados através de métodos públicos (`getBalance()`, `deposit()`, `withdraw()`).

4.  **Exceções Personalizadas:**
    * A classe `InsufficientFundsException` é uma exceção customizada (checked exception) que herda de `Exception`.
    * Ela é lançada pelo método `withdraw()` quando o usuário tenta sacar um valor maior que o saldo disponível, permitindo um tratamento de erro específico na classe `ATM`.

## Tecnologias Utilizadas

* **Java 17**
* **Maven** (Para gerenciamento de dependências e build do projeto)

## Pré-requisitos

Para compilar e executar este projeto, você precisará de:

* JDK 17 (ou superior)
* Apache Maven

## Como Executar

1.  Clone este repositório:
    ```bash
    git clone <url-do-seu-repositorio>
    ```

2.  Navegue até a pasta raiz do projeto:
    ```bash
    cd SimuladorATM
    ```

3.  Compile e empacote o projeto usando o Maven:
    ```bash
    mvn clean package
    ```
    Isso irá compilar o código e criar um arquivo `.jar` executável na pasta `target/`.

4.  Execute o arquivo `.jar` gerado:
    ```bash
    java -jar target/SimuladorATM-1.0.0.jar
    ```
