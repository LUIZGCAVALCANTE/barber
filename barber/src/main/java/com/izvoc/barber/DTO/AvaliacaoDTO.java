package com.izvoc.barber.DTO;

public class AvaliacaoDTO {
    private Long id;

    private String comentario;


    public AvaliacaoDTO (){}


    public AvaliacaoDTO(Long id, String comentario) {
        this.id = id;
        this.comentario = comentario;
    }


    public Long getId() {
        return id;
    }

    public String getComentario() {
        return comentario;
    }
}
