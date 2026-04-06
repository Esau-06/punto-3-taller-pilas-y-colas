import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    public Stack<Integer> llenarPila(Stack<Integer> p, Scanner sc) {

        boolean continuar = true;

        while (continuar) {
            System.out.println("Ingrese numero:");
            p.push(sc.nextInt());

            System.out.println("Desea continuar 1) si 2) no");
            int opt = sc.nextInt();

            if (opt == 2) {
                continuar = false;
            }
        }

        return p;
    }

    public void mostrarPila(Stack<Integer> p) {
        System.out.println(p);
    }

    // PUNTO 3
    public Stack<Integer> Punto3(Stack<Integer> p) {

        Stack<Integer> aux = new Stack<>();

        while (!p.isEmpty()) {

            int num = p.pop();

            if (num < 0) {
                aux.push(0);
            } 
            else if (num >= 8 && num <= 20) {
                aux.push(50);
            } 
            else if (num >= 60 && num <= 62) {
                aux.push(100);
            } 
            else {
                aux.push(num);
            }
        }

        while (!aux.isEmpty()) {
            p.push(aux.pop());
        }

        return p;
    }
}