package hr.algebra.iis.users.iisprojectgoran.controller.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = AuthRestController.class)
public class AuthExceptionHandler {

    private static final String INVALID_CREDENTIALS = "Invalid username or password";
    private static final String INVALID_REFRESH_TOKEN = "Invalid or expired refresh token";

    @ExceptionHandler(AuthenticationException.class)
    public ProblemDetail handleAuthenticationException(AuthenticationException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, INVALID_CREDENTIALS);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ProblemDetail handleRefreshTokenFailure(IllegalStateException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, INVALID_REFRESH_TOKEN);
    }
}
