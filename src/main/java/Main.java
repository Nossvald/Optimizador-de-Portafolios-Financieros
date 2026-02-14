import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                        //O(1)

        //Son Parametros de Configuración (es decir, ya cargados en memoria)
        AppConfig cfg = new AppConfig();                 //O(1)

        // Se inicializan los menus
        Menu mainMenu = new MainMenu(cfg); //cfg = configuracion
        Menu prefSectorMenu = new PrefDivSectorMenu(cfg);
        Menu prefTipoMenu   = new PrefDivTipoMenu(cfg);

        MenuState state = MenuState.MAIN;
        // Bucle principal de menus
        while (true){
            switch (state){
                case MAIN:         state = mainMenu.run(sc); break;
                case PREFDIVSECTOR: state = prefSectorMenu.run(sc); break;
                case PREFDIVTIPO:  state = prefTipoMenu.run(sc); break;
                case EXIT:          break;
            }
            if (state == MenuState.EXIT) break;
        }

        try {
            //Se obtienen las preferencias de diversificación
            PrefDivSector pds = new PrefDivSector(cfg.prefSector, cfg.monto);       //O(m) = total de sectores
            PrefDivTipo   pdt = new PrefDivTipo(cfg.prefTipo,   cfg.monto);     //O(t) = total de tipos

            System.out.println("\n=== GREEDY ==="); //O(1)
            // Se crea el portafolio y se obtiene la solución greedy
            Portafolio greedy = new Portafolio(cfg.monto, cfg.plazoAnios, pds, pdt);    //O(1)
            SolucionGreedy.solucion(greedy, cfg.maxActivos, 0);                      //O(n) = n activos disponibles
            System.out.println(greedy);                                                 //O(1)

            System.out.println("\n=== BACKTRACKING ===");                               //O(1)
            //Se inicializa la busqueda de soluciones por backtraking
            // N siendo cant de activos en listaActivos, m siendo cant de activos en el portafolio(N y m sale del greedy)
            List<Portafolio> soluciones = SolucionBacktracking.solucion(            //O(n*log(n)(v^2(N+m^2)))
                    cfg.monto,
                    cfg.plazoAnios,
                    cfg.perfil,
                    pds,
                    pdt,
                    cfg.maxActivos,
                    cfg.minActivos,
                    cfg.cantidadSoluciones
            );

            //Si hay soluciones, las muestro
            if (soluciones != null && !soluciones.isEmpty()){                    //O(1)
                for (int i=0; i<soluciones.size(); i++){        //O(k) = k soluciones encontradas
                    if (i==0) System.out.println("--- Solucion Principal ---");     //O(1)
                    else System.out.println("--- Solucion N° " + (i+1) + " ---");   //O(1)
                    System.out.println(soluciones.get(i).toString());               //O(1)
                }
            } else {
                System.out.println("No se encontraron soluciones por Backtracking.");   //O(1)
            }
        } catch (Throwable t){
            System.out.println("[AVISO] Error al ejecutar cálculos: " + t.getClass().getSimpleName() + " - " + (t.getMessage()==null?"":t.getMessage()));   //O(1)
        }

        sc.close();
        System.out.println("\nFin del programa.");//O(1)
    }
}