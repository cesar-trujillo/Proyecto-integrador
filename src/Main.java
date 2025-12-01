import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        
        Scanner scanner = new Scanner(System.in);
        int opcionPrincipal;
        Scanner submenus = new Scanner(System.in);

        Tecnico tecnico1 = new Tecnico("juan");
        Tecnico tecnico2 = new Tecnico("pedro");
        Tecnico tecnico3 = new Tecnico("maria");

        Ticket ticket = new Ticket();
        Historial historial = new Historial();
        do{
            System.out.println("Elija la opcion que desea ejecutar");
            System.out.println("1.- generar nuevo ticket de reporte");
            System.out.println("2.- Consultar los tickets reportados");
            System.out.println("3.- Asignar un tecnico a un ticket");
            System.out.println("4.- Generar un reporte actual del estado del laboratorio");
            System.out.println("5.- Actualizar el estado del ticket");
            System.out.println("6.- Consultar historial");
            System.out.println("7.- Salir");
            opcionPrincipal = scanner.nextInt();

            switch (opcionPrincipal) {
                case 1:
                        System.out.println("=========GENERAR NUEVO TICKET DE REPORTE=========");
                        System.out.println("ingresa el numero de la pc");
                        String numPc = submenus.nextLine();

                        System.out.println("Elige el tipo de incidencia");
                        System.out.println("1.- SOFTWARE");
                        System.out.println("2.- HARDWARE");
                        System.out.println("3.- RED");
                        int incidencia = submenus.nextInt();
                        submenus.nextLine();

                        Tipo incidenciaTipo = null;

                        switch (incidencia) {
                            case 1:
                                    incidenciaTipo = Tipo.SOFTWARE;
                                break;

                                case 2:
                                    incidenciaTipo = Tipo.HARDWARE;
                                break;

                                case 3: 
                                    incidenciaTipo = Tipo.RED;
                                break;
                        
                            default:
                                System.out.println("opcion incorrecta, intente otra vez");;
                        }

                        System.out.println("Agregue una pequeña descripcion ");
                        String descripcion = submenus.nextLine();

                        System.out.println("Asigna una prioridad a la incidencia");
                        System.out.println("1.- ALTA");
                        System.out.println("2.- MEDIA");
                        System.out.println("3.- BAJA");
                        int prioridad = submenus.nextInt();
                        submenus.nextLine();

                        Prioridad prioridadTipo = null;

                        switch (prioridad) {
                            case 1:
                                    prioridadTipo = Prioridad.ALTA;
                                break;

                                case 2:
                                    prioridadTipo = Prioridad.MEDIA;
                                break;

                                case 3: 
                                    prioridadTipo = Prioridad.BAJA;
                                break;
                        
                            default:
                                System.out.println("opcion incorrecta, intente otra vez");;
                        }
                        
                        historial.setHistorial(ticket = new Ticket(numPc, incidenciaTipo, descripcion, prioridadTipo));
                        System.out.println("se ha agregado el ticket correctamente" + "\n");
                    break;

                case 2:
                    if(ticket.getEstado() == Estado.REPORTADO){
                        System.out.println("========= Tickets no reparados ========");
                        System.out.println(historial.getHistorial() + "\n");
                    }else {
                        System.out.println("todos los tickets fueron atendidos" + "\n");
                    }
                    
                    break;

                case 3:
                    System.out.println("===========Asignar tecnico a ticket===========");
                    System.out.println("seleccione el ticket que desea atender");
                    int ticketAtendido = submenus.nextInt();
                    submenus.nextLine();
                    System.out.println("seleccione al tecnico asignado ");
                    System.out.println("1.- juan");
                    System.out.println("2.- pedro");
                    System.out.println("3.- maria");
                    int tecnicoAsignado = submenus.nextInt();
                    submenus.nextLine();
                    for (Ticket tickets : historial.getHistorial()) {
                        if(tickets.getNumTicket() == ticketAtendido ){
                            switch (tecnicoAsignado) {
                                case 1:
                                    tickets.setTecnico(tecnico1);
                                    System.out.println("juan a sido asignado");
                                break;

                                case 2:
                                    tickets.setTecnico(tecnico2);
                                    System.out.println("pedro a sido asignado");
                                break;

                                case 3:
                                    tickets.setTecnico(tecnico3);
                                    System.out.println("maria a sido asignada");
                                break;

                                default:
                                    System.out.println("opcion incorrecta");
                                    break;
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println("=============Estado del laboratorio=========");
                    for (Ticket tickets : historial.getHistorial()) {
                        if(tickets.getEstado() == Estado.REPORTADO ){
                            System.out.println("este ticket no ha sido atendido: ");
                            System.out.println(tickets.getNumTicket());
                        }else{
                            System.out.println("estos tickets fueron atendidos");
                            System.out.println(tickets.getNumTicket());
                        }
                    }

                    break;

                case 5: 
                    System.out.println("========Modificar estado de ticket=======");
                    System.out.println("seleccione el ticket que desea marcar: ");
                    int modificar = submenus.nextInt();
                    submenus.nextLine();
                    for (Ticket tickets : historial.getHistorial()) {
                        if(tickets.getNumTicket() == modificar){
                            tickets.setEstado(Estado.REPARADO);
                            System.out.println("el estado del ticket ha cambiado a reparado !!");
                        }
                    }

                    break;

                case 6:
                    System.out.println("============HISTORIAL=========");
                    for (Ticket tickets : historial.getHistorial()) {
                        System.out.println(tickets.toString());
                    }
                default:
                    break;
            }

        }while(opcionPrincipal != 7);

        submenus.close();
        scanner.close();
    }
}
