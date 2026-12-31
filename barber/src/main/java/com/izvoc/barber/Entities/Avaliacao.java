package com.izvoc.barber.Entities;

import jakarta.persistence.*;

@Entity
@Table(name= "tb_avaliacoes")
public class Avaliacao {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO )

    private Long id;
    private String cpf;
    private String comentario;



    //cliente e avaliacao
    @ManyToOne
    @JoinColumn(name ="clients_id")
    private Clients clients ;

    public Clients getClients() {
        return clients;
    }

    public void setClients(Clients clients) {
        this.clients = clients;
    }

    public Avaliacao(){


    }

    public Avaliacao(Long id,     String CPF, String comentario) {
        this.id = id;
        this.cpf=CPF;
        this.comentario = comentario;
    }

    public String getCPF() {
        return cpf;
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
