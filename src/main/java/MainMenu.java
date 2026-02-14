import java.util.Scanner;

public class MainMenu implements Menu {
    private final AppConfig cfg;

    public MainMenu(AppConfig cfg) { this.cfg = cfg; }

    @Override
    public MenuState run(Scanner sc) {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("Monto: " + AppConfig.fmtMoney(cfg.monto) + " | Plazo: " + cfg.plazoAnios + " años");
        System.out.println("Perfil: " + cfg.perfil + " | Min/Max activos: " + cfg.minActivos + "/" + cfg.maxActivos);
        System.out.println("Top soluciones BT: " + cfg.cantidadSoluciones);

        System.out.println("\nPreferencias por SECTOR:");
        String[] sec = {"Salud","Consumo","Tecnologia","Agro","Energia","Finanzas"};
        double s=0; for (int i=0;i<sec.length;i++){ s+=cfg.prefSector[i]; System.out.print("  "+sec[i]+": "+AppConfig.fmtPct(cfg.prefSector[i])); if(i<sec.length-1) System.out.print(" | "); }
        System.out.println("\n  Otros (auto): " + AppConfig.fmtPct(AppConfig.otros(cfg.prefSector)));

        System.out.println("\nPreferencias por TIPO:");
        String[] tipos={"Accion","Obligacion Negociable","Bono Soberano","ETF","CEDEAR"};
        double t=0; for (int i=0;i<tipos.length;i++){ t+=cfg.prefTipo[i]; System.out.print("  "+tipos[i]+": "+AppConfig.fmtPct(cfg.prefTipo[i])); if(i<tipos.length-1) System.out.print(" | "); }
        System.out.println("\n  Otros (auto): " + AppConfig.fmtPct(AppConfig.otros(cfg.prefTipo)));

        System.out.println("\nOpciones:");
        System.out.println("  1) Cambiar monto");
        System.out.println("  2) Cambiar plazo (años)");
        System.out.println("  3) Cambiar perfil (CONSERVADOR/MODERADO/AGRESIVO)");
        System.out.println("  4) Min/Max activos y Top soluciones");
        System.out.println("  5) Definir % por SECTOR");
        System.out.println("  6) Definir % por TIPO");
        System.out.println("  7) Ejecutar cálculos");
        System.out.println("  0) Salir");
        System.out.print("Elegí: ");

        String op = sc.nextLine().trim();
        switch (op){
            case "1": cfg.monto = leerMonto(sc,"Monto total (ej 100000): "); return MenuState.MAIN;
            case "2": cfg.plazoAnios = leerEntero(sc,"Años (ej 3): ",1,Integer.MAX_VALUE); return MenuState.MAIN;
            case "3":
                System.out.print("Perfil (CONSERVADOR/MODERADO/AGRESIVO): ");
                String p = sc.nextLine().trim().toUpperCase();
                try { cfg.perfil = Perfil.valueOf(p); } catch (Exception ignored){ System.out.println("Perfil inválido."); }
                return MenuState.MAIN;
            case "4":
                cfg.minActivos = leerEntero(sc,"Mín. activos: ",1,Integer.MAX_VALUE);
                cfg.maxActivos = leerEntero(sc,"Máx. activos: ",cfg.minActivos,Integer.MAX_VALUE);
                cfg.cantidadSoluciones = leerEntero(sc,"Top soluciones Backtracking: ",1,50);
                return MenuState.MAIN;
            case "5": return MenuState.PREFDIVSECTOR;
            case "6": return MenuState.PREFDIVTIPO;
            case "7": return MenuState.EXIT;
            case "0": return MenuState.EXIT;
            default: System.out.println("Opción inválida."); return MenuState.MAIN;
        }
    }


    private static double leerMonto(Scanner sc, String prompt){
        while(true){
            System.out.print(prompt);
            String s = sc.nextLine().trim().replace(",",".");
            try{ double v = Double.parseDouble(s); if(v>0) return v; }catch(Exception ignored){}
            System.out.println("Número inválido, probá de nuevo.");
        }
    }
    private static int leerEntero(Scanner sc, String prompt, int min, int max){
        while(true){
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try{ int v = Integer.parseInt(s); if(v>=min && v<=max) return v; }catch(Exception ignored){}
            System.out.println("Valor inválido, probá de nuevo.");
        }
    }
}
