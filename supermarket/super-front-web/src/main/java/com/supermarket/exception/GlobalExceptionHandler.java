package com.supermarket.exception;

import com.supermarket.customers.domain.exception.DomainSecurityException;
import jakarta.faces.FacesException;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExceptionHandler;
import jakarta.faces.context.ExceptionHandlerWrapper;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ExceptionQueuedEvent;
import jakarta.faces.event.ExceptionQueuedEventContext;
import lombok.extern.slf4j.Slf4j;

import java.util.Iterator;
import java.util.UUID;

@Slf4j
public class GlobalExceptionHandler extends ExceptionHandlerWrapper {

    private final ExceptionHandler wrapped;

    public GlobalExceptionHandler(ExceptionHandler wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public ExceptionHandler getWrapped() {
        return wrapped;
    }

    @Override
    public void handle() throws FacesException {
        Iterator<ExceptionQueuedEvent> events = getUnhandledExceptionQueuedEvents().iterator();

        while (events.hasNext()) {
            ExceptionQueuedEvent event = events.next();
            ExceptionQueuedEventContext context = (ExceptionQueuedEventContext) event.getSource();
            Throwable ex = context.getException();
            Throwable root = rootCause(ex);

            String traceId = UUID.randomUUID().toString();

            try {
                FacesContext faces = FacesContext.getCurrentInstance();
                ErrorView errorView = mapToView(root, traceId);

                log.error("JSF error code={} traceId={} msg={}",
                        errorView.code(), traceId, root.getMessage(), root);

                faces.addMessage(null, new FacesMessage(
                        errorView.severity(),
                        errorView.userMessage(),
                        "Código: " + errorView.code() + " | Trace: " + traceId
                ));

                // Si quieres navegación forzada:
                // faces.getExternalContext().redirect(faces.getExternalContext().getRequestContextPath() + "/error.xhtml");
                // faces.responseComplete();

            } catch (Exception handlerEx) {
                log.error("Error en GlobalJsfExceptionHandler traceId={}", traceId, handlerEx);
            } finally {
                events.remove();
            }
        }

        getWrapped().handle();
    }

    private Throwable rootCause(Throwable ex) {
        Throwable result = ex;
        while (result.getCause() != null) result = result.getCause();
        return result;
    }

    private ErrorView mapToView(Throwable ex, String traceId) {
        if (ex instanceof DomainSecurityException dse) {
            return new ErrorView(
                    "CUS_AUTH_403",
                    dse.getMessage(),
                    FacesMessage.SEVERITY_WARN
            );
        }
        return new ErrorView(
                "GEN_500",
                "Ha ocurrido un error inesperado. Contacta soporte.",
                FacesMessage.SEVERITY_ERROR
        );
    }

    record ErrorView(String code, String userMessage, FacesMessage.Severity severity) {}
}