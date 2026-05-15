package Control7;
import java.util.Scanner;
public class Ejercicio8 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int[] numeros = {10, 20, 30, 40, 50};
int buscar;
boolean encontrado = false;
System.out.println("Ingrese el número a buscar:");
buscar = sc.nextInt();
for (int i = 0; i < numeros.length; i++) {
if (numeros[i] == buscar) {
encontrado = true;
	            }
	        }
if (encontrado) {
System.out.println("Número encontrado.");
	        } else {
System.out.println("Número no encontrado.");	        }
	    }
}
