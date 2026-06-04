/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

 import java.util.ArrayList;
 import java.util.Scanner;
/**
 *
 * @author Nathan
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner lea = new Scanner(System.in);
        GestorTareas gestor = new GestorTareas();

        int opcion = 0;

        do {
            System.out.println("\nGESTOR DE TAREAS");
            System.out.println("====================");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Completar tarea");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");

            try {
                opcion = Integer.parseInt(lea.nextLine());
            } catch (Exception e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa la nueva tarea: ");
                    String nuevaTarea = lea.nextLine();

                    if (gestor.agregarTarea(nuevaTarea)) {
                        System.out.println("\n ✔️✔️️ Tarea agregada: " + nuevaTarea);
                    } else {
                        System.out.println("\nNo se pudo agregar la tarea.");
                    }
                    break;

                case 2:
                    ArrayList<String> tareas = gestor.obtenerTareas();

                    System.out.println("\nLISTA DE TAREAS");
                    System.out.println("====================");

                    if (tareas.size() == 0) {
                        System.out.println("No hay tareas registradas.");
                    } else {
                        for (int i = 0; i < tareas.size(); i++) {
                            System.out.println((i + 1) + ". " + tareas.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Numero de tarea a completar: ");

                    int numero;

                    try {
                        numero = Integer.parseInt(lea.nextLine());
                    } catch (Exception e) {
                        System.out.println("\nNumero invalido.");
                        break;
                    }

                    String tareaCompletada = gestor.completarTarea(numero);

                    if (tareaCompletada.equals("")) {
                        System.out.println("\nLa tarea no existe.");
                    } else {
                        System.out.println("\n ✓️ Tarea #" + numero + " completada: " + tareaCompletada);
                    }
                    break;

                case 4:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpcion invalida.");
                    break;
            }

        } while (opcion != 4);
    }
}
 