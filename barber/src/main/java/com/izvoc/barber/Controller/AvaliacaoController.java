package com.izvoc.barber.Controller;


import com.izvoc.barber.DTO.AvaliacaoDTO;
import com.izvoc.barber.Service.AvaliacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacao")
public class AvaliacaoController {
    @Autowired
    AvaliacaoService avaService;

    @PostMapping("/newComment")
    public AvaliacaoDTO insertAvaliacao(@RequestBody AvaliacaoDTO avaDTO)
    {
        return avaService.insertAvaliacao(avaDTO);
    }




    @GetMapping("/all")
    public List<AvaliacaoDTO> getAll(){

        return avaService.getAll();
    }

    @DeleteMapping("/dell/{id}")
    public AvaliacaoDTO deleteComentario(@PathVariable Long id){

        return avaService.deleteComentario(id);
    }

}
