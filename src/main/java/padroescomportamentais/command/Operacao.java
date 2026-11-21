package padroescomportamentais.command;

/** Command: cada operação bancária é um objeto que sabe se executar e se desfazer. */
public interface Operacao {

    void executar();

    void desfazer();

    String descricao();
}
