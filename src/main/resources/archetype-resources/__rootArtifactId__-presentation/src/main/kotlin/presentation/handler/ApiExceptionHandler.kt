package ${package}.presentation.handler

import com.modulythe.framework.domain.exception.BusinessException
import org.springframework.core.Ordered
import org.springframework.core.annotation.Order
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.security.access.AccessDeniedException
import org.springframework.security.core.AuthenticationException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler

/**
 * Maps exceptions to HTTP responses (RFC 9457 problem details).
 *
 * Runs before modulythe-core's `ServletGlobalExceptionHandler`, which only handles what is left
 * (500 with a reference id, details hidden):
 * - standard Spring MVC errors keep their status (400, 404, 405...);
 * - [BusinessException]: 422 with the business error codes;
 * - security exceptions are left to Spring Security (401/403).
 */
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
class ApiExceptionHandler : ResponseEntityExceptionHandler() {

    @ExceptionHandler(BusinessException::class)
    fun handleBusinessException(exception: BusinessException): ProblemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, exception.message).apply {
            title = "Business rule violation"
            setProperty("errors", exception.businessErrors)
        }

    @ExceptionHandler(AccessDeniedException::class, AuthenticationException::class)
    fun rethrowSecurityException(exception: RuntimeException) {
        throw exception
    }
}
