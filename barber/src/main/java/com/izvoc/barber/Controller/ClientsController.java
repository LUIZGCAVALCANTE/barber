package com.izvoc.barber.Controller;

import com.izvoc.barber.DTO.ClientsDTO;
import com.izvoc.barber.Entities.Clients;
import com.izvoc.barber.Service.ClientsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barber")
public class ClientsController {

    @Autowired
    private ClientsService ClientsService;

    @PostMapping("/newclients")
    public  ResponseEntity <ClientsDTO> InsertClient(@Valid @RequestBody ClientsDTO clientsDTO){


        return ResponseEntity.ok(ClientsService.InsertClient(clientsDTO));

    }

    @GetMapping("/getallclients")
    public ResponseEntity <List <ClientsDTO>> getAll(){

        return ResponseEntity.ok(         ClientsService.getAll()
);
    }

    @GetMapping("/clients/{id}")
    public ResponseEntity<ClientsDTO> getById(@PathVariable Long id) {

        ClientsDTO client = ClientsService.getId(id);

        return ResponseEntity.ok(client);
    }

    @PutMapping("update/{id}")
    public ClientsDTO ClientUpdate(@Valid @RequestBody ClientsDTO clientsDTO, @PathVariable Long id){

        return ClientsService.ClientUpdate(clientsDTO, id);
    }

    @DeleteMapping("/dell/{id}")

    public ResponseEntity <ClientsDTO> deleteUserId(@PathVariable Long id){
        return ResponseEntity.ok(ClientsService.deleteUserId(id));
    }

}
