import java.util.Random;
import java.util.Scanner;

public class GestorPuntuaciones {
    public static void main(String[] args) {

        // Proyecto de gestión de puntuaciones

        var random = new Random();
        var scanner = new Scanner(System.in);
        System.out.println();

        var salir = false;
        var puntuaciones = new int[10];
        var maximo = puntuaciones[0];
        var minimo = puntuaciones[0];
        var acumulador = 0.0;
        var media = 0.0;


        while (!salir){
            System.out.println();
            System.out.print("""
                    *** GESTOR DE PUNTUACIONES ***
                    -------------------------------
                    1. Introducir puntuaciones.
                    2. Generar puntuaciones aleatorias.
                    3. Mostrar puntuaciones.
                    4. Mostrar estadísticas.
                    5. Salir
                    -------------------------------
                    ¿Qué opción eliges?:\s""");


            var opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion){
                case 1 -> {
                    System.out.println();
                    acumulador = 0;
                    for (var i = 0; i < puntuaciones.length; i++) {
                        System.out.print("Puntuación[" + i + "]: ");
                       puntuaciones[i] = Integer.parseInt(scanner.nextLine());

                       while (puntuaciones[i] < 0 || puntuaciones[i] > 100){
                           System.out.print("Error! Tiene que ser una puntuación entre 0 y 100: ");
                           puntuaciones[i] = Integer.parseInt(scanner.nextLine());
                       }
                    acumulador += puntuaciones[i];
                    }
                }
                case 2 -> {
                    System.out.println();
                    acumulador = 0;
                    for (var i = 0; i < puntuaciones.length; i++){
                        puntuaciones[i] = random.nextInt(101);

                        System.out.println("Puntuación Aleatoria[" + i + "]: " + puntuaciones[i]);
                        acumulador += puntuaciones[i];

                    }
                    System.out.println();
                    System.out.println("Puntuaciones aleatorias generadas correctamente.");
                }
                case 3 -> {
                    System.out.println();
                    for (var i = 0; i < puntuaciones.length; i++){
                        System.out.println("Puntuacion[" + i + "]; " + puntuaciones[i]);
                    }
                }
                case 4-> {
                    maximo = puntuaciones[0];
                    for (var i = 0; i < puntuaciones.length; i++){
                        if (puntuaciones[i] > maximo){
                            maximo = puntuaciones[i];
                        }
                    }
                    minimo = puntuaciones[0];
                    for (var i = 0; i < puntuaciones.length; i++){
                        if (puntuaciones[i] < minimo){
                            minimo = puntuaciones[i];
                        }
                    }

                    media = acumulador / puntuaciones.length;

                    System.out.println();
                    System.out.println("ESTADISTICAS");
                    System.out.println("--------------------");
                    System.out.println("Puntuación Máxima: " + maximo);
                    System.out.println("Puntuación Mínima: " +  minimo);
                    System.out.println("Media: " + media);

                }
                case 5 -> {
                    salir = true;
                    System.out.println();
                    System.out.println("Cerrando sesión correctamente. Hasta Pronto!! :)");

                    }

                }
            }

        }
    }

