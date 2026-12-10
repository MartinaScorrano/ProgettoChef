package it.univaq.exceptions;

public class LoadErrorException extends Exception {
    public LoadErrorException(){
        super("Il caricamento dei dati non è andato a buon fine");
    }
    public LoadErrorException(String message){
        super(message);
    }
    public LoadErrorException(String message,Throwable cause){
        super(message,cause);
    }
}
