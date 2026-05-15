package Control7;
import java.util.Scanner;
public class Ejercicio4 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int numero;
System.out.println("Ingrese un número:");
numero = sc.nextInt();
for (int i = 1; i <= 10; i++) {
System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }
}
