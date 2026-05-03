package com.supermarket.customers.security.handler;

import com.supermarket.customers.domain.enums.AuthenticateFailureReason;
import com.supermarket.customers.domain.usecase.AuthenticateFailureUserUseCase;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    private final AuthenticateFailureUserUseCase authenticateFailureUserUseCase;

    @Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception) throws IOException, ServletException {

        AuthenticateFailureReason reason = mapFailureReason(exception);

        String username = request.getParameter("username");
        if (username != null && !username.isBlank()) {
            authenticateFailureUserUseCase.onFailure(username, reason);
        }

        String code = "AUTH_500";
        String message = "Error de autenticación. Contacta soporte.";

        if (reason == AuthenticateFailureReason.BAD_CREDENTIALS
                || reason == AuthenticateFailureReason.USER_NOT_FOUND) {
            code = "AUTH_001";
            message = "Usuario o contraseña incorrectos.";
        } else if (reason == AuthenticateFailureReason.LOCKED) {
            code = "AUTH_002";
            message = "Cuenta bloqueada temporalmente.";
        } else if (reason == AuthenticateFailureReason.DISABLED) {
            code = "AUTH_003";
            message = "Cuenta inactiva.";
        } else if (reason == AuthenticateFailureReason.CREDENTIALS_EXPIRED) {
            code = "AUTH_004";
            message = "Debe cambiar su contraseña.";
        }

        String traceId = UUID.randomUUID().toString();
        HttpSession session = request.getSession(true);
        session.setAttribute("AUTH_ERROR_CODE", code);
        session.setAttribute("AUTH_ERROR_MESSAGE", message);
        session.setAttribute("AUTH_TRACE_ID", traceId);

        response.sendRedirect(request.getContextPath() + "/login.xhtml");
    }

    private AuthenticateFailureReason mapFailureReason(AuthenticationException exception) {
        if (exception instanceof BadCredentialsException) {
            return AuthenticateFailureReason.BAD_CREDENTIALS;
        }
        if (exception instanceof UsernameNotFoundException) {
            return AuthenticateFailureReason.USER_NOT_FOUND;
        }
        if (exception instanceof LockedException) {
            return AuthenticateFailureReason.LOCKED;
        }
        if (exception instanceof DisabledException) {
            return AuthenticateFailureReason.DISABLED;
        }
        if (exception instanceof CredentialsExpiredException) {
            return AuthenticateFailureReason.CREDENTIALS_EXPIRED;
        }
        return AuthenticateFailureReason.TECHNICAL_ERROR;
    }
}