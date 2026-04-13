
import java.util.Queue;
import java.util.Scanner;

public class metodos {

    Scanner sc = new Scanner(System.in);

    public Queue<Clientes> Llenar(Queue<Clientes> c) {

        boolean bandera = true;

        while (bandera) {
            Clientes o = new Clientes();

            System.out.println("Ingrese la ID del cliente: ");
            o.setID(sc.nextInt());
            System.out.println("Ingrese el nombre del cliente: ");
            o.setNombre(sc.next());
            System.out.println("Ingrese el tipo de la consulta: ");
            o.setTiposervicio(sc.next());
            System.out.println("Ingrese la hora del servicio: ");
            o.setHora(sc.next());

            o.setEstado(false);

            c.offer(o);

            System.out.println("Si desea agregar mas clientes ingrese 1 de lo contrario 2");
            int opt = sc.nextInt();

            if (opt > 1) {
                bandera = false;
            }
        }
        return c;
    }

    public void Mostar(Queue<Clientes> c) {

        System.out.println("Clientes en espera");
        for (Clientes o : c) {
            if (!o.isEstado()) {
                System.out.println("ID: " + o.getID());
                System.out.println("Nombre: " + o.getNombre());
                System.out.println("Consulta: " + o.getTiposervicio());
                System.out.println("Hora: " + o.getHora());
                System.out.println();

            }
        }

        System.out.println("Clientes atendidos");
        for (Clientes o : c) {
            if (o.isEstado()) {
                System.out.println("ID: " + o.getID());
                System.out.println("Nombre: " + o.getNombre());
                System.out.println("Consulta: " + o.getTiposervicio());
                System.out.println("Hora: " + o.getHora());
                System.out.println();
            }
        }
    }

    /*
     * public Queue<Clientes> Atender(Queue<Clientes> c) {
     * Queue<Clientes> auxp = new LinkedList<>();
     * 
     * if (!c.isEmpty()) {
     * c.peek().setEstado(true);
     * auxp.offer(c.peek());
     * c.poll();
     * c.offer(auxp.remove());
     * }
     * 
     * return c;
     * }
     */

    public Queue<Clientes> Atender(Queue<Clientes> c) {

        if (!c.isEmpty()) {

            Clientes o = c.poll();
            o.setEstado(true);

            c.offer(o);
        }

        return c;
    }

    public Queue<Clientes> Siguiente(Queue<Clientes> c) {

        if (!c.isEmpty() && !c.peek().isEstado()) {
            System.out.println("ID: " + c.peek().getID());
            System.out.println("Nombre " + c.peek().getNombre());
        }
        return c;
    }

    public void EnEspera(Queue<Clientes> c) {

        if (c.isEmpty()) {
            System.out.println("No hay clientes en espera");
        } else {
            for (Clientes o : c) {
                if (!o.isEstado()) {
                    System.out.println("ID: " + o.getID());
                    System.out.println("Nombre: " + o.getNombre());
                    System.out.println("Consulta: " + o.getTiposervicio());
                    System.out.println("Hora: " + o.getHora());
                    System.out.println();
                }
            }
        }
    }

}
