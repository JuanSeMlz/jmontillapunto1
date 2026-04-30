package com.montilla.jmkrp1.service;


import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;


import com.montilla.jmkrp1.model.Persona;
import com.montilla.jmkrp1.repository.PersonaRepository;


@Service
public class PersonaService {

	private final PersonaRepository repo = new PersonaRepository();
	
	
	public PersonaService() {
		
	}
	
	public List<Persona> obtenerTodas(){
		return repo.findAll();
	}
	
	public void guardar(Persona dto) {
		repo.save(dto);
	}
	
	public Persona buscarPorId(Long id) {
		return repo.findAll().stream().filter(p->p.getId().equals(id)).findFirst().orElse(null);
	}
	
	public boolean actualizar(Long id, Persona mod) {
		Persona existe = buscarPorId(id);
		if(existe!=null) {
			existe.setId(mod.getId());
			existe.setEdad(mod.getEdad());
			existe.setNombre(mod.getNombre());
			existe.setCorreo(mod.getCorreo());
			return true;
		}
		return false;
	}
	
	
	public boolean eliminar(Long id) {
		if(buscarPorId(id) != null) {
			repo.delete(id);
			return true;
		}
		return false;
	}
	
	
	
}
