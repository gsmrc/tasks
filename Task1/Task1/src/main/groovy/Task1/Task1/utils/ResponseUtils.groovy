package Task1.Task1.utils

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

class ResponseUtils<T> {
    static <T> ResponseEntity<ApiResponse<T>> create(ApiResponse<T> response)
    {
        HttpStatus status = HttpStatus.valueOf(response.statusCode)
        return new ResponseEntity<>(response, status)
    }
}
