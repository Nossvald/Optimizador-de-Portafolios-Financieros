public enum Perfil {
    CONSERVADOR(20.0, 10.0),
    MODERADAMENTECONSERVADOR(30.0, 12.0),
    MODERADO(40.0, 14.0),
    MODERADAMENTEAGRESIVO(50.0, 16.0),
    AGRESIVO(60.0, 18.0);

    private final Double riesgoMaximo;
    private final Double gananciaMinima;

    Perfil(Double riesgoMaximo, Double gananciaMinima) {
        this.riesgoMaximo = riesgoMaximo;
        this.gananciaMinima = gananciaMinima;
    }

    public Double getRiesgoMaximo() {
        return riesgoMaximo;
    }

    public Double getGananciaMinima() {
        return gananciaMinima;
    }
}
