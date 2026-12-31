package com.izvoc.barber.Service;

import com.izvoc.barber.DTO.AvaliacaoDTO;
import com.izvoc.barber.Entities.Avaliacao;
import com.izvoc.barber.Entities.Clients;
import com.izvoc.barber.Repository.AvaliacaoRepository;
import com.izvoc.barber.Repository.ClientsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AvaliacaoService {


    @Autowired
    AvaliacaoRepository ARepository;

    @Autowired
    ClientsRepository clientsRepository;

    public AvaliacaoDTO insertAvaliacao(AvaliacaoDTO avaDTO){

        Avaliacao avalia = new Avaliacao ();
// Recupera um cliente já persistido
        Clients client = clientsRepository.findByCpf(avaDTO.getCpf())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        avalia.setClients(client);
        avalia.setComentario(avaDTO.getComentario());
        ARepository.save(avalia);
        return    new AvaliacaoDTO(avalia.getId(),  avalia.getClients().getCPF(), avalia.getComentario());


    }

    public List<AvaliacaoDTO> getAll(){
         List <Avaliacao> avalia = ARepository.findAll();
         List<AvaliacaoDTO> avaDTO = new ArrayList<>();
        for (Avaliacao avali : avalia){
         AvaliacaoDTO avaliDTO = new AvaliacaoDTO(

                 avali.getId(),
                 avali.getClients().getCPF(),
                 avali.getComentario()


         );
            avaDTO.add(avaliDTO);
        }

        return avaDTO;

    }

    public AvaliacaoDTO deleteComentario(Long id){

        Avaliacao avalia = ARepository.findById(id).orElseThrow(()-> new RuntimeException("Avaliação não existente"));
        AvaliacaoDTO avaDTO = new AvaliacaoDTO(
                avalia.getId(),
                avalia.getClients().getCPF(),
                avalia.getComentario()


        );
        ARepository.delete(avalia);
        return avaDTO;
    }

}
