package oop2.tp3.ejercicio5;

import java.util.List;

public class Calculador {

    private CalculadorEvento obtenerCalculadorPorTipo(String tipo) {
        return switch (tipo) {
            case "Drama" -> new CalculadorDrama();
            case "Comedia" -> new CalculadorComedia();
            case "Dram" -> new CalculadorDrama();
            default -> throw new RuntimeException("Tipo de evento no conocido");
        };
    }

    public String reporte(Factura factura, List<Evento> eventos) {
        float totalAmount = 0;
        float creditos = 0;
        StringBuilder result = new StringBuilder("Facturación para " + factura.nombreCliente() + System.lineSeparator());

        for (var actuacion : factura.actuaciones()) {
            var evento = eventos.stream()
                    .filter(e -> e.nombreEvento().equals(actuacion.nombreEvento()))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

            CalculadorEvento calculadorEstrategia = obtenerCalculadorPorTipo(evento.tipo());
            
            float monto = calculadorEstrategia.calcularMonto(actuacion.numberoEspectadores());
            creditos += calculadorEstrategia.calcularCreditos(actuacion.numberoEspectadores());
            totalAmount += monto;

            result.append(actuacion.nombreEvento()).append(": ").append(monto)
                  .append(". Asientos: ").append(actuacion.numberoEspectadores())
                  .append(System.lineSeparator());
        }

        result.append("Monto ganado: ").append(totalAmount).append(System.lineSeparator());
        result.append("Créditos ganados: ").append(creditos).append(System.lineSeparator());

        return result.toString();
    }
}