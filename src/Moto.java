public class Moto extends Vehiculo {
    private boolean tieneSidecar;

    public Moto(String marca, String modelo, int velocidadMaxima, boolean tieneSidecar) {
        super(marca, modelo, velocidadMaxima);
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void encender() {
        System.out.println("La moto está encendiendo con botón de arranque...");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Sidecar: " + (tieneSidecar ? "Sí" : "No"));
    }
}
