import java.util.HashMap;

public class PrefDivSector extends Preferencia{

    public PrefDivSector(Double[] porcentajes, Double monto) {
        diversificacion = new HashMap<>();
        double total = 0.0;
        for (Double d : porcentajes) {
            total = total + d;
        }
        if (total > 1){
            throw new IllegalArgumentException("Las preferencias no pueden superar el 100%");
        }
        diversificacion.put("Salud",porcentajes[0] * monto);
        diversificacion.put("Consumo",porcentajes[1] * monto);
        diversificacion.put("Tecnologia",porcentajes[2] * monto);
        diversificacion.put("Agro",porcentajes[3] * monto);
        diversificacion.put("Energia",porcentajes[4] * monto);
        diversificacion.put("Finanzas",porcentajes[5] * monto);
        diversificacion.put("Otros", (1 - total) * monto);
    }
}
