# Padrão Command — Terminal bancário com estorno

Exemplo do padrão comportamental **Command**: cada operação bancária (depósito, saque, transferência) é um objeto que sabe se executar e se desfazer. O `TerminalBancario` executa as operações sem saber o que cada uma faz, mantém o histórico e permite estornar a última.

## Diagrama UML

![Diagrama UML](docs/diagrama-uml.png)

## Participantes do padrão

| Papel | Classe |
|---|---|
| Command | `Operacao` |
| ConcreteCommand | `Deposito`, `Saque`, `Transferencia` |
| Invoker | `TerminalBancario` |
| Receiver | `ContaBancaria` |
| Cliente | `Main` |

## Casos de teste (JUnit 5)

`TerminalBancarioTest` (12 testes): execução e desfazer de cada operação, desfazer em ordem inversa, histórico, operação que falha não entra no histórico, desfazer sem operações, estorno que falha, valores inválidos e transferência para a mesma conta.

## Como executar

- **IntelliJ**: `File > Open` e selecione a pasta do projeto (o `pom.xml` é importado automaticamente; JDK 11).
  - Testes: botão direito em `src/test/java` > *Run 'All Tests'*.
  - Demonstração: execute a classe `padroescomportamentais.command.Main`.
- **Maven**: `mvn test`

O diagrama pode ser regerado com `python docs/gerar_uml.py` (requer matplotlib).
