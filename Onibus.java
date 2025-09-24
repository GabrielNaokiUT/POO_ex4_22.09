class Onibus extends Transporte{

    public Onibus(){
    }

    @Override
    public double calcularTarifa(){
        return tarifabase + distancia * 0.5;
    }
    public void mostrarinfo(){
        System.out.printf("Tarifa do ônibus: R$ %.2f", calcularTarifa());
    }
} 
 
