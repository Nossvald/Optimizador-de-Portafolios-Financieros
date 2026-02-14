public class SolucionGreedy {
    public static Double solucion(Portafolio portafolio, int maxActivos, int nivel){

        for (int i = nivel; i < ListaActivos.getAcciones().size(); i++){
            Activo a = ListaActivos.getAcciones().get(i);

            double porcentajePorSector = portafolio.obtenerAInvertirSector(a.getSector()) / a.getMontoMinimo();
            double porcentajePorTipo = portafolio.obtenerAInvertirTipo(a.getTipo()) / a.getMontoMinimo();
            double porcentajeAccion = Math.min(porcentajePorSector, porcentajePorTipo);

            if (porcentajeAccion > 0){
                ActivoGreedy activoAgregado = new ActivoGreedy(a, porcentajeAccion);
                portafolio.agregarActivo(activoAgregado);
            }

            if (portafolio.cantidadActivos() == maxActivos){
                break;
            }

            if (portafolio.obtenerGastoTotal() >= portafolio.getMontoTotal()){
                break;
            }
        }

        return portafolio.obtenerGananciaRiesgo();
    }
}
