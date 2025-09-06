public class Vehiculo {
    private String marca;
    private String modelo;
    /* contructor */
    public Vehiculo (String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }
    /* gets */
    public String getMarca(){
        return this.marca;
    }
    public String getModelo(){
        return this.modelo;
    }
    /* metodos */
    public void mostrarinfo(){
        System.out.println("Esta es la información del Vehiculo.");
        System.out.println("La marca del vehiculo es " + "(" + getMarca()+ ")" + " y el modelo es " + getModelo() + ".");
    }

}

