package com.izvoc.barber.Entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name= "tb_avaliacoes")
public class Avaliacao {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO )

    private Long id;

    private String comentario;



    //cliente e avaliacao
    @ManyToOne
    @JoinColumn(name ="clients_id")
    private Clients clients ;









    public Avaliacao(){


    }

    public Avaliacao(Long id, String comentario) {
        this.id = id;
        this.comentario = comentario;
    }

    public Long getId() {
        return id;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "Avaliacao{" +
                "id=" + id +
                ", comentario='" + comentario + '\'' +
                '}';
    }
}
