public class Main{

    public static void main(String[] args) {
        
        Transporte[] transporte = new Transporte[2];

        Onibus onibus = new Onibus();
        onibus.tarifabase = 4.79;
        onibus.distancia = 3.85;

        Trem trem = new Trem();
        trem.tarifabase = 7.15;
        trem.distancia = 12.75;

        transporte[0] = onibus;
        transporte[1] = trem;

        for(int i =0; i < transporte.length; i++){
            transporte[i].mostrarinfo();
            System.out.println(" ");
        }
    }
}
