import java.io.*;
import java.util.*;

public class ListaActivos {
    private final static List<Activo> activos = new ArrayList<>();

    static {
        obtenerListadoAcciones();
        activos.sort(Comparator.comparingDouble(
                (Activo a) -> a.getRetornoEsperado() / a.getRiesgo()
        ).reversed());
    }

    private static void obtenerListadoAcciones() {
        final String rutaCSV = "src/main/resources/activos_financieros_60.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV))) {
            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {
                
                String[] datos = linea.split(",");

                if (datos.length >= 11) {
                    String ticker = datos[0].trim();
                    double retorno = Double.parseDouble(datos[1].trim());
                    double riesgo = Double.parseDouble(datos[2].trim());
                    double montoMinimo = Double.parseDouble(datos[3].trim());
                    String tipo = datos[4].trim();
                    String sector = datos[5].trim();

                    List<Double> historial = new ArrayList<>();
                    for (int i = 6; i < 11; i++) {
                        historial.add(Double.valueOf(datos[i].trim()));
                    }

                    Activo activo = new Activo(ticker, retorno, riesgo, montoMinimo, tipo, sector, historial);
                    activos.add(activo);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

    }

    public static List<Activo> getAcciones() {
        return activos;
    }
}