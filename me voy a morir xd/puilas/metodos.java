
import java.util.Scanner;
import java.util.Stack;

public class metodos {

    Scanner sc = new Scanner(System.in);

    public Stack<Paginawed> Agregar(Stack<Paginawed> p) {
        boolean seguir = true;

        while (seguir) {
            Paginawed o = new Paginawed();

            System.out.println("Ingrese el URL");
            o.setURL(sc.next());
            System.out.println("Ingrese el nombre");
            o.setTitulo(sc.next());
            System.out.println("Ingrese la fecha");
            o.setFecha(sc.next());
            p.push(o);

            System.out.println("si desea agregar mas ingrese 1 de lo contrario usted vera");
            int opt = sc.nextInt();
            if (opt > 1) {
                seguir = false;
            }
        }
        return p;
    }

    public Stack<Paginawed> Retroceder(Stack<Paginawed> p) {
        
        Paginawed Elinada = p.pop();
        System.out.println("La pagina eliminada fue " + Elinada.getTitulo());

        if (!p.isEmpty()) {
            System.out.println("URL" + p.peek().getURL());
            System.out.println("Titulo" + p.peek().getTitulo());
        } else {
            System.out.println("Sin historial");
        }
        return p;
    }

    public void Mostrar(Stack<Paginawed> p) {
        for (Paginawed o : p) {
            System.out.println("URL " + o.getURL());
            System.out.println("Titulo " + o.getTitulo());
            System.out.println("Fecha " + o.getFecha());
        }
    }
}
