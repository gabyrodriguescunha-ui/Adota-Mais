//package com.Grupo1.AdotaMais.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ProblemDetail;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//@RestControllerAdvice
//
//public class GlobalHandler {
//
//    @ExceptionHandler (RecursoNaoEncontradoException.class)
//    public ProblemDetail handleRecursoNaoEncontradoException (RecursoNaoEncontradoException erro){
//        ProblemDetail detalhes = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, erro.getMessage());
//        detalhes.setTitle("Recurso não encontrado");
//        return detalhes;
//    }
//
//    @ExceptionHandler (RecursoDuplicadoException.class)
//    public ProblemDetail handleRecursoDuplicadoException (RecursoDuplicadoException erro){
//        ProblemDetail detalhes = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, erro.getMessage());
//        detalhes.setTitle("Recurso já existente");
//        return detalhes;
//    }
//
//    @ExceptionHandler (ErroDeValidacaoException.class)
//    public ProblemDetail handleErroValidacaoException (ErroDeValidacaoException erro){
//        ProblemDetail detalhes = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, erro.getMessage());
//        detalhes.setTitle("Campo inválido");
//        return detalhes;
//    }
//
//
//}
//
////// Trata erros de recursos não encontrados (404)
////@ExceptionHandler(ResourceNotFoundException.class)
////public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
////    ErrorDetails errorDetails = new ErrorDetails(
////            LocalDateTime.now(),
////            ex.getMessage(),
////            request.getDescription(false)
////    );
////    return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
////}
////
////// Trata erros de regra de negócio (400)
////@ExceptionHandler(BusinessException.class)
////public ResponseEntity<ErrorDetails> handleBusinessException(BusinessException ex, WebRequest request) {
////    ErrorDetails errorDetails = new ErrorDetails(
////            LocalDateTime.now(),
////            ex.getMessage(),
////            request.getDescription(false)
////    );
////    return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
////}
////
////// Trata qualquer outro erro inesperado (500)
////@ExceptionHandler(Exception.class)
////public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex, WebRequest request) {
////    ErrorDetails errorDetails = new ErrorDetails(
////            LocalDateTime.now(),
////            "Ocorreu um erro interno no servidor.",
////            request.getDescription(false)
////    );
////    return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
////}
////}
package com.Grupo1.AdotaMais.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ProblemDetail handleRecursoNaoEncontradoException(RecursoNaoEncontradoException erro) {
        ProblemDetail detalhes = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, erro.getMessage());
        detalhes.setTitle("Recurso não encontrado");
        return detalhes;
    }

    @ExceptionHandler(RecursoDuplicadoException.class)
    public ProblemDetail handleRecursoDuplicadoException(RecursoDuplicadoException erro) {
        ProblemDetail detalhes = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, erro.getMessage());
        detalhes.setTitle("Recurso já existente");
        return detalhes;
    }

    @ExceptionHandler(ErroDeValidacaoException.class)
    public ProblemDetail handleErroValidacaoException(ErroDeValidacaoException erro) {
        ProblemDetail detalhes = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, erro.getMessage());
        detalhes.setTitle("Campo inválido");
        return detalhes;
    }

    // ✅ NOVO: Trata qualquer erro inesperado do sistema
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleErroInterno(Exception erro) {
        ProblemDetail detalhes = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocorreu um erro interno no servidor. Tente novamente mais tarde."
        );
        detalhes.setTitle("Erro interno");
        return detalhes;
    }

}