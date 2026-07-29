
package com.example.clinica_veterinaria.Controller;

import com.example.clinica_veterinaria.dto.MascoDuenioDTO;
import com.example.clinica_veterinaria.model.Mascota;
import com.example.clinica_veterinaria.service.IMascotaService;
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
public class MascotaController {
    
    @Autowired 
    private IMascotaService mascoServ;
    
    @GetMapping("/mascotas/traer")
    public List<Mascota> traerMascotas(){
        return mascoServ.getMascotas();
    }
    @PostMapping("/mascotas/crear")
    public String saveMascota(@RequestBody Mascota mascota){
    mascoServ.saveMascota(mascota);
        return "La mascota fue creada correctamente";
    }
    
    @DeleteMapping("/mascotas/delete/{id}")
    public String deleteMascota(@PathVariable Long id ){
        mascoServ.deleteMascota(id);
        return "La mascota fue eliminada correctamente ";
    }
    
    @PutMapping("/mascota/editar")
    public Mascota editMascota(@RequestBody Mascota mascota){
    mascoServ.editMascota(mascota);
    return mascoServ.findMascota(mascota.getId());
    }
    
    @GetMapping("/mascota/traer-caniches")
    public List<Mascota> traerCaniches(){
    
        return mascoServ.getCaniche();
    
    }
    
    @GetMapping("/mascota/traer-duenios")
    public List<MascoDuenioDTO> traerDuenios(){
    
        return mascoServ.getMacoDuenio();
    }
}
