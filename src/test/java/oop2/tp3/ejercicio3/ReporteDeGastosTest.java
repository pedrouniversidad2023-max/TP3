package oop2.tp3.ejercicio3;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReporteDeGastosTest {
    @Test
    public void testImprimirReporte() {
        Gasto g1 = new Gasto();
        g1.tipoGasto = TipoDeGasto.DESAYUNO;
        g1.monto = 1500; // Supera limite, deberia tener X
        
        ReporteDeGastos reporte = new ReporteDeGastos();
        String resultado = reporte.generar(List.of(g1));
        
        assertTrue(resultado.contains("Expenses " + LocalDate.now()));
        assertTrue(resultado.contains("Desayuno\t1500\tX"));
        assertTrue(resultado.contains("Total de gastos: 1500"));
    }
}