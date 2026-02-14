public class ActivoGreedy extends Activo {
    private final Double porcentaje;

    public ActivoGreedy(Activo activo, Double porcentaje){
        super(activo);
        this.porcentaje = porcentaje;
    }

    @Override
    public double getRiesgo() {
        return super.getRiesgo() * porcentaje;
    }

    @Override
    public double getMontoMinimo() {
        return super.getMontoMinimo() * porcentaje;
    }

    @Override
    public String toString() {
        return "Accion{" +
                "ticker='" + super.getTicker() + '\'' +
                ", retornoEsperado=" + super.getRetornoEsperado() +
                ", riesgo=" + super.getRiesgo() +
                ", montoMinimo=" + super.getMontoMinimo() +
                ", tipo='" + super.getTipo() + '\'' +
                ", sector='" + super.getSector() + '\'' +
                ", historial=" + super.getHistorial() +
                ", porcentaje=" + porcentaje +
                '}';
    }
}
