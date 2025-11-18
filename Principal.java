public class Principal {

    public static void main(String[] args) {
        Perro miPerro =new Perro();
        miPerro.ladrar();
        miPerro.producirLeche();
        miPerro.dormir();

        Pato miPato=new Pato();
        miPato.moverLaColaComoPato();
        miPato.ponerHuevos();
        miPato.dormir();

        System.out.println();

        Ornitorrinco perry = new Ornitorrinco();
        perry.buscarComida();
        perry.producirLeche();
        perry.dormir();
        perry.guardarCrias();
        perry.controlarPlagas();
        perry.ponerHuevosComoMarsupial();

        Marsupial.metodoGlobal();
    }
}