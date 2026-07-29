
package com.example.clinica_veterinaria.service;

import com.example.clinica_veterinaria.dto.MascoDuenioDTO;
import com.example.clinica_veterinaria.model.Mascota;
import com.example.clinica_veterinaria.repository.IMascotaRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MascotaService implements IMascotaService{

    @Autowired
    private IMascotaRepository repoMasco; 
    
    @Override
    public List<Mascota> getMascotas() {
        List <Mascota> listaMascotas= repoMasco.findAll();
        return listaMascotas;
    }

    @Override
    public void saveMascota(Mascota mascota) {
        repoMasco.save(mascota);
    }

    @Override
    public void deleteMascota(Long id) {
        repoMasco.deleteById(id);
    }

    @Override
    public Mascota findMascota(Long id) {
        return repoMasco.findById(id).orElse(null);
    }

    @Override
    public void editMascota(Mascota mascota) {
       this.saveMascota(mascota);
    }

    @Override
    public List<Mascota> getCaniche() {
        List<Mascota> listaMascotas = this.getMascotas();
        List<Mascota> listaCaniches = new ArrayList<>();
   
        for (Mascota mascota : listaMascotas) {
            if (mascota.getEspecie().equalsIgnoreCase("perro")
                    && mascota.getRaza().equalsIgnoreCase("caniche")){
            listaCaniches.add(mascota);
            }
        }
    return listaCaniches;
    
    }

    @Override
    public List<MascoDuenioDTO> getMacoDuenio() {
        

    List<Mascota> listaMascotas = this.getMascotas();
    List<MascoDuenioDTO> listaMascoDuenio = new ArrayList<>();

    for (Mascota masco : listaMascotas) {

        MascoDuenioDTO mascoDuenio = new MascoDuenioDTO();

        mascoDuenio.setNombre_mascota(masco.getNombre());
        mascoDuenio.setEspecie(masco.getEspecie());
        mascoDuenio.setRaza(masco.getRaza());

        mascoDuenio.setNombre_duenio(masco.getDuenio().getNombre());
        mascoDuenio.setApellido_duenio(masco.getDuenio().getApellido());

        listaMascoDuenio.add(mascoDuenio);
    }

    return listaMascoDuenio;
}
    }
    

