public class Carro extends Vehiculo {
    private Integer numPuertas;
    /* constrcutor */
    public Carro (Integer numPuertas, String marca, String modelo){
        super(marca,modelo);
        this.numPuertas = numPuertas;
    }
    /* get */
    public Integer getnumPuertas(){
        return this.numPuertas;
    }
    /* set */
    public void setnumPuertas( Integer nuevaPuertas){
        this.numPuertas = nuevaPuertas;
    }

    /* metodo */
    public void mostrarCarro(){
        System.out.println("Esta esta información del carro.");
        System.out.println("El numero de puestar es : " + getnumPuertas());
   }
}
