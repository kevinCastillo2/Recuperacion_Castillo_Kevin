


import Bibliotecas.Matematicas;
import Bibliotecas.Texto;
import Bibliotecas.Estadistica;
import Bibliotecas.Fechas;

import java.util.Scanner;
public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Matematicas");
            System.out.println("2. Texto");
            System.out.println("3. Estadistica");
            System.out.println("4. Fechas");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("\n--- MATEMATICAS ---");

                    System.out.print("Ingrese el primer numero: ");
                    double a = sc.nextDouble();

                    System.out.print("Ingrese el segundo numero: ");
                    double b = sc.nextDouble();

                    System.out.println("El numero mayor es: "
                            + Matematicas.mayor(a, b));
                    break;

                case 2:
                    System.out.println("\n--- TEXTO ---");

                    System.out.print("Ingrese una palabra o frase: ");
                    String texto = sc.nextLine();

                    System.out.println("Cantidad de vocales: "
                            + Texto.contarVocales(texto));
                    break;

                case 3:
                    System.out.println("\n--- ESTADISTICA ---");

                    System.out.print("Cuantas notas desea ingresar: ");
                    int cantidad = sc.nextInt();

                    if (cantidad <= 0) {
                        System.out.println("Cantidad no valida.");
                        break;
                    }

                    int[] notas = new int[cantidad];

                    for (int i = 0; i < cantidad; i++) {
                        System.out.print("Ingrese la nota " + (i + 1) + ": ");
                        notas[i] = sc.nextInt();
                    }

                    System.out.println("El rango de las notas es: "
                            + Estadistica.rango(notas));
                    break;

                case 4:
                    System.out.println("\n--- FECHAS ---");

                    System.out.print("Ingrese un anio: ");
                    int anio = sc.nextInt();

                    if (anio < 1) {
                        System.out.println("Anio no valido.");
                    } else if (Fechas.esBisiesto(anio)) {
                        System.out.println("El anio es bisiesto.");
                    } else {
                        System.out.println("El anio no es bisiesto.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}

