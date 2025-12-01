import java.util.Date;

public class Ticket {
    private static int contador;
    private int numTicket;
    private String numPc;
    private Tipo tipoIncidencia;
    private String descripcion;
    private Prioridad prioridad;
    private Estado estado;
    private Date fecha;
    private Tecnico tecnico;

    //constructor vacio
    public Ticket(){

    }

    //constructor con parametros
    public Ticket(String numPc, Tipo tipoIncidencia, String descripcion, Prioridad prioridad){
        contador++;
        numTicket = contador;
        this.numPc = numPc;
        this.tipoIncidencia = tipoIncidencia;
        this.descripcion = descripcion;
        estado = Estado.REPORTADO;
        this.prioridad = prioridad;
        fecha = new Date();

        tecnico = null; //guarda al tecnico o tecnicos que atienden el ticket
    }

    //getters
    public int getNumTicket(){
        return numTicket;
    }

    public String getNumPc(){
        return numPc;
    }

    public Tipo getIncidTipo(){
        return tipoIncidencia;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public Prioridad getPrioridad(){
        return prioridad;
    }

    public Estado getEstado(){
        return estado;
    }

    public Date getFecha() {
        return fecha;
    }

    public Tecnico getTecnico(){
        return tecnico;
    }

    //setters
    public void setNumPc(String numPc){
        this.numPc = numPc;
    }

    public void setTipoIncidencia(Tipo tipoIncidencia){
        this.tipoIncidencia = tipoIncidencia;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setPrioridad(Prioridad prioridad){
        this.prioridad = prioridad;
    }

    public void setEstado(Estado estado){
        this.estado = estado;
    }

    public void setTecnico(Tecnico tecnico){
        this.tecnico = tecnico;
    }

    @Override
    public String toString() {
        return "Número de Ticket: " + numTicket + "\n" +
            "PC: " + numPc + "\n" +
            "Tipo de Incidencia: " + tipoIncidencia + "\n" +
            "Descripción: " + descripcion + "\n" +
            "Prioridad: " + prioridad + "\n" +
            "Estado: " + estado + "\n" + 
            "Tecnico: " + tecnico + "\n" +
            "Fecha: " + fecha + "\n";
}
}
