public class Bosque {
    String nombre;
    int nivelPeligro;
    Monstruo monstruoJefe;

    public void mostrarJefe(){
        System.out.println("El nombre del monstruo es" + monstruoJefe.getNombre() + "y su vida" + monstruoJefe.getVida());
    }

    public void cambiarJefe(Monstruo nuevoMonstruoJefe){
        this.monstruoJefe=nuevoMonstruoJefe;
    }
    
}
