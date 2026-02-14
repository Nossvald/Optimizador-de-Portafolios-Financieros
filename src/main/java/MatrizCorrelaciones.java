import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class MatrizCorrelaciones {

    private static double[][] matrizCorrelaciones;
    private static final HashMap<String, Integer> posicionActivo = new HashMap<>();

    static {
        obtenerMatrizCorrelaciones();
    }

    private MatrizCorrelaciones() {}

    private static void obtenerMatrizCorrelaciones() {
        final String rutaCSV = "src/main/resources/correlaciones_60.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV))) {
            String cabecera = br.readLine();
            String[] activos = cabecera.split(",");
            int n = activos.length - 1;

            matrizCorrelaciones = new double[n][n];

            for (int i = 1; i < activos.length; i++) {
                posicionActivo.put(activos[i].trim(), i - 1);
            }

            String linea;
            int fila = 0;
            while ((linea = br.readLine()) != null && fila < n) {
                String[] datos = linea.split(",");
                for (int col = 1; col < datos.length; col++) {
                    matrizCorrelaciones[fila][col - 1] = Double.parseDouble(datos[col].trim());
                }
                fila++;
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo CSV: " + e.getMessage(), e);
        }
    }

    public static double obtenerCorrelacion(String activo1, String activo2) {
        Integer pos1 = posicionActivo.get(activo1);
        Integer pos2 = posicionActivo.get(activo2);

        if (pos1 == null || pos2 == null) {
            throw new IllegalArgumentException("Activo no encontrado: " + activo1 + ", " + activo2);
        }
        return matrizCorrelaciones[pos1][pos2];
    }
}
