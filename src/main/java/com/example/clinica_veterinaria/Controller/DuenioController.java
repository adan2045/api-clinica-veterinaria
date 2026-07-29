
package com.example.clinica_veterinaria.Controller;

import com.example.clinica_veterinaria.model.Duenio;
import com.example.clinica_veterinaria.service.IDuenioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DuenioController {
    @Autowired
    private IDuenioService duenioServ;
    
    @GetMapping("/duenio/traer")
    public List<Duenio> getDuenios(){
        return duenioServ.getDuenios();
    }
    
    @PostMapping("/duenio/crear")
    public String saveDuenio(@RequestBody Duenio duenio){
    
        duenioServ.saveDuenio(duenio);
        
        return "El dueño fue creado correctamente";
    }
    
    @DeleteMapping("/duenio/delete/{id}")
    public String deleteDuenio(@PathVariable Long id){
        duenioServ.deleteDuenio(id);
        return "El dueño fue borrado correctamente";
    }
    
    @PutMapping("/duenio/editar")
    public Duenio editDuenio(@RequestBody Duenio duenio){
        duenioServ.editDuenio(duenio);
        
        return duenioServ.findDuenio(duenio.getId_duenio());
    
    }
     
}
