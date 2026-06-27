package com.Shumayl.demo.Exception;

public class ResourceNotFoundException extends RuntimeException{

    private String message;

    public ResourceNotFoundException(){
        super("resource not found");
    }
    public ResourceNotFoundException(String message){
        super(message);
    }
}
