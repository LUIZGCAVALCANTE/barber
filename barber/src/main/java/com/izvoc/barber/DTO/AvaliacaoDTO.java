package com.izvoc.barber.DTO;


public class AvaliacaoDTO {
    private Long id;
    private String cpf;
    private String comentario;


    public AvaliacaoDTO (){}


    public AvaliacaoDTO(Long id, String CPF,  String comentario) {
        this.id = id;
        this.cpf=CPF;
        this.comentario = comentario;
    }

    public String getCpf() {
        return cpf;
    }

    public Long getId() {
        return id;
    }

    public String getComentario() {
        return comentario;
    }


}
