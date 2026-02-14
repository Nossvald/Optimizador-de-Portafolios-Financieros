public class Nodo {
    private final Double cotaSuperior;
    private final Double cotaInferior;
    private final Portafolio portafolio;
    private final int nivel;

    public Nodo(Double cotaSuperior, Double cotaInferior, Portafolio portafolio, int nivel) {
        this.cotaSuperior = cotaSuperior;
        this.cotaInferior = cotaInferior;
        this.portafolio = portafolio;
        this.nivel = nivel;
    }

    public Double getCotaSuperior() {
        return cotaSuperior;
    }

    public Double getCotaInferior() {
        return cotaInferior;
    }

    public Portafolio getPortafolio() {
        return portafolio;
    }

    public int getNivel() {
        return nivel;
    }
}
