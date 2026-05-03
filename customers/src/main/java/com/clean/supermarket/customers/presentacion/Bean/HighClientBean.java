package com.clean.supermarket.customers.presentacion.Bean;

import com.clean.supermarket.customers.domain.usecase.NewClientUseCase;
import com.clean.supermarket.customers.presentacion.dto.RequestClientDto;
import com.clean.supermarket.customers.presentacion.mapper.ClientMapper;
import jakarta.enterprise.context.RequestScoped;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

@Component("highClientBean")
@RequestScoped
@Getter
@Setter
public class HighClientBean {

    private String user;
    private String password;
    private String confirmPassword;
    private String name;
    private String surname;
    private String typeDoc;
    private String numberDoc;
    private long numberPhone;
    private String email;

    private NewClientUseCase newClientUseCase;
    private ClientMapper clientMapper;

    public void  save(){
        if(!password.equals(confirmPassword) || password == null || confirmPassword == null){
            FacesContext.getCurrentInstance().addMessage("errorPassword", new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error","Las contraseñas no coniciden"));
        }
        RequestClientDto dto = new RequestClientDto(getTypeDoc(),getNumberDoc(),getName(),getSurname(),getNumberPhone(),getEmail());
        newClientUseCase.newClient(clientMapper.toClientBean(dto));
    }

}
