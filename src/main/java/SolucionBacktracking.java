import java.util.*;

public class SolucionBacktracking {
    //O(n*log(n)*(v^2*(N+m^2)))
    public static List<Portafolio> solucion(Double monto, int plazoAnios, Perfil perfil, PrefDivSector preferenciaSector, PrefDivTipo preferenciaTipo, int maxActivos, int minActivos, int cantidadSoluciones) {
        PriorityQueue<Nodo> nodosVivos = new PriorityQueue<>((n1, n2) -> {                                      //O(1)
            // Si cotaSuperior es distinta, ordenamos descendente
            if (!Objects.equals(n1.getCotaSuperior(), n2.getCotaSuperior())) {                                              //O(1)
                return Double.compare(n2.getCotaSuperior(), n1.getCotaSuperior());                                          //O(1)
            }
            // Si son iguales, ordenamos ascendente por cotaInferior
            return Double.compare(n1.getCotaInferior(), n2.getCotaInferior());                                              //O(1)
        });

        Double cota = 0.0;                                                                                                  //O(1)
        List<Portafolio> mejoresSoluciones = new ArrayList<>();                                                             //O(1)

        Nodo raiz = new Nodo(                                                                                               //O(N+m^2)
                SolucionGreedy.solucion(new Portafolio(monto, plazoAnios, preferenciaSector, preferenciaTipo),
                maxActivos,
                0),
                0.0,
                new Portafolio(monto, plazoAnios, preferenciaSector, preferenciaTipo),
                0
        );

        nodosVivos.add(raiz);                                                                                               //O(1)

        while (!nodosVivos.isEmpty()){                                                                                      //O(n*log(n)*(v^2*(N+m^2)))
            Nodo v = nodosVivos.poll();                                                                                     //O(log(n))
            if (!poda(v, cota, perfil, maxActivos, monto)){                                                                 //O(1)
                // En este if podamos riesgoTotal > riesgoMaximo,cantidadActivos > maxActivos,gastoTotal > montoTotal,cotaSuperior < cota
                List<Nodo> hijos = generarHijos(v, maxActivos);                                                             //O(v^2*(N+m^2))
                for (Nodo hijo : hijos) {                                                                                   //O(h)
                    if (!poda(hijo, cota, perfil, maxActivos, monto)){                                                      //O(1)
                        if (esHoja(hijo, maxActivos)){                                                                      //O(1)
                            //No quedan activos por ver o si el portafolio esta lleno
                            if (esSolucion(hijo, perfil, minActivos)){                                                      //O(1)
                                // Verificar si es mejor solucion
                                actualizarSoluciones(mejoresSoluciones, hijo.getPortafolio(), cantidadSoluciones);          //O(n*log(n))
                                if (mejoresSoluciones.size() == cantidadSoluciones){                                        //O(1)
                                    // Se actualiza la cota si hay tres soluciones
                                    cota = mejoresSoluciones.getLast().obtenerGananciaRiesgo();                             //O(1)
                                }
                            }
                        }
                        else{
                            nodosVivos.add(hijo);                                                                           //O(log(n))
                        }
                    }
                }
            }
        }

        return mejoresSoluciones;                                                                                           //O(1)
    }
//Siendo n la cantidas de portafolios
    private static void actualizarSoluciones(List<Portafolio> mejoresSoluciones, Portafolio portafolioSolucion, int cantidadSoluciones) {//O(n*log(n))
        // Insertar el nuevo portafolio
        mejoresSoluciones.add(portafolioSolucion);                                                                          //O(1)

        // Ordenar la lista de mejor a peor
        mejoresSoluciones.sort(Comparator.comparingDouble(Portafolio::obtenerGananciaRiesgo).reversed());                   //O(n*log(n))

        // Si hay más de cantidadSoluciones elementos, eliminar el último
        if (mejoresSoluciones.size() > cantidadSoluciones) {                                                                //O(1)
            mejoresSoluciones.removeLast();                                                                                 //O(1)
        }
    }
//a tal que es la cant de activos, pero como suele estar acotado a un numero muy chico se acota a O(1).
    private static boolean poda(Nodo v, Double cota, Perfil perfil, int maxActivos, Double montoTotal){
        if (v.getPortafolio().obtenerPorcentajeRiesgoTotal() > perfil.getRiesgoMaximo()){                                   //O(a)
            return true;                                                                                                    //O(1)
        }
        if (v.getPortafolio().cantidadActivos() > maxActivos){                                                              //O(1)
            return true;                                                                                                    //O(1)
        }
        if (v.getPortafolio().obtenerGastoTotal() > montoTotal){                                                            //O(a)
            return true;                                                                                                    //O(1)
        }
        if (v.getCotaSuperior() < cota){                                                                                    //O(1)
            return true;                                                                                                    //O(1)
        }
        return false;                                                                                                       //O(1)
    }

    private static boolean esHoja(Nodo v, int maxActivos){                                                              //O(1)
        return v.getNivel() == ListaActivos.getAcciones().size() || v.getPortafolio().cantidadActivos() == maxActivos;      //O(1)
    }

    private static boolean esSolucion(Nodo v, Perfil perfil, int minActivos){                                           //O(1)
        if (v.getPortafolio().obtenerGananciaPorcentualTotal() >= perfil.getGananciaMinima()){                              //O(1)
            if (v.getPortafolio().cantidadActivos() >= minActivos){                                                         //O(1)
                if (v.getPortafolio().cumpleDiversificacion(0.05)){                                                 //O(1)(en realidad seria O(k)con k siendo el numero de categorias pero al ser un numero fijo es O(1))
                    return true;                                                                                            //O(1)
                }
            }
        }
        return false;                                                                                                       //O(1)
    }

    private static List<Nodo> generarHijos(Nodo v, int maxActivos){                                                     //O(v^2*(N+m^2)+(N+m^2))=O(v^2*(N+m^2))
        // Lista de Nodos a generar
        List<Nodo> hijos = new ArrayList<>();                                                                               //O(1)

        // Activo actual
        Activo a = ListaActivos.getAcciones().get(v.getNivel());                                                            //O(1)

        // Calcular la cantidad de veces que el activo puede entrar en el portafolio
        int catidadPorSector = (int) (v.getPortafolio().obtenerAInvertirSector(a.getSector()) / a.getMontoMinimo());        //O(1)
        int cantidadPorTipo = (int) (v.getPortafolio().obtenerAInvertirTipo(a.getTipo()) / a.getMontoMinimo());             //O(1)
        int veces = Math.min(catidadPorSector, cantidadPorTipo);                                                            //O(1)
        //int veces = (int) (montoTotal / a.getMontoMinimo());

        // Generar hijos con una cantidad incremental de veces el activo actual
        for (int i = 1; i <= veces; i++){                                                                                   //O(v^2*(N+m^2))
            Portafolio nuevoPortafolio = new Portafolio(v.getPortafolio());                                                 //O(a) acotado a O(1)
            for (int j = 1; j <= i; j++){                                                                                   //O(v*(N+m^2))
                nuevoPortafolio.agregarActivo(a);                                                                           //O(1)
            }
            Nodo nuevo = new Nodo(
                    nuevoPortafolio.obtenerGananciaRiesgo() +                                                   //O(a) acotado a O(1)
                    SolucionGreedy.solucion(new Portafolio(                                                                //O(N+m^2)
                            v.getPortafolio().getMontoTotal(),
                            v.getPortafolio().getPlazoAnios(),
                            v.getPortafolio().getPrefDivSector(),
                            v.getPortafolio().getPrefDivTipo()),
                            maxActivos - nuevoPortafolio.cantidadActivos(),
                            v.getNivel() + 1
                    ),
                    nuevoPortafolio.obtenerGananciaRiesgo(),
                    nuevoPortafolio,
                    v.getNivel() + 1
            );
            hijos.add(nuevo);                                                                                               //O(1)
        }

        // Añade el hijo sin el activo
        Portafolio nuevoPortafolio = new Portafolio(v.getPortafolio());
        Nodo nodoSin = new Nodo(
                nuevoPortafolio.obtenerGananciaRiesgo() +
                SolucionGreedy.solucion(new Portafolio(                                                                     //O(N+m^2)
                                v.getPortafolio().getMontoTotal(),
                                v.getPortafolio().getPlazoAnios(),
                                v.getPortafolio().getPrefDivSector(),
                                v.getPortafolio().getPrefDivTipo()),
                        maxActivos - nuevoPortafolio.cantidadActivos(),
                        v.getNivel() + 1
                ),
                v.getCotaInferior(),
                new Portafolio(v.getPortafolio()),
                v.getNivel() + 1
        );
        hijos.add(nodoSin);
        return hijos;
    }
}
