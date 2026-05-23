package exception;

public class SaldoInsuficienteException extends BancoException {
    public SaldoInsuficienteException(String s) {
        super("Erro: Saldo insuficiente");
    }
}
