import java.util.*;

public class Portafolio implements Comparator<Portafolio> {
    private List<Activo> listaActivos = new ArrayList<>();
    private final Double montoTotal;
    private final int plazoAnios;
    private final PrefDivSector prefDivSector;
    private final PrefDivTipo prefDivTipo;
    private Map<String, Double> invertidoTipo = new HashMap<>();
    private Map<String, Double> invertidoSector = new HashMap<>();

    public Portafolio(Double montoTotal, int plazoAnios, PrefDivSector prefDivSector, PrefDivTipo prefDivTipo) {
        this.montoTotal = montoTotal;
        this.plazoAnios = plazoAnios;
        this.prefDivSector = prefDivSector;
        this.prefDivTipo = prefDivTipo;
    }

    public Portafolio(Portafolio otro) {
        this.montoTotal = otro.montoTotal;
        this.plazoAnios = otro.plazoAnios;
        this.prefDivSector = otro.prefDivSector;
        this.prefDivTipo = otro.prefDivTipo;
        this.listaActivos = new ArrayList<>(otro.listaActivos);
        this.invertidoSector = new HashMap<>(otro.invertidoSector);
        this.invertidoTipo = new HashMap<>(otro.invertidoTipo);
    }

    public void agregarActivo(Activo activo){
        listaActivos.add(activo);
        double monto = activo.getMontoMinimo();

        // Actualizar inversión por SECTOR
        String sector = prefDivSector.obtenerMonto(activo.getSector()) != 0 ? activo.getSector()  : "Otros";
        invertidoSector.put(sector, invertidoSector.getOrDefault(sector, 0.0) + monto);

        // Actualizar inversión por TIPO
        String tipo = prefDivTipo.obtenerMonto(activo.getTipo()) != 0 ? activo.getTipo()  : "Otros";
        invertidoTipo.put(tipo, invertidoTipo.getOrDefault(tipo, 0.0) + monto);
    }

    public Double obtenerPorcentajeRiesgoTotal(){
        double total = 0.0;
        for (Activo activo : listaActivos) {
            total += (activo.getRiesgo() / 100) * (activo.getMontoMinimo() / montoTotal);
        }
        return total * 100 + this.obtenerRiesgoCorrelacionadoTotal();
    }

    private Double obtenerRiesgoCorrelacionadoTotal(){
        double total = 0.0;
        for (int i = 0; i < listaActivos.size() - 1; i++) {
            for(int j = i + 1; j < listaActivos.size(); j++) {
                total += (listaActivos.get(i).getRiesgo() / 100) * (listaActivos.get(j).getRiesgo() / 100) * MatrizCorrelaciones.obtenerCorrelacion(listaActivos.get(i).getTicker(), listaActivos.get(j).getTicker());
            }
        }
        return total * 100;
    }

    public Double obtenerGananciaPorcentualTotal(){
        double total = 0.0;
        for (Activo activo : listaActivos) {
            total += (activo.getRetornoEsperado() / 100) * (activo.getMontoMinimo() / montoTotal);
        }
        return componer(total) * 100;
    }

    private Double componer(Double gananciaPorcentualAnual){
        double total = 1.0;
        for (int i = 0; i < plazoAnios; i++) {
            total = total * (1 + gananciaPorcentualAnual);
        }
        return total - 1;
    }

    public Double obtenerGananciaRiesgo(){
        return obtenerGananciaPorcentualTotal()/ obtenerPorcentajeRiesgoTotal();
    }

    public Double obtenerGastoTotal(){
        double total = 0.0;
        for (Activo activo : listaActivos) {
            total += activo.getMontoMinimo();
        }
        return total;
    }

    public Double obtenerAInvertirSector(String sector){
        if (prefDivSector.obtenerMonto(sector) != 0){
            return prefDivSector.obtenerMonto(sector) - invertidoSector.getOrDefault(sector,0.0);
        }
        else{
            return prefDivSector.obtenerMonto("Otros") - invertidoSector.getOrDefault("Otros", 0.0);
        }
    }

    public Double obtenerAInvertirTipo(String tipo){
        if (prefDivTipo.obtenerMonto(tipo) != 0){
            return prefDivTipo.obtenerMonto(tipo) - invertidoTipo.getOrDefault(tipo, 0.0);
        }
        else{
            return prefDivTipo.obtenerMonto("Otros") - invertidoTipo.getOrDefault("Otros", 0.0);
        }
    }

    public boolean cumpleDiversificacion(Double margen) {
        boolean respuesta = true;
        for(Map.Entry<String, Double> entry : prefDivSector.diversificacion.entrySet()){
            if (entry.getValue() > 0 && respuesta){
                respuesta = respuesta && (Math.abs(obtenerAInvertirSector(entry.getKey())) < entry.getValue() * margen);
            }
        }
        for(Map.Entry<String, Double> entry : prefDivTipo.diversificacion.entrySet()){
            if (entry.getValue() > 0 && respuesta){
                respuesta = respuesta && (Math.abs(obtenerAInvertirTipo(entry.getKey())) < entry.getValue() * margen);
            }
        }
        return respuesta;
    }

    public int cantidadActivos(){ return listaActivos.size(); }

    public  Double getMontoTotal() {
        return montoTotal;
    }

    public int  getPlazoAnios() {
        return plazoAnios;
    }

    public PrefDivTipo getPrefDivTipo() {
        return prefDivTipo;
    }

    public PrefDivSector getPrefDivSector() {
        return prefDivSector;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Portafolio:\n");
        if (listaActivos.isEmpty()) {
            sb.append("  (sin acciones)\n");
        } else {
            for (Activo activo : listaActivos) {
                sb.append(" - ").append(activo.toString()).append("\n");
            }
        }
        sb.append("Gasto: ").append(obtenerGastoTotal()).append("\n");
        sb.append("Retorno Esperado: ").append(String.format("%.2f", obtenerGananciaPorcentualTotal())).append("%\n");
        sb.append("Riesgo: ").append(String.format("%.2f", obtenerPorcentajeRiesgoTotal())).append("%\n");
        sb.append("Factor Ganancia/Riesgo: ").append(String.format("%.2f", obtenerGananciaRiesgo())).append("\n");
        return sb.toString();
    }

    @Override
    public int compare(Portafolio p1, Portafolio p2) {
        Double relacionRiesgo1 = p1.obtenerGananciaRiesgo();
        Double relacionRiesgo2 = p2.obtenerGananciaRiesgo();
        return Double.compare(relacionRiesgo1, relacionRiesgo2);
    }
}
