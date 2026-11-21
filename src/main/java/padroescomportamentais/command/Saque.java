package padroescomportamentais.command;

import java.util.Locale;

public class Saque implements Operacao {

    private final ContaBancaria conta;
    private final double valor;

    public Saque(ContaBancaria conta, double valor) {
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        conta.sacar(valor);
    }

    @Override
    public void desfazer() {
        conta.depositar(valor);
    }

    @Override
    public String descricao() {
        return String.format(Locale.US, "Saque de R$ %.2f da conta %s", valor, conta.getNumero());
    }
}
