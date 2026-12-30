package com.example.demo.entity.exceptions;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.ErrorResponse;

import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

// Global exception handler for the application. This class handles various exceptions that may occur during the execution of the application and provides appropriate responses to the client.
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    // Lỗi nghiệp vụ từ service
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorResponse> handleAppException(AppException ex, HttpServletRequest request){
        ErrorCode errorCode = ex.getErrorCode();
        return buildResponse(errorCode, ex.getMessage(), ex.getDetails(), request);
    }

    // Lỗi @Valid trên DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request){
        Map<String, String> fieldErrors=new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        });
        
        return buildResponse(ErrorCode.VALIDATION_ERROR, ErrorCode.VALIDATION_ERROR.getMessage(), fieldErrors, request);
    }

    // Lỗi Json sai định dạng, sai kiểu dữ liệu trong body
    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleJsonParseError(org.springframework.http.converter.HttpMessageNotReadableException ex, HttpServletRequest request){
        return buildResponse(ErrorCode.INVALID_REQUEST_BODY, ErrorCode.INVALID_REQUEST_BODY.getMessage(), null, request);
    }
    
    //Lỗi xung đột Optimistic Locking (@Version) khi cập nhật dữ liệu
    @ExceptionHandler(org.springframework.dao.OptimisticLockingFailureException.class)
    public ResponseEntity<ErrorResponse> handleOptimisticLockingFailure(org.springframework.dao.OptimisticLockingFailureException ex, HttpServletRequest request){
        return buildResponse(ErrorCode.CONCURRENT_MODIFICATION, ErrorCode.CONCURRENT_MODIFICATION.getMessage(), null, request);
    }
    
    // Lỗi sai định dạng UUID trên url 
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleInvalidPathParameter(MethodArgumentTypeMismatchException ex, HttpServletRequest request){
        return buildResponse(ErrorCode.INVALID_PATH_PARAMETER, ErrorCode.INVALID_PATH_PARAMETER.getMessage(), null, request);
    }
    
    // Lỗi không lường trước
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpectedException(Exception ex, HttpServletRequest request){
        return buildResponse(ErrorCode.INTERNAL_SERVER_ERROR, ErrorCode.INTERNAL_SERVER_ERROR.getMessage(), null, request);
    }

    //buildResponse function
    private ResponseEntity<ErrorResponse> buildResponse(ErrorCode errorCode, String message, Object details, HttpServletRequest request){
        ErrorResponse errorResponse = new ErrorResponse(
            Instant.now(),
            errorCode.getStatus().value(),
            errorCode.getCode(),
            errorCode.name(),
            message,
            details,
            request.getRequestURI()
        );
                
        return ResponseEntity.status(errorCode.getStatus()).body(errorResponse);
    }
}
