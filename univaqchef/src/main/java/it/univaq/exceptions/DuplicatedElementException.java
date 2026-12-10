package it.univaq.exceptions;

public class DuplicatedElementException extends Exception {
    public DuplicatedElementException(){
super("L'elemento che stai cercando è già presente");
    }
    public DuplicatedElementException(String message){
        super(message);
    }
    
}
