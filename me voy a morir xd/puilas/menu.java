
import java.util.Scanner;
import java.util.Stack;

public class menu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Paginawed> pila = new Stack<>();
        metodos m = new metodos();
        boolean bandera = true;

        while (bandera) {
            System.out.println("\n BIENVENIDO QUE DESEA HACER");
            System.out.println("1. llenar pagina wed");
            System.out.println("2. Mostar pagina anterior");
            System.out.println("3. mostar todas las paginas weds");
            System.out.println("4. salir");
            System.out.println();
            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    pila = m.Agregar(pila);
                    break;
                case 2:
                    pila = m.Retroceder(pila);
                    break;
                case 3:
                    m.Mostrar(pila);
                    break;
                default:
                    System.out.println("chao no vuelva");
                    bandera = false;
            }
        }
    }
}
