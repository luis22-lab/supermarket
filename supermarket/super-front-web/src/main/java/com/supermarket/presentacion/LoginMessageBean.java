package com.supermarket.presentacion;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

@Component("loginMessageBean")
@RequestScope
public class LoginMessageBean {
    public void init() {
        FacesContext ctx = FacesContext.getCurrentInstance();
        if (ctx == null) {
            return;
        }
        Object message = ctx.getExternalContext().getSessionMap().remove("AUTH_ERROR_MESSAGE");
        Object code = ctx.getExternalContext().getSessionMap().remove("AUTH_ERROR_CODE");
        Object trace = ctx.getExternalContext().getSessionMap().remove("AUTH_TRACE_ID");
        if (message != null) {
            String detail = "Código: " + code + " | Trace: " + trace;
            ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, message.toString(), detail));
        }
    }
}
