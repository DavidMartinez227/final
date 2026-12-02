package modelo;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee el archivo plano de predios.
 * La dirección puede contener comas, por eso se toma el NPN y el municipio
 * del inicio de la línea y la ficha del final; lo que queda en medio es la dirección.
 */
public class LectorPredios {

    private static final String SEPARADOR = ",";
    private static final String FICHA_VACIA = "0";

    public List<Predio> leer(Path ruta) throws IOException {
        List<Predio> predios = new ArrayList<>();
        try (BufferedReader lector = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            lector.readLine(); // encabezado
            String linea;
            while ((linea = lector.readLine()) != null) {
                Predio predio = convertir(linea);
                if (predio != null) {
                    predios.add(predio);
                }
            }
        }
        return predios;
    }

    private Predio convertir(String linea) {
        int primeraComa = linea.indexOf(SEPARADOR);
        int ultimaComa = linea.lastIndexOf(SEPARADOR);
        if (primeraComa < 0 || ultimaComa <= primeraComa) {
            return null;
        }
        String npn = linea.substring(0, primeraComa).trim();
        String centro = linea.substring(primeraComa + 1, ultimaComa);
        String ficha = linea.substring(ultimaComa + 1).trim();

        int comaMunicipio = centro.indexOf(SEPARADOR);
        if (comaMunicipio < 0) {
            return null;
        }
        String municipio = centro.substring(0, comaMunicipio).trim();
        String direccion = centro.substring(comaMunicipio + 1).trim();

        return new Predio(npn, municipio, direccion, ficha.isEmpty() ? FICHA_VACIA : ficha);
    }
}
