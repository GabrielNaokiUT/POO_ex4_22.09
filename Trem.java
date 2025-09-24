class Trem extends Transporte{

    public Trem(){
    }

    @Override
    public double calcularTarifa(){
        return tarifabase + distancia * 0.8;
    }
    public void mostrarinfo(){
        System.out.printf("Tarifa do trem: R$ %.2f", calcularTarifa());
    }
} 
