package Archivos;

import Modelo.Receta_Datos;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Archivo_Recetas {

    public static final String RUTA = "recursos/datos/recetas.txt";
    private static final String SEP = "~";
    private static final String SALTO = "@@";
    private static final int TOTAL_CAMPOS = 8;

    //Lee todas las recetas guardadas en el archivo de texto
    public static ArrayList<Receta_Datos> cargar(){
        ArrayList<Receta_Datos> recetas = new ArrayList<>();
        File archivo = new File(RUTA);
        if(!archivo.exists()){
            return recetas;
        }
        int lineasInvalidas = 0;
        try(BufferedReader lector = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))){
            String linea = lector.readLine();
            while(linea != null){
                if(!linea.trim().isEmpty()){
                    try{
                        String[] campos = linea.split(SEP, -1);
                        if(campos.length < TOTAL_CAMPOS){
                            throw new IllegalArgumentException("Faltan campos");
                        }
                        Receta_Datos r = new Receta_Datos();
                        r.setClave(campos[0]);
                        r.setNombre(campos[1]);
                        r.setCategoria(campos[2]);
                        r.setIngredientes(campos[3].replace(SALTO, "\n"));
                        r.setPreparacion(campos[4].replace(SALTO, "\n"));
                        r.setTiempoCoccion(Integer.parseInt(campos[5].trim()));
                        r.setPorciones(Integer.parseInt(campos[6].trim()));
                        r.setRutaImagen(campos[7]);
                        recetas.add(r);
                    }catch(IllegalArgumentException e){
                        //Se omite la línea dañada (incluye NumberFormatException)
                        lineasInvalidas++;
                    }
                }
                linea = lector.readLine();
            }
        }catch(IOException e){
            mostrarError("No se pudo leer el archivo de recetas: " + e.getMessage());
        }
        if(lineasInvalidas > 0){
            JOptionPane.showMessageDialog(null,
                    "Se omitieron " + lineasInvalidas + " registro(s) dañado(s) en el archivo de recetas.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
        }
        return recetas;
    }

    //Guarda toda la lista de recetas en el archivo de texto (sobreescribe)
    public static void guardar(ArrayList<Receta_Datos> recetas){
        File archivo = new File(RUTA);
        File carpeta = archivo.getParentFile();
        if(carpeta != null && !carpeta.exists()){
            carpeta.mkdirs();
        }
        try(BufferedWriter escritor = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))){
            for(Receta_Datos r : recetas){
                String linea = limpiar(r.getClave()) + SEP
                        + limpiar(r.getNombre()) + SEP
                        + limpiar(r.getCategoria()) + SEP
                        + limpiarMultilinea(r.getIngredientes()) + SEP
                        + limpiarMultilinea(r.getPreparacion()) + SEP
                        + r.getTiempoCoccion() + SEP
                        + r.getPorciones() + SEP
                        + limpiar(r.getRutaImagen());
                escritor.write(linea);
                escritor.newLine();
            }
        }catch(IOException e){
            mostrarError("No se pudo guardar el archivo de recetas: " + e.getMessage());
        }
    }

    //Evita nulos y quita los caracteres reservados del formato del archivo
    private static String limpiar(String texto){
        if(texto == null){
            return "";
        }
        return texto.replace("\r", "").replace("\n", " ")
                .replace(SEP, "-").replace(SALTO, "-");
    }

    //Igual que limpiar, pero conserva los saltos de línea codificándolos
    private static String limpiarMultilinea(String texto){
        if(texto == null){
            return "";
        }
        return texto.replace("\r\n", "\n").replace("\r", "\n")
                .replace(SEP, "-").replace(SALTO, "-")
                .replace("\n", SALTO);
    }

    //Muestra un mensaje emergente simple cuando falla la lectura/escritura
    private static void mostrarError(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Error de archivo", JOptionPane.ERROR_MESSAGE);
    }
}