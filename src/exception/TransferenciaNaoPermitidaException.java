package exception;

public class TransferenciaNaoPermitidaException extends BancoException {
    public TransferenciaNaoPermitidaException(String message) {
        super(message); //Tranferencia nao encontrada
    }
}
