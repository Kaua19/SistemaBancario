package exception;

public class ContaInexistenteException extends BancoException {
    public ContaInexistenteException(String message) {
        super(message); //Conta nao encontrada
    }
}
