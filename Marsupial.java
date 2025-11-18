public interface Marsupial extends InterfaceGeneral {
    
    public void guardarCrias(); 

    public void ponerHuevosComoMarsupial();

    default void controlarPlagas() {
        System.out.println("Controla las plagas como marsupial");
    }

    static void metodoGlobal() {
        System.out.println("Este es el metodo global");
    }
}
