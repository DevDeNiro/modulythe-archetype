package ${package}.presentation.handler;

import com.modulythe.framework.domain.exception.BusinessException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Maps exceptions to HTTP responses (RFC 9457 problem details).
 * <p>
 * Runs before modulythe-core's {@code ServletGlobalExceptionHandler}, which only handles what is left
 * (500 with a reference id, details hidden):
 * <ul>
 *     <li>standard Spring MVC errors keep their status (400, 404, 405...);</li>
 *     <li>{@link BusinessException}: 422 with the business error codes;</li>
 *     <li>security exceptions are left to Spring Security (401/403).</li>
 * </ul>
 */
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ProblemDetail handleBusinessException(BusinessException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, exception.getMessage());
        problem.setTitle("Business rule violation");
        problem.setProperty("errors", exception.getBusinessErrors());
        return problem;
    }

    @ExceptionHandler({AccessDeniedException.class, AuthenticationException.class})
    public void rethrowSecurityException(RuntimeException exception) {
        throw exception;
    }
}
