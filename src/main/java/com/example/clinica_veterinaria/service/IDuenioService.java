
package com.example.clinica_veterinaria.service;

import com.example.clinica_veterinaria.model.Duenio;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public interface IDuenioService {
   
    public List<Duenio> getDuenios();
    public void saveDuenio(Duenio duenio);
    public void deleteDuenio(Long id);
    public Duenio findDuenio(Long id);
    public void editDuenio(Duenio duenio);
}
