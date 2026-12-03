public class LeitorInvalidoException extends RuntimeException {

    public LeitorInvalidoException(String mensagem) {
        super(mensagem);
    }

    public LeitorInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}