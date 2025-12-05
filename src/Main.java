public class Main {
    public static void main(String[] args) {
        Vehiculo carro = new Carro("Toyota", "Corolla", 180, 4);
        Vehiculo moto = new Moto("Yamaha", "MT-09", 240, false);

        carro.encender();
        carro.mostrarInfo();

        System.out.println();

        moto.encender();
        moto.mostrarInfo();
    }
}
