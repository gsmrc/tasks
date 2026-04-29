package Task1.Task1.advice

import Task1.Task1.utils.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {


    @ExceptionHandler(ResourceNotFoundException)
    <T> ResponseEntity<ApiResponse<T>> handleResourceNotFoundException(ResourceNotFoundException ex)
    {
        ApiResponse<String> response = ApiResponse.error(ex.getMessage(),400)
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
