package com.transito.api.domain.exception;

public class NegocioException  extends RuntimeException{

    public NegocioException(String message){
        super(message);
    }
}
