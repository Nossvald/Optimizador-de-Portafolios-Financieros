import java.util.HashMap;

public class PrefDivTipo extends Preferencia{

    public PrefDivTipo(Double[] porcentajes, Double monto) {
        diversificacion = new HashMap<>();
        double total = 0.0;
        for (Double d : porcentajes) {
            total = total + d;
        }
        if (total > 1){
            throw new IllegalArgumentException("Las preferencias no pueden superar el 100%");
        }
        diversificacion.put("Accion",porcentajes[0] * monto);
        diversificacion.put("Obligacion Negociable",porcentajes[1] * monto);
        diversificacion.put("Bono Soberano",porcentajes[2] * monto);
        diversificacion.put("ETF",porcentajes[3] * monto);
        diversificacion.put("CEDEAR",porcentajes[4] * monto);
        diversificacion.put("Otros", (1 - total) * monto);
    }
}
