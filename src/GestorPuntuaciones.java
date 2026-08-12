import java.util.Random;
import java.util.Scanner;

public class GestorPuntuaciones {
    public static void main(String[] args) {

        // Proyecto de gestión de puntuaciones

        var random = new Random();
        var scanner = new Scanner(System.in);

        int filaJugador = 0;
        int columnaPuntuaciones = 0;
        double[] acumulador = null;
        double[][] matriz = null;



        var salir = false;



        while (!salir) {
            System.out.println();
            System.out.print("""
                    *** GESTOR DE PUNTUACIONES ***
                    -------------------------------
                    1. Introducir puntuaciones.
                    2. Generar puntuaciones aleatorias.
                    3. Mostrar últimas puntuaciones guardadas.
                    4. Mostrar estadísticas.
                    5. Salir
                    -------------------------------
                    ¿Qué opción eliges?:\s""");

            var opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> {
                    System.out.println();
                    System.out.print("Introduce número de jugadores: ");
                    filaJugador = Integer.parseInt(scanner.nextLine());
                    System.out.print("Introduce número de puntuaciones: ");
                    columnaPuntuaciones = Integer.parseInt(scanner.nextLine());
                    matriz = new double[filaJugador][columnaPuntuaciones];
                    acumulador = new double[filaJugador];
                    System.out.println();

                    for (var fil = 0; fil < filaJugador; fil++) {
                        for (var col = 0; col < columnaPuntuaciones; col++) {
                            System.out.print("Jugador " + (fil + 1) + " | Puntuación " + (col + 1) + " → ");
                            matriz[fil][col] = Double.parseDouble(scanner.nextLine());

                            while (matriz[fil][col] < 0 || matriz[fil][col] > 100) {
                                System.out.print("Error! Tiene que ser una puntuación entre 0 y 100: ");
                                matriz[fil][col] = Double.parseDouble(scanner.nextLine());
                            }
                            acumulador[fil] += matriz[fil][col];
                        }
                    }
                    System.out.println();
                    for (var fil = 0; fil < filaJugador; fil++) {
                        System.out.println();
                        System.out.println("PUNTUACIONES");
                        System.out.println("---------------");
                        for (var col = 0; col < columnaPuntuaciones; col++) {
                            System.out.printf("Jugador %d | Puntuación %d → %.2f%n", fil + 1, col + 1,
                                    matriz[fil][col]);
                        }
                    }
                }
                case 2 -> {
                    System.out.println();
                    System.out.print("Introduce número de jugadores: ");
                    filaJugador = Integer.parseInt(scanner.nextLine());
                    System.out.print("Introduce número de puntuaciones: ");
                    columnaPuntuaciones = Integer.parseInt(scanner.nextLine());
                    matriz = new double[filaJugador][columnaPuntuaciones];
                    acumulador = new double[filaJugador];

                    System.out.println();
                    for (var fil = 0; fil < filaJugador; fil++) {
                        for (var col = 0; col < columnaPuntuaciones; col++) {
                            matriz[fil][col] = random.nextDouble() * 100;
                            acumulador[fil] += matriz[fil][col];
                        }

                    }
                    System.out.println();
                    System.out.println("Puntuaciones aleatorias generadas correctamente.");
                    System.out.println("Para ver las puntuaciones creadas, por favor pulse 3.");
                }
                case 3 -> {
                    System.out.println();
                    for (var fil = 0; fil < filaJugador; fil++) {
                        System.out.println();
                        System.out.println("PUNTUACIONES");
                        System.out.println("---------------");
                        for (var col = 0; col < columnaPuntuaciones; col++) {
                            System.out.printf("Jugador %d | Puntuación %d → %.2f%n", fil + 1, col + 1,
                                    matriz[fil][col]);


                        }
                    }
                }
                    case 4 -> {
                        System.out.println();
                        System.out.println("MEDIAS DE JUGADORES");
                        System.out.println("--------------------");

                        double[] medias = new double[filaJugador];
                        for (var fil = 0; fil < filaJugador; fil++) {
                            medias[fil] = acumulador[fil] / columnaPuntuaciones;
                            System.out.printf("Jugador %d → %.2f", fil + 1, medias[fil]);
                            System.out.println();

                        }
                        double mayor = medias[0];
                        int jugadorMayor= 0;
                        int jugadorMenor = 0;
                        double menor = medias[0];


                        for (var fil = 0; fil < filaJugador; fil++) {
                            if (medias[fil] > mayor) {
                                mayor = medias[fil];
                                jugadorMayor = fil;

                            }
                            if (medias[fil] < menor) {
                                menor = medias[fil];
                                jugadorMenor = fil;
                            }

                        }
                        System.out.println();
                        System.out.println("MEDIA MAS ALTA");
                        System.out.println("-----------------");
                        System.out.printf("Jugador %d → %.2f pts.", jugadorMayor + 1, mayor);
                        System.out.println();
                        System.out.println();
                        System.out.println("MEDIA MAS BAJA");
                        System.out.println("-----------------");
                        System.out.printf("Jugador %d → %.2f pts.", jugadorMenor + 1, menor);
                        System.out.println();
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


