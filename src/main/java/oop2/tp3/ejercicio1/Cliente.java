package oop2.tp3.ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private List<Alquiler> alquileres = new ArrayList<>();
    private String name;

    public Cliente(String nombre) {
        this.name = nombre;
    }

    public Object[] calcularDeudaYPuntosObtenidos() {
        double total = alquileres.stream().mapToDouble(Alquiler::calcularMonto).sum();
        int puntos = alquileres.stream().mapToInt(Alquiler::calcularPuntos).sum();
        
        return new Object[]{total, puntos};
    }

    public void alquilar(Alquiler rental) {
        alquileres.add(rental);
    }
}