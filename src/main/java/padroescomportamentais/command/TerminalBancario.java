package padroescomportamentais.command;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/**
 * Invoker: executa as operações sem saber o que cada uma faz,
 * guarda o histórico e permite desfazer a última (estorno).
 */
public class TerminalBancario {

    private final Deque<Operacao> historico = new ArrayDeque<>();

    public void executar(Operacao operacao) {
        operacao.executar();
        historico.push(operacao);
    }

    public void desfazerUltima() {
        if (historico.isEmpty()) {
            throw new IllegalStateException("Não há operações para desfazer");
        }
        historico.peek().desfazer();
        historico.pop();
    }

    public List<String> getHistorico() {
        List<String> descricoes = new ArrayList<>();
        Iterator<Operacao> it = historico.descendingIterator();
        while (it.hasNext()) {
            descricoes.add(it.next().descricao());
        }
        return descricoes;
    }
}
