public class Monstruo extends Personaje {
    private enum Tipo{
        ogro, troll, espectro
    }
    private Tipo tipo;

    @Override
    public void atacar(Personaje personaje) {
        personaje.setVida(personaje.getVida()-5);
        
    }
}
