import java.util.ArrayList;

public class Historial {
    private ArrayList<Ticket> historial;

    Historial(){
        historial = new ArrayList<Ticket>(); //aqui se guardaran los tickets reportados
    }

    //get
    public ArrayList<Ticket> getHistorial() {
        return historial;
    }

    //set asigna nuevos tickets al historial
    public void setHistorial(Ticket ticket) {
        historial.add(ticket);
    }

}
