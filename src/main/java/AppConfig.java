public class AppConfig {
    public Double monto = 100000.0;
    public int plazoAnios = 2;
    public int cantidadSoluciones = 3;
    public int minActivos = 1;
    public int maxActivos = 10;
    public Perfil perfil = Perfil.MODERADO;

    // Prefs: SECTOR (6) y TIPO (5). Se guardan como fracción (0..1)
    public Double[] prefSector = new Double[]{0.0,0.0,0.0,0.0,0.0,0.0};
    public Double[] prefTipo   = new Double[]{0.0,0.0,0.0,0.0,0.0};

    public static double otros(Double[] fracs){
        double s=0; for(Double d: fracs) s+= (d==null?0.0:d);
        return 1.0 - s;
    }
    public static String fmtPct(double f){ return String.format("%.2f%%", f*100.0); }
    public static String fmtMoney(double v){ return String.format("$%,.2f", v); }
}
