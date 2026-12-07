package com.izvoc.barber.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClientsDTO {
private Long id;
@NotBlank(message ="Não pode enviar em branco")
@Size( min= 1, max =50,message="precisa ter de 1 a 50 caracteres")
private String name;
@NotBlank(message ="Não pode enviar em branco")
private String email;
@NotBlank(message ="Não pode enviar em branco")
private String CPF;



public ClientsDTO(){

}

    public ClientsDTO(Long id, String name, String email, String CPF) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.CPF = CPF;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCPF() {
        return CPF;
    }
}
