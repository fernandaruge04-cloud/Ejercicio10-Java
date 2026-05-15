package Control7;
import java.util.Scanner;
public class Ejercicio2 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int a, b;
System.out.println("Ingrese el primer número:");
a = sc.nextInt();
System.out.println("Ingrese el segundo número:");
b = sc.nextInt();
if (a > b) {
System.out.println("El número mayor es: " + a);
} else if (b > a) {
System.out.println("El número mayor es: " + b);
} else {
System.out.println("Los números son iguales.");
        }
    }
}
