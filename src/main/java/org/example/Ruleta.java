package org.example;

import java.util.Random;
import java.util.Scanner;
public class Ruleta {
    public static final int MAX_HISTORIAL = 100;
    public static int[] historialNumeros = new int[MAX_HISTORIAL];
    public static int[] historialApuestas = new int[MAX_HISTORIAL];
    public static boolean[] historialAciertos = new boolean[MAX_HISTORIAL];
    public static int historialSize = 0;
    public static Random rng = new Random();
    public static int[] numerosRojos =
            {1,3,5,7,9,12,14,16,18,19,21,23,25,27,30,32,34,36};
    /**
     * Método principal: inicia el programa llamando al menú.
     */
    public static void main(String[] args) {
        menu();}
    /**
     * Controla el flujo principal del programa mostrando un menú en consola.
     */
    public static void menu() {
        while (true) {
            Scanner in = new Scanner(System.in);
            mostrarMenu();
            int opcion = leerOpcion(in);
            if (opcion < 1){
                System.out.println("Opción no válida");
            }

            if (opcion > 3) {
                System.out.println("Opción no válida.");

            }
            if (opcion == 3) {
                break;
            }
        }
    }

    public static void mostrarMenu() {
        System.out.println("===== Ruleta del Casino Black Cat =====");
        System.out.println("1. INICIAR APUESTA. ");
        System.out.println("2. VER ESTADÍSTICAS. ");
        System.out.println("3. SALIR. ");
    }
    /**
     * Lee la opción elegida por el usuario desde teclado.
     * @param in Scanner para entrada por consola.
     * @return número de opción ingresado.
     */
    public static int leerOpcion(Scanner in) {
        int opcion = in.nextInt();
        switch (opcion){
            case 1 -> {
                System.out.println("Seleccionada la opción de Apuesta.");
                return 1;
            }
            case 2 -> {
                System.out.println("Seleccionada la opción de Estadisticas.");
                return 2;

            }
            case 3 -> {
                return 3;
            }
        }
        return opcion;
    }
    /**
     * Ejecuta la acción correspondiente a la opción del menú.
     * @param opcion opción elegida por el usuario
     * @param in Scanner para entrada por consola.
     */
    public static void ejecutarOpcion(int opcion, Scanner in) {
        leerOpcion(in);
        switch (opcion){
            case 1 -> Ruleta.iniciarRonda();
            case 2 -> Ruleta.mostrarEstadisticas();
        }
        /**
         * Inicia una ronda de la ruleta: leer apuesta, girar, evaluar y mostrar resultado.
         * @param in Scanner para entrada por consola.
         */
    }

    public static void iniciarRonda() {

    }

    /**
     * Permite al usuario seleccionar el tipo de apuesta (R/N/P/I).
     * @param in Scanner para entrada por consola.
     * @return el tipo de apuesta elegido.
     */
    public static int leerTipoApuesta(Scanner in) {
        System.out.println("Ingresa el tipo de apuesta que quieres hacer, R para rojo, N para negro, P para par, I para impar.");
        int TipoApuesta = in.nextInt();
        return(TipoApuesta);
    }
    /**
     * Simula el giro de la ruleta generando un número aleatorio de 0 a 36.
     * @return número de la ruleta.
     */
    public static int girarRuleta() {
        return 0;
    }
    /**
     * Evalúa si la apuesta realizada por el jugador fue acertada.
     * @param numero número obtenido en la ruleta.
     * @param tipo tipo de apuesta elegida.
     * @return true si acertó, false si perdió.
     */
    public static boolean evaluarResultado(int numero, char tipo) {
        return false;
    }
    /**
     * Determina si un número corresponde a color rojo.
     * @param n número de la ruleta.
     * @return true si es rojo, false en caso contrario.
     */
    public static boolean esRojo(int n) {
        return false;
    }
    /**
     * Registra los resultados de la ronda en los arreglos de historial.
     * @param numero número obtenido en la ruleta.
     * @param apuesta monto apostado.
     * @param acierto si el jugador acertó o no.
     */
    public static void registrarResultado(int numero, int apuesta, boolean acierto) {}
    /**
     * Muestra en consola el resultado de la ronda.
     * @param numero número obtenido en la ruleta.
     * @param tipo tipo de apuesta realizada.
     * @param monto monto apostado.
     * @param acierto si el jugador ganó o perdió.
     */
    public static void mostrarResultado(int numero, char tipo, int monto, boolean acierto) {}
    /**
     * Muestra estadísticas generales de todas las rondas jugadas.
     */
    public static void mostrarEstadisticas() {}
}