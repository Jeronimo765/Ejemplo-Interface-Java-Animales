public class Ornitorrinco extends Mamifero implements Marsupial{
    
    public void buscarComida() {
        System.out.println("El ornitorrinco busca comida");
    }

    @Override
    public void guardarCrias() {
        System.out.println("Guardar Crias en el bolsillo del torso");
    }

    @Override
    public void ponerHuevosComoMarsupial() {
        System.out.println("Poner Huevos como Marsupial");
    }

    @Override
    public void metodoAbstractoParaPerry() {
        
    }
}
