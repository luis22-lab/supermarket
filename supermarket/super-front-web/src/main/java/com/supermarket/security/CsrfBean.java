package com.supermarket.security;

import jakarta.faces.context.FacesContext;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

@Component("csrfBean")
@RequestScope
public class CsrfBean {

    public boolean isAvailable() {
        return resolveToken() != null;
    }

    public String getParameterName() {
        CsrfToken token = resolveToken();
        return token != null ? token.getParameterName() : "";
    }

    public String getToken() {
        CsrfToken token = resolveToken();
        return token != null ? token.getToken() : "";
    }

    private CsrfToken resolveToken() {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        if (facesContext == null) {
            return null;
        }

        Object value = facesContext.getExternalContext().getRequestMap().get("_csrf");
        return value instanceof CsrfToken csrfToken ? csrfToken : null;
    }
}
