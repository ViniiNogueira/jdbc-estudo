package db;

public class DBintegrityException extends RuntimeException {

//    exceção personalizada para erros de integridade (tentar deletar um registro que tem dependência em outra tabela, por exemplo)

    private static final long serialVersionUID = 1L;

    public DBintegrityException(String message) {
        super(message);
    }
}
