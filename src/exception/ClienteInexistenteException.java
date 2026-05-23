package exception;

public class ClienteInexistenteException extends BancoException {
    public ClienteInexistenteException(String message) {
        super(message);
    }
}
