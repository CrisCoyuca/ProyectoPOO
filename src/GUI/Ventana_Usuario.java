package GUI;

import Control.Receta_Control;
import Control.Sesion_Control;
import Modelo.Categorias_Comida;
import Modelo.Receta_Datos;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Ventana_Usuario extends JFrame {

    // Declaración de variables
    JLabel titulo, lcategoria;
    JComboBox<String> ccategoria;
    JList<String> listaRecetas;
    DefaultListModel<String> modeloLista;
    JScrollPane scrollLista;
    JButton verReceta, cerrarSesion;

    ArrayList<Receta_Datos> recetasMostradas;

    // Propiedades de la ventana
    public Ventana_Usuario(){
        setTitle("Recetario - Catálogo");
        setSize(570, 550);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(15, 32, 60));
        componentes();
        cargarCategoria();
        setVisible(true);
    }

    // Creación de objetos
    public void componentes(){
        titulo = new JLabel("Catálogo de recetas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(0, 25, 564, 35);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        lcategoria = new JLabel("Categoría:");
        lcategoria.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lcategoria.setForeground(Color.WHITE);
        lcategoria.setBounds(90, 85, 100, 25);

        ccategoria = new JComboBox<>(Categorias_Comida.LISTA);
        ccategoria.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        ccategoria.setBounds(180, 82, 290, 32);
        ccategoria.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                cargarCategoria();
            }
        });

        modeloLista = new DefaultListModel<>();
        listaRecetas = new JList<>(modeloLista);
        listaRecetas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        listaRecetas.setSelectionBackground(new Color(0, 190, 170));
        listaRecetas.setSelectionForeground(Color.WHITE);
        scrollLista = new JScrollPane(listaRecetas);
        scrollLista.setBounds(52, 135, 450, 280);
        scrollLista.setBorder(BorderFactory.createLineBorder(new Color(0, 190, 170), 2));

        verReceta = new JButton("Ver receta");
        verReceta.setBounds(147, 440, 120, 35);
        verReceta.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                verRecetaSeleccionada();
            }
        });

        cerrarSesion = new JButton("Cerrar sesión");
        cerrarSesion.setBounds(287, 440, 120, 35);
        cerrarSesion.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Sesion_Control.cerrarSesion();
                dispose();
                Login_Frame ventana = new Login_Frame();
            }
        });

        // Diseño de botones
        JButton[] botones = {verReceta, cerrarSesion};
        for(JButton boton : botones){
            boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
            boton.setBackground(new Color(0, 190, 170));
            boton.setForeground(Color.WHITE);
            boton.setFocusPainted(false);
            boton.setBorderPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        // Agregar los objetos
        add(titulo);
        add(lcategoria);
        add(ccategoria);
        add(scrollLista);
        add(verReceta);
        add(cerrarSesion);
    }

    // Llena la lista con las recetas de la categoría elegida
    public void cargarCategoria(){
        String categoria = (String) ccategoria.getSelectedItem();
        recetasMostradas = Receta_Control.listarPorCategoria(categoria);
        modeloLista.clear();

        for(Receta_Datos r : recetasMostradas){
            modeloLista.addElement(r.getNombre() + "  (" + r.getTiempoCoccion() + " min, " + r.getPorciones() + " porciones)");
        }
    }

    // Abre el detalle de la receta seleccionada
    public void verRecetaSeleccionada(){
        int indice = listaRecetas.getSelectedIndex();

        if(indice == -1){
            JOptionPane.showMessageDialog(this, "Selecciona una receta de la lista.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Receta_Datos r = recetasMostradas.get(indice);
        Detalle_Receta ventana = new Detalle_Receta(r);
    }
}