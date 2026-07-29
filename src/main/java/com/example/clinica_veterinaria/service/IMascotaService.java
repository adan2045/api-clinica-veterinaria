
package com.example.clinica_veterinaria.service;

import com.example.clinica_veterinaria.dto.MascoDuenioDTO;
import com.example.clinica_veterinaria.model.Mascota;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public interface IMascotaService {
   public List<Mascota> getMascotas();
   public void saveMascota(Mascota mascota);
   public void deleteMascota(Long id);
   public Mascota findMascota(Long id);
   public void editMascota(Mascota mascota);
   public List<Mascota> getCaniche();
   public List<MascoDuenioDTO> getMacoDuenio();
   
   
   
}
