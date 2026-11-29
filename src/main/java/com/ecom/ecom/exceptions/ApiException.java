package com.ecom.ecom.exceptions;


public class ApiException extends RuntimeException{
    private static final Long serialVersionId = 1L;

    public ApiException(){

    }

    public ApiException(String message){
        super(message);
    }
}
