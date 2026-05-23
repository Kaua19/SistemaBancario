package exception;

public class OperacaoInvalidaException extends BancoException {
    public OperacaoInvalidaException(String message) {
        super(message); //Operacao invalida
    }
}
