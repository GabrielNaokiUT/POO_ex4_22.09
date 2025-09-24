public class Transporte{
    double tarifabase;
    double distancia;

    public double calcularTarifa(){
        return tarifabase;
    }
    public void mostrarinfo(){
        System.out.printf("Tarifa do transporte: R$ %.2f", calcularTarifa());
    }
}
