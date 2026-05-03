package com.supermarket.customers.presentacion.bean;

import com.supermarket.customers.domain.entity.UserBean;
import com.supermarket.customers.domain.usecase.RegistrationNewClientUseCase;
import com.supermarket.customers.presentacion.dto.RequestClientDto;
import com.supermarket.customers.presentacion.dto.RequestUserDto;
import com.supermarket.customers.presentacion.mapper.ClientMapper;
import com.supermarket.customers.presentacion.mapper.UserMapper;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

@Component("highClientBean")
@RequestScope
@RequiredArgsConstructor
@Getter
@Setter
public class RegistrationNewClientBean {

    private  RequestClientDto clientDto;
    private  RequestUserDto userDto;

    private final RegistrationNewClientUseCase registrationNewClientUseCase;
    private final ClientMapper clientMapper;
    private final UserMapper usermapper;

    @PostConstruct
    public void init(){
        this.clientDto = new RequestClientDto();
        this.userDto = new RequestUserDto();
    }
    public void  save(){
        if(userDto.getPassword() == null || userDto.getConfirmPassword() == null || !userDto.getPassword().equals(userDto.getConfirmPassword())){
            FacesContext.getCurrentInstance().addMessage("errorPassword", new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error","Las contraseñas no coniciden"));
            return;
        }
        userDto.setNames(clientDto.getName()+""+clientDto.getSurname());
        final var result = registrationNewClientUseCase.registerClientAndUser(clientMapper.toClientBean(clientDto),usermapper.toUserBean(userDto));
    }

}
