package oop2.tp3.ejercicio2;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Recaudacion {

    public static List<Map<String, String>> where(Map<String, String> options) throws IOException {
        List<Map<String, String>> output = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(new FileReader("src/main/resources/data.csv"))) {
            String[] row;
            boolean isFirstRow = true;
            
            while ((row = reader.readNext()) != null) {
                if (isFirstRow) {
                    isFirstRow = false; // Saltamos los encabezados
                    continue;
                }
                Map<String, String> mapped = new HashMap<>();
                mapped.put("permalink", row[0]);
                mapped.put("company_name", row[1]);
                mapped.put("number_employees", row[2]);
                mapped.put("category", row[3]);
                mapped.put("city", row[4]);
                mapped.put("state", row[5]);
                mapped.put("funded_date", row[6]);
                mapped.put("raised_amount", row[7]);
                mapped.put("raised_currency", row[8]);
                mapped.put("round", row[9]);
                output.add(mapped);
            }
        }

        // Filtramos de forma generica: para cada opcion, nos quedamos solo con las filas que correspondan entre si
        return output.stream()
                .filter(row -> options.entrySet().stream()
                        .allMatch(option -> row.get(option.getKey()).equals(option.getValue())))
                .collect(Collectors.toList());
    }
}