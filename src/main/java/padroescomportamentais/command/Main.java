package padroescomportamentais.command;

import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        ContaBancaria maria = new ContaBancaria("1001-7", "Maria Silva", 1000.00);
        ContaBancaria joao = new ContaBancaria("2002-5", "João Souza", 500.00);
        TerminalBancario terminal = new TerminalBancario();

        terminal.executar(new Deposito(maria, 200.00));
        terminal.executar(new Transferencia(maria, joao, 300.00));
        terminal.executar(new Saque(joao, 100.00));
        terminal.getHistorico().forEach(System.out::println);

        terminal.desfazerUltima();
        System.out.println("Após estornar o último saque:");
        System.out.println(String.format(Locale.US, "Maria: R$ %.2f | João: R$ %.2f", maria.getSaldo(), joao.getSaldo()));
    }
}
