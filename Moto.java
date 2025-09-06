public class Moto extends Vehiculo {
    private Integer cilindraje;
    /* constrcutor */
    public Moto (Integer cilindraje, String marca, String modelo){
        super(marca,modelo);
        this.cilindraje = cilindraje;
    }
    /* get */
    public Integer getcilindraje(){
        return this.cilindraje;
    }
    /* set */
    public void setcilindraje( Integer nuevocilindraje){
        this.cilindraje = nuevocilindraje;
    }

    /* metodo */
    public void mostrarMoto(){
        System.out.println("Esta esta información de la moto.");
        System.out.println("El cilindraje de la moto es : " + getcilindraje() + "cc.");
   }

}
