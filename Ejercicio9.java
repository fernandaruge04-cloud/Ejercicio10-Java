package Control7;
import java.util.Scanner;
public class Ejercicio9 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int[][] matriz = new int[3][3];
for (int fila = 0; fila < 3; fila++) {
for (int columna = 0; columna < 3; columna++) {
System.out.println("Ingrese un número:");
matriz[fila][columna] = sc.nextInt();
            }
        }
System.out.println("Matriz:");
for (int fila = 0; fila < 3; fila++) {
for (int columna = 0; columna < 3; columna++) {
System.out.print(matriz[fila][columna] + " ");
            }
System.out.println();
}
    }
}
