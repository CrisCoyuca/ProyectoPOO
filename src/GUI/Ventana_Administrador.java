package GUI;

import Control.Receta_Control;
import Control.Sesion_Control;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana_Administrador extends JFrame {

    // Declaración de variables
    JMenuBar menuBar;
    JMenu archivo, editar;
    JMenuItem agregar, consultar, eliminar;
    JMenuItem modificar;
    JMenuItem salir;
    JLabel titulo, info;

    // Propiedades de la ventana
    public Ventana_Administrador(){
        setTitle("Recetario - Administrador");
        setSize(420, 240);
        setResizable(false);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(15, 32, 60));
        componentes();
        setVisible(true);
    }

    // Creación de objetos
    public void componentes(){
        titulo = new JLabel("Panel de administrador");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(0, 40, 414, 35);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(titulo);

        info = new JLabel("Recetas registradas: " + Receta_Control.recetas.size());
        info.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        info.setForeground(new Color(0, 220, 190));
        info.setBounds(0, 100, 414, 30);
        info.setHorizontalAlignment(SwingConstants.CENTER);
        add(info);

        // Menú Archivo
        agregar = new JMenuItem("Agregar receta");
        agregar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Agregar_Receta ventana = new Agregar_Receta();
            }
        });

        consultar = new JMenuItem("Consultar receta");
        consultar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Consultar_Receta ventana = new Consultar_Receta();
            }
        });

        eliminar = new JMenuItem("Eliminar receta");
        eliminar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Eliminar_Receta ventana = new Eliminar_Receta();
            }
        });

        archivo = new JMenu("Archivo");
        archivo.add(agregar);
        archivo.add(consultar);
        archivo.add(eliminar);

        // Menú Editar
        modificar = new JMenuItem("Modificar receta");
        modificar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Modificar_Receta ventana = new Modificar_Receta();
            }
        });

        editar = new JMenu("Editar");
        editar.add(modificar);

        // Menú Salir
        salir = new JMenuItem("Cerrar sesión");
        salir.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int opcion = JOptionPane.showConfirmDialog(
                        Ventana_Administrador.this,
                        "¿Desea cerrar la sesión?",
                        "Cerrar sesión",
                        JOptionPane.YES_NO_OPTION);
                if(opcion == JOptionPane.YES_OPTION){
                    Sesion_Control.cerrarSesion();
                    dispose();
                    Login_Frame ventana = new Login_Frame();
                }
            }
        });

        // Barra de menú
        menuBar = new JMenuBar();
        menuBar.setBackground(new Color(10, 22, 43));
        menuBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JMenu[] menus = {archivo, editar};
        for(JMenu menu : menus){
            menu.setFont(new Font("Segoe UI", Font.BOLD, 13));
            menu.setForeground(Color.WHITE);
            menu.setOpaque(true);
            menu.setBackground(new Color(10, 22, 43));
        }

        JMenuItem[] opciones = {agregar, consultar, eliminar, modificar, salir};
        for(JMenuItem opcion : opciones){
            opcion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            opcion.setBackground(Color.WHITE);
            opcion.setForeground(new Color(15, 32, 60));
        }

        menuBar.add(archivo);
        menuBar.add(editar);
        menuBar.add(salir);

        setJMenuBar(menuBar);
    }
}