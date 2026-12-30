package br.com.project.menusync.exception;

public class ConflictException extends  RuntimeException{

    public ConflictException(String message){
        super(message);
    }
}
