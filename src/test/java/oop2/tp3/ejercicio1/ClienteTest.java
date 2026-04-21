package oop2.tp3.ejercicio1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClienteTest {
    @Test
    public void testCalcularDeudaYPuntos() {
        Libro elTunel = new Libro("El Túnel", Libro.REGULARES);
        Libro narnia = new Libro("Narnia", Libro.INFANTILES);
        Libro nuevo = new Libro("Lanzamiento", Libro.NUEVO_LANZAMIENTO);

        Cliente yo = new Cliente("Javier");
        yo.alquilar(new Alquiler(new CopiaLibro(elTunel), 5)); // 2 + (3 * 1.5) = 6.5. Puntos: 1
        yo.alquilar(new Alquiler(new CopiaLibro(narnia), 4));  // 1.5 + (1 * 1.5) = 3.0. Puntos: 1
        yo.alquilar(new Alquiler(new CopiaLibro(nuevo), 2));   // 2 * 3 = 6.0. Puntos: 2

        Object[] resultado = yo.calcularDeudaYPuntosObtenidos();
        
        assertEquals(15.5, (double) resultado[0], 0.01);
        assertEquals(4, (int) resultado[1]);
    }
}