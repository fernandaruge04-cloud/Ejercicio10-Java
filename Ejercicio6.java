package Control7;
import java.util.Scanner;
public class Ejercicio6 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
double nota1, nota2, nota3, promedio;
System.out.println("Ingrese la primera nota:");
nota1 = sc.nextDouble();
System.out.println("Ingrese la segunda nota:");
nota2 = sc.nextDouble();
System.out.println("Ingrese la tercera nota:");
nota3 = sc.nextDouble();
promedio = (nota1 + nota2 + nota3) / 3;
System.out.println("El promedio es: " + promedio);
    }
}
