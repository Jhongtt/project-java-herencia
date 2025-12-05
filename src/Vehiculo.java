public class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int velocidadMaxima;

    public Vehiculo(String marca, String modelo, int velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void encender() {
        System.out.println("El vehículo está encendiendo...");
    }

    public void mostrarInfo() {
        System.out.println("Vehículo: " + marca + " " + modelo +
                " - Velocidad Máxima: " + velocidadMaxima + " km/h");
    }
}
