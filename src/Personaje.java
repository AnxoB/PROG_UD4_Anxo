public abstract class Personaje {
   private String nombre;
   private int vida;
   
   public abstract void atacar(Personaje personaje);

   public void recibirDaño(int daño){
        vida -= daño;
        if(vida < 0) vida = 0;
   }
   public int getVida() {
       return vida;
   }
   public void setVida(int vida) {
       this.vida = vida;
   }
   public String getNombre() {
       return nombre;
   }
   public void setNombre(String nombre) {
       this.nombre = nombre;
   }
}
