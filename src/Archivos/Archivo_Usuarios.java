package Archivos;

import Modelo.Usuario_Datos;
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

public class Archivo_Usuarios {

    public static final String RUTA = "recursos/datos/usuarios.txt";
    private static final String SEP = "~";
    private static final int TOTAL_CAMPOS = 3;

    //Usuarios que se crean la primera vez que se ejecuta el sistema
    private static final String[] USUARIOS_POR_DEFECTO = {
        "admin~admin123~ADMIN",
        "invitado~invitado123~NORMAL"
    };

    //Lee la lista de usuarios; si el archivo no existe crea uno por defecto
    public static ArrayList<Usuario_Datos> cargar(){
        File archivo = new File(RUTA);
        if(!archivo.exists()){
            crearPorDefecto(archivo);
        }
        ArrayList<Usuario_Datos> usuarios = new ArrayList<>();
        try(BufferedReader lector = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))){
            String linea = lector.readLine();
            while(linea != null){
                if(!linea.trim().isEmpty()){
                    String[] campos = linea.split(SEP, -1);
                    //Se omiten las líneas dañadas en lugar de detener el sistema
                    if(campos.length >= TOTAL_CAMPOS){
                        usuarios.add(new Usuario_Datos(
                                campos[0].trim(), campos[1].trim(), campos[2].trim()));
                    }
                }
                linea = lector.readLine();
            }
        }catch(IOException e){
            mostrarError("No se pudo leer el archivo de usuarios: " + e.getMessage());
        }
        return usuarios;
    }

    private static void crearPorDefecto(File archivo){
        File carpeta = archivo.getParentFile();
        if(carpeta != null && !carpeta.exists()){
            carpeta.mkdirs();
        }
        try(BufferedWriter escritor = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))){
            for(String usuario : USUARIOS_POR_DEFECTO){
                escritor.write(usuario);
                escritor.newLine();
            }
        }catch(IOException e){
            mostrarError("No se pudo crear el archivo de usuarios: " + e.getMessage());
        }
    }

    //Muestra un mensaje emergente cuando falla la lectura/escritura
    private static void mostrarError(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Error de archivo", JOptionPane.ERROR_MESSAGE);
    }
}