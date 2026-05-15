package Control7;
import java.util.Scanner;
public class Ejercicio10 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
double num1, num2, resultado;
int opcion;
System.out.println("Ingrese el primer número:");
num1 = sc.nextDouble();
System.out.println("Ingrese el segundo número:");
num2 = sc.nextDouble();
System.out.println("1. Sumar");
System.out.println("2. Restar");
System.out.println("3. Multiplicar");
System.out.println("4. Dividir");
opcion = sc.nextInt();
switch (opcion) {
case 1:
resultado = num1 + num2;
System.out.println("Resultado: " + resultado);
break;
case 2:
resultado = num1 - num2;
System.out.println("Resultado: " + resultado);
break;
case 3:
resultado = num1 * num2;
System.out.println("Resultado: " + resultado);
break;
case 4:
resultado = num1 / num2;
System.out.println("Resultado: " + resultado);
break;
default:
System.out.println("Opción inválida.");
}
}
}
