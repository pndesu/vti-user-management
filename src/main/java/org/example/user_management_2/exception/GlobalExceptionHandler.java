package org.example.user_management_2.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.example.user_management_2.common.BaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(BusinessException.class)
  public ResponseEntity<BaseResponse<Object>> handleBusinessException(BusinessException e) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new BaseResponse<>(null, e.getMessage()));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<BaseResponse<Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
    String errorMessage = e.getBindingResult().getFieldErrors().stream()
      .map(error -> error.getField() + ": " + error.getDefaultMessage())
      .collect(Collectors.joining(", "));
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new BaseResponse<>(null, errorMessage));
  }

  // TODO không được làm như này e nhé. Khi đã vào exception này có nghĩa là nó không phải 1 trong 2 loại bên trên;
  //  có nghĩa là 1 exception nào đó mà em chưa hề cover ở trong hệ thống; => vậy e trả ra message elà SimpleName + message không có ý nghĩa gì cả.
  //  Thay vào đó, message nên là "System error. Please try later"
  @ExceptionHandler(Exception.class)
  public ResponseEntity<BaseResponse<Object>> handleException(Exception e) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(new BaseResponse<>(null, e.getClass().getSimpleName() + ": " + e.getMessage()));
  }
}
