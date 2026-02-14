import java.util.List;

public class Activo {
    
    private final String ticker;
    private final double retornoEsperado;
    private final double riesgo;
    private final double montoMinimo;
    private final String tipo;
    private final String sector;
    private final List<Double> historial;
    
    public Activo(String ticker, double retornoEsperado, double riesgo, double montoMinimo, String tipo, String sector, List<Double> historial) {
        this.ticker = ticker;
        this.retornoEsperado = retornoEsperado;
        this.riesgo = riesgo;
        this.montoMinimo = montoMinimo;
        this.tipo = tipo;
        this.sector = sector;
        this.historial = historial;
    }

    public Activo(Activo activo) {
        this.ticker = activo.getTicker();
        this.retornoEsperado = activo.getRetornoEsperado();
        this.riesgo = activo.getRiesgo();
        this.montoMinimo = activo.getMontoMinimo();
        this.tipo = activo.getTipo();
        this.sector = activo.getSector();
        this.historial = activo.getHistorial();
    }

    public Double getPromedioHistorial(){
        Double suma = 0.0;
        for (Double g : this.historial) {
            suma += g;
        }
        return suma / this.historial.size();
    }

    public String getTicker() {
        return ticker;
    }

    public double getRetornoEsperado() {
        return retornoEsperado;
    }

    public double getRiesgo() {
        return riesgo;
    }

    public double getMontoMinimo() {
        return montoMinimo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getSector() {
        return sector;
    }

    public List<Double> getHistorial() {
        return historial;
    }

    @Override
    public String toString() {
        return "Accion{" +
                "ticker='" + ticker + '\'' +
                ", retornoEsperado=" + retornoEsperado +
                ", riesgo=" + riesgo +
                ", montoMinimo=" + montoMinimo +
                ", tipo='" + tipo + '\'' +
                ", sector='" + sector + '\'' +
                ", historial=" + historial +
                '}';
    }
}