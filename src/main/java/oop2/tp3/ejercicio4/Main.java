package oop2.tp3.ejercicio4;

import org.jdbi.v3.core.Jdbi;

public class Main {
    public static void main(String[] args) {
        Jdbi jdbi = Jdbi.create("jdbc:hsqldb:mem;create=true");
        new SetUpDatabase(jdbi).setUp();

        var repo = new PersonaRepository(jdbi);
        
        // Al devolver lista vacia en vez de null, el for funciona aunque no haya resultados
        for (Persona persona : repo.buscarPorNombre("Vla")) {
            System.out.println(persona.nombre() + " " + persona.apellido());
        }

        // Usamos Optional para ejecutar codigo solo si existe
        repo.buscarId(1L).ifPresent(persona -> 
            System.out.println(persona.nombre() + " " + persona.apellido())
        );
    }
}