package com.transito_api.domain.exception;


import org.jspecify.annotations.Nullable;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;

@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    private static void accept(ObjectError objectError) {
//        System.out.println(new StringBuilder().append((FieldError) objectError
//                .getCode()).append("-").append(objectError.getDefaultMessage()).toString());
//    }

//    @Override
//    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
//                                                                            HttpHeaders headers,
//                                                                            HttpStatusCode status,
//                                                                            WebRequest request) {

//        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status);
//        problemDetail.setTitle("Um ou mais campos estão inválidos");
//        problemDetail.setType(URI.create("https://teste.com.br/errors"));
//
//        ex.getBindingResult().getAllErrors().stream()
//                .forEach(ApiExceptionHandler::accept);
//        return  handleExceptionInternal(ex, problemDetail, headers, status, request);
//        return super.handleMethodArgumentNotValid(ex, headers, status, request);
//    }

//    @ExceptionHandler(NegocioException.class)
//    public ProblemDetail handleNegocio(NegocioException e){
//            ProblemDetail problemDetail = ProblemDetail
//        }

    }
}
