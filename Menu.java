import java.util.Scanner;
import java.util.Stack;

public class Menu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();
        Stack<Integer> pila = new Stack<>();

        boolean seguir = true;
        int opt = 0;

        while (seguir) {
            System.out.println("1) Llenar pila");
            System.out.println("2) Mostrar pila");
            System.out.println("3) Punto 3");
            System.out.println("4) Salir");

            opt = sc.nextInt();

            switch (opt) {

                case 1:
                    pila = m.llenarPila(pila, sc);
                    break;

                case 2:
                    m.mostrarPila(pila);
                    break;

                case 3:
                    pila = m.Punto3(pila);
                    break;

                case 4:
                    seguir = false;
                    break;
            }
        }
    }
}