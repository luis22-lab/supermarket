package com.supermarket.customers.security.handler;

import com.supermarket.customers.domain.usecase.AuthenticateSuccessUseCase;
import com.supermarket.customers.security.policy.LoginPolicy;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final AuthenticateSuccessUseCase authenticateSuccessUseCase;
    private final LoginPolicy loginPolicy;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        String userName = authentication.getName();
        authenticateSuccessUseCase.onSuccess(userName);
        response.sendRedirect(request.getContextPath() + "/pages/home.xhtml");
    }
}
