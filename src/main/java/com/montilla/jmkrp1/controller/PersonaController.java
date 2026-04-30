package com.montilla.jmkrp1.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.montilla.jmkrp1.model.Persona;
import com.montilla.jmkrp1.service.PersonaService;

@RestController
@RequestMapping("/persona")
public class PersonaController {

	
	  private final PersonaService service;
	  
	  public PersonaController(PersonaService service) {
		  this.service = service;
	  }
	  
	  @GetMapping
	  public List<Persona> getPersona(){
		  return service.obtenerTodas();
	  }
	  
	  @GetMapping("/{id}")
	  public Persona getPersona(@PathVariable Long id) {
		  return service.buscarPorId(id);
	  }
	  

	   	@PostMapping
	   	public String postPersona(@RequestBody Persona p) {
			service.guardar(p);
			return "Creado";
		}
	   
	   	@PutMapping("/{id}")
		public String putPersona(@PathVariable Long id, @RequestBody Persona p) {
			return service.actualizar(id, p)? "Se actualizo Correctamente!" : "Persona no Encontrada.";
		}
	   	
	   
	   	@DeleteMapping("/{id}")
		public String deletePersona(@PathVariable Long id) {
			if(service.eliminar(id)) {
				return "Se elimino Correctamente!";
			}
			return "No se Encontro Persona";	
		}
	   
			
	  
}
