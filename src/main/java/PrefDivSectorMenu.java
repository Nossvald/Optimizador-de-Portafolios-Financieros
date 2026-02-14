import java.util.Scanner;

public class PrefDivSectorMenu implements Menu {
    private final AppConfig cfg;
    public PrefDivSectorMenu(AppConfig cfg){ this.cfg = cfg; }

    @Override
    public MenuState run(Scanner sc) {
        System.out.println("\n=== Preferencias por SECTOR ===");
        System.out.println("Ingresá porcentajes 0–100. 'Otros' se calcula solo.");
        String[] labels = {"Salud","Consumo","Tecnologia","Agro","Energia","Finanzas"};
        Double[] pct = new Double[labels.length];
        double suma = 0.0;

        for (int i=0;i<labels.length;i++){
            while(true){
                System.out.print(labels[i] + " (%): ");
                String s = sc.nextLine().trim().replace(",",".");
                try{
                    double v = Double.parseDouble(s);
                    if (v<0 || v>100){ System.out.println("Debe estar entre 0 y 100."); continue; }
                    if (suma + v > 100.0){ System.out.println("La suma superaría 100% ("+String.format("%.2f",suma+v)+"%)."); continue; }
                    pct[i] = v; suma += v; break;
                }catch (NumberFormatException e){ System.out.println("Número inválido."); }
            }
        }

        for(int i=0;i<pct.length;i++) pct[i] = (pct[i]==null?0.0:pct[i]/100.0);
        cfg.prefSector = pct;
        System.out.println("Guardado. Otros = " + String.format("%.2f%%",(AppConfig.otros(cfg.prefSector)*100)));
        return MenuState.MAIN;
    }
}
