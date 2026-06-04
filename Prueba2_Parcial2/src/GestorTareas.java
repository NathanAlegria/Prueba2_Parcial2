/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

/**
 *
 * @author Nathan
 */
public class GestorTareas {

    private final String nombreArchivo = "tareas.txt";

    public GestorTareas() {
        crearArchivoSiNoExiste();
    }

    public void crearArchivoSiNoExiste() {
        try {
            File archivo = new File(nombreArchivo);

            if (!archivo.exists()) {
                archivo.createNewFile();
            }

        } catch (Exception e) {
        }
    }

    public boolean agregarTarea(String descripcion) {
        if (descripcion.length() == 0) {
            return false;
        }

        try {
            FileWriter escritor = new FileWriter(nombreArchivo, true);
            escritor.write("0|" + descripcion + "\n");
            escritor.flush();
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public ArrayList<String> obtenerTareas() {
        ArrayList<String> tareas = new ArrayList<>();
        ArrayList<String> lineas = leerLineas();

        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i);
            int posicion = linea.indexOf("|");

            if (posicion != -1) {
                String estado = linea.substring(0, posicion);
                String descripcion = linea.substring(posicion + 1);

                if (estado.equals("1")) {
                    tareas.add("[✓️] " + descripcion);
                } else {
                    tareas.add("[ ] " + descripcion);
                }
            }
        }

        return tareas;
    }

    public String completarTarea(int numero) {
        ArrayList<String> lineas = leerLineas();

        if (numero < 1 || numero > lineas.size()) {
            return "";
        }

        String linea = lineas.get(numero - 1);
        int posicion = linea.indexOf("|");

        if (posicion == -1) {
            return "";
        }

        String descripcion = linea.substring(posicion + 1);
        lineas.set(numero - 1, "1|" + descripcion);

        guardarLineas(lineas);

        return descripcion;
    }

    public ArrayList<String> leerLineas() {
        ArrayList<String> lineas = new ArrayList<>();

        try {
            FileReader lector = new FileReader(nombreArchivo);

            String contenido = "";
            int caracter;

            while ((caracter = lector.read()) != -1) {
                contenido += (char) caracter;
            }

            String linea = "";

            for (int i = 0; i < contenido.length(); i++) {
                char letra = contenido.charAt(i);

                if (letra == '\n') {
                    if (linea.length() > 0) {
                        lineas.add(linea.replace("\r", ""));
                    }
                    linea = "";
                } else {
                    linea += letra;
                }
            }

            if (linea.length() > 0) {
                lineas.add(linea.replace("\r", ""));
            }

        } catch (Exception e) {
        }

        return lineas;
    }

    public boolean guardarLineas(ArrayList<String> lineas) {
        try {
            FileWriter escritor = new FileWriter(nombreArchivo);

            for (int i = 0; i < lineas.size(); i++) {
                escritor.write(lineas.get(i) + "\n");
            }

            escritor.flush();
            return true;

        } catch (Exception e) {
            return false;
        }
    }
}
