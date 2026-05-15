package Control7;
import java.util.Scanner;
public class Ejercicio7 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int[] numeros = new int[5];
for (int i = 0; i < numeros.length; i++) {
System.out.println("Ingrese un número:");
numeros[i] = sc.nextInt();
        }
System.out.println("Números almacenados:");
for (int i = 0; i < numeros.length; i++) {
System.out.println(numeros[i]);
        }
    }
}
