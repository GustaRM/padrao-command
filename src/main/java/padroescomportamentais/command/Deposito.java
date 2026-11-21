package padroescomportamentais.command;

import java.util.Locale;

public class Deposito implements Operacao {

    private final ContaBancaria conta;
    private final double valor;

    public Deposito(ContaBancaria conta, double valor) {
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        conta.depositar(valor);
    }

    @Override
    public void desfazer() {
        conta.sacar(valor);
    }

    @Override
    public String descricao() {
        return String.format(Locale.US, "Depósito de R$ %.2f na conta %s", valor, conta.getNumero());
    }
}
