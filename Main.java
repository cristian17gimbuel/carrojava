
public class Main {
    public static void main(String[] args) {
        Moto miMoto = new Moto(150, "AKT", "2025");
        Carro miCarro = new Carro(4, "BMW", "2022");
        miMoto.mostrarinfo();
        miMoto.mostrarMoto();
        miCarro.mostrarCarro();
        miCarro.mostrarinfo();
    }
}
