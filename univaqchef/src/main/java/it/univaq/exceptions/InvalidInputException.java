package it.univaq.exceptions;

public class InvalidInputException extends Exception {
    private final String field;

    public InvalidInputException(String message,String field){
        super(message);
        this.field=field;
    }
    public InvalidInputException() {
        this("Input non valido",null);
    }

    public InvalidInputException(String message) {
        this(message,null);
    }
    public String getField(){
        return field;
    }

}
