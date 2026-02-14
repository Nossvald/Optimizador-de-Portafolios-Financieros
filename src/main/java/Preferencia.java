import java.util.Map;

public class Preferencia {
    public Map<String, Double> diversificacion;

    public Double obtenerMonto(String sector) {
        return diversificacion.get(sector);
    }
}
