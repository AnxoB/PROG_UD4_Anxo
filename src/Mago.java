public class Mago extends Personaje {
    private int nivelMagia;
    public enum HechizoFavorito {
        adivinacion, necromancia, piromancia, invocacion
    }
    private HechizoFavorito hechizoFavorito;

    
    public HechizoFavorito getHechizoFavorito() {
        return hechizoFavorito;
    }

    public void setHechizoFavorito(HechizoFavorito hechizoFavorito) {
        this.hechizoFavorito = hechizoFavorito;
    }

    @Override
    public void atacar(Personaje personaje) {
        personaje.setVida(personaje.getVida()-nivelMagia);
    }
}
