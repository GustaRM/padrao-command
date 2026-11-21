package padroescomportamentais.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TerminalBancarioTest {

    private ContaBancaria maria;
    private ContaBancaria joao;
    private TerminalBancario terminal;

    @BeforeEach
    void iniciar() {
        maria = new ContaBancaria("1001-7", "Maria Silva", 1000.00);
        joao = new ContaBancaria("2002-5", "João Souza", 500.00);
        terminal = new TerminalBancario();
    }

    @Test
    void deveExecutarDeposito() {
        terminal.executar(new Deposito(maria, 200.00));
        assertEquals(1200.00, maria.getSaldo(), 0.001);
    }

    @Test
    void deveExecutarSaque() {
        terminal.executar(new Saque(maria, 300.00));
        assertEquals(700.00, maria.getSaldo(), 0.001);
    }

    @Test
    void deveExecutarTransferencia() {
        terminal.executar(new Transferencia(maria, joao, 300.00));
        assertEquals(700.00, maria.getSaldo(), 0.001);
        assertEquals(800.00, joao.getSaldo(), 0.001);
    }

    @Test
    void deveDesfazerDeposito() {
        terminal.executar(new Deposito(maria, 200.00));
        terminal.desfazerUltima();
        assertEquals(1000.00, maria.getSaldo(), 0.001);
    }

    @Test
    void deveDesfazerSaque() {
        terminal.executar(new Saque(maria, 300.00));
        terminal.desfazerUltima();
        assertEquals(1000.00, maria.getSaldo(), 0.001);
    }

    @Test
    void deveDesfazerTransferencia() {
        terminal.executar(new Transferencia(maria, joao, 300.00));
        terminal.desfazerUltima();
        assertEquals(1000.00, maria.getSaldo(), 0.001);
        assertEquals(500.00, joao.getSaldo(), 0.001);
    }

    @Test
    void deveDesfazerEmOrdemInversa() {
        terminal.executar(new Deposito(maria, 200.00));
        terminal.executar(new Transferencia(maria, joao, 300.00));
        terminal.executar(new Saque(joao, 100.00));

        terminal.desfazerUltima();
        assertEquals(800.00, joao.getSaldo(), 0.001);
        terminal.desfazerUltima();
        assertEquals(1200.00, maria.getSaldo(), 0.001);
        assertEquals(500.00, joao.getSaldo(), 0.001);
        terminal.desfazerUltima();
        assertEquals(1000.00, maria.getSaldo(), 0.001);
        assertTrue(terminal.getHistorico().isEmpty());
    }

    @Test
    void deveRegistrarHistoricoNaOrdemDeExecucao() {
        terminal.executar(new Deposito(maria, 200.00));
        terminal.executar(new Transferencia(maria, joao, 300.00));
        assertEquals(2, terminal.getHistorico().size());
        assertEquals("Depósito de R$ 200.00 na conta 1001-7", terminal.getHistorico().get(0));
        assertEquals("Transferência de R$ 300.00 da conta 1001-7 para a conta 2002-5", terminal.getHistorico().get(1));
    }

    @Test
    void operacaoQueFalhaNaoEntraNoHistorico() {
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> terminal.executar(new Saque(joao, 600.00)));
        assertEquals("Saldo insuficiente na conta 2002-5", e.getMessage());
        assertTrue(terminal.getHistorico().isEmpty());
        assertEquals(500.00, joao.getSaldo(), 0.001);
    }

    @Test
    void naoDeveDesfazerSemOperacoes() {
        IllegalStateException e = assertThrows(IllegalStateException.class, terminal::desfazerUltima);
        assertEquals("Não há operações para desfazer", e.getMessage());
    }

    @Test
    void estornoQueFalhaMantemOperacaoNoHistorico() {
        terminal.executar(new Deposito(joao, 100.00));
        joao.sacar(550.00);
        assertThrows(IllegalStateException.class, terminal::desfazerUltima);
        assertEquals(1, terminal.getHistorico().size());
    }

    @Test
    void naoDeveAceitarValorNegativoOuTransferenciaParaMesmaConta() {
        assertThrows(IllegalArgumentException.class, () -> terminal.executar(new Deposito(maria, -10)));
        assertThrows(IllegalArgumentException.class, () -> new Transferencia(maria, maria, 10));
    }
}
