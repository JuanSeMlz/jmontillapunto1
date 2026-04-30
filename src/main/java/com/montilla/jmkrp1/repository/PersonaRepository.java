package com.montilla.jmkrp1.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.montilla.jmkrp1.model.Persona;


@Repository
public class PersonaRepository {

	private List<Persona> database = new ArrayList<Persona>();
	
	public PersonaRepository() {
		if (database.isEmpty()) {
			Persona obj = new Persona(Long.parseLong("111"), "Jose", "jos@jos", 17);
			Persona obj1 = new Persona(Long.parseLong("222"), "Maria", "mari@mari", 30);
			Persona obj2 = new Persona(Long.parseLong("333"), "Paula", "pau@pau", 25);
			Persona obj3 = new Persona(Long.parseLong("444"), "Pepe", "pep@pep", 60);
			database.add(obj);
			database.add(obj1);
			database.add(obj2);
			database.add(obj3);
			System.out.println("crea obj");
		}
	}
	
	public List<Persona> findAll(){
		
		return database;
	}
	
	public void save(Persona dto) {
		database.add(dto);
	}
	
	
	public void delete(Long id) {
		
		database.removeIf(p -> p.getId().equals(id));
	}
	
	
}
