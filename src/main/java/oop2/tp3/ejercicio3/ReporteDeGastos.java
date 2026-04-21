package oop2.tp3.ejercicio3;

import java.time.LocalDate;
import java.util.List;

enum TipoDeGasto { CENA, DESAYUNO, ALQUILER_AUTO }

class Gasto {
    TipoDeGasto tipoGasto;
    int monto;
    
    public String getNombre() {
        return switch (tipoGasto) {
            case CENA -> "Cena";
            case DESAYUNO -> "Desayuno";
            case ALQUILER_AUTO -> "Alquiler de Autos";
        };
    }
    
    public boolean esComida() {
        return tipoGasto == TipoDeGasto.CENA || tipoGasto == TipoDeGasto.DESAYUNO;
    }
    
    public boolean exceso() {
        return (tipoGasto == TipoDeGasto.CENA && monto > 5000) || 
               (tipoGasto == TipoDeGasto.DESAYUNO && monto > 1000);
    }
}

public class ReporteDeGastos {
    
    public String generar(List<Gasto> gastos) {
        StringBuilder reporte = new StringBuilder();
        int total = 0;
        int gastosDeComida = 0;

        reporte.append("Expenses ").append(LocalDate.now()).append("\n");

        for (Gasto gasto : gastos) {
            if (gasto.esComida()) {
                gastosDeComida += gasto.monto;
            }

            String marcaExceso = gasto.exceso() ? "X" : " ";
            reporte.append(gasto.getNombre()).append("\t")
                   .append(gasto.monto).append("\t")
                   .append(marcaExceso).append("\n");

            total += gasto.monto;
        }

        reporte.append("Gastos de comida: ").append(gastosDeComida).append("\n");
        reporte.append("Total de gastos: ").append(total).append("\n");
        
        return reporte.toString();
    }
}