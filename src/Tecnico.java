public class Tecnico {
    private static int contador = 0;
    private String nombre;
    private int tecnicoId;

    //constructor vacio
    public Tecnico(){

    }

    // constructor con parametros 
    public Tecnico(String nombre){
        contador++;
        this.tecnicoId = contador;
        this.nombre = nombre;

    }

    //getters
    public int getTecnicoId(){
        return tecnicoId;
    }

    public String getNombre(){
        return nombre;
    }

    //setters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }


    @Override
    public String toString() {
        return "tecnico: "+ nombre + " ID: " + tecnicoId + "\n";
    }
}
