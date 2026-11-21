package padroescomportamentais.command;

import java.util.Locale;

public class Transferencia implements Operacao {

    private final ContaBancaria origem;
    private final ContaBancaria destino;
    private final double valor;

    public Transferencia(ContaBancaria origem, ContaBancaria destino, double valor) {
        if (origem == destino) {
            throw new IllegalArgumentException("Origem e destino devem ser contas diferentes");
        }
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
    }

    @Override
    public void executar() {
        origem.sacar(valor);
        destino.depositar(valor);
    }

    @Override
    public void desfazer() {
        destino.sacar(valor);
        origem.depositar(valor);
    }

    @Override
    public String descricao() {
        return String.format(Locale.US, "Transferência de R$ %.2f da conta %s para a conta %s",
                valor, origem.getNumero(), destino.getNumero());
    }
}
