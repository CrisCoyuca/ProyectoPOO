package GUI;

import Control.Sesion_Control;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login_Frame extends JFrame {

    // Declaración de variables
    JLabel usuario, contrasenia, titulo;
    JTextField tusuario;
    JPasswordField pcontrasenia;
    JButton acceder;

    // Propiedades de la ventana
    public Login_Frame(){
        setTitle("Iniciar sesión");
        setSize(420, 360);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(15, 32, 60));
        componentes();
        setVisible(true);
    }

    // Creación de objetos
    public void componentes(){
        titulo = new JLabel("RECETARIO");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(125, 30, 200, 35);

        usuario = new JLabel("Usuario:");
        usuario.setFont(new Font("Segoe UI", Font.BOLD, 14));
        usuario.setForeground(Color.WHITE);
        usuario.setBounds(55, 95, 200, 22);

        tusuario = new JTextField();
        tusuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tusuario.setBounds(55, 120, 295, 32);

        contrasenia = new JLabel("Contraseña:");
        contrasenia.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contrasenia.setForeground(Color.WHITE);
        contrasenia.setBounds(55, 170, 200, 22);

        pcontrasenia = new JPasswordField();
        pcontrasenia.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pcontrasenia.setBounds(55, 195, 295, 32);

        acceder = new JButton("ACCEDER");
        acceder.setBounds(135, 260, 140, 38);
        acceder.setFont(new Font("Segoe UI", Font.BOLD, 13));
        acceder.setBackground(new Color(0, 190, 170));
        acceder.setForeground(Color.WHITE);
        acceder.setFocusPainted(false);
        acceder.setBorderPainted(false);
        acceder.setCursor(new Cursor(Cursor.HAND_CURSOR));

        acceder.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                validarAcceso();
            }
        });

        // Agregar los objetos
        add(titulo);
        add(usuario);
        add(tusuario);
        add(contrasenia);
        add(pcontrasenia);
        add(acceder);

        // Permite entrar con la tecla Enter
        getRootPane().setDefaultButton(acceder);
    }

    // Revisa usuario/contraseña y abre la ventana correspondiente
    public void validarAcceso(){
        String nombreUsuario = tusuario.getText().trim();
        String clave = new String(pcontrasenia.getPassword());

        if(nombreUsuario.isEmpty() || clave.isEmpty()){
            JOptionPane.showMessageDialog(this, "Ingresa usuario y contraseña.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean acceso = Sesion_Control.iniciarSesion(nombreUsuario, clave);
        if(!acceso){
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Acceso denegado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        dispose();
        if(Sesion_Control.usuarioActual.esAdmin()){
            Ventana_Administrador ventana = new Ventana_Administrador();
        }else{
            Ventana_Usuario ventana = new Ventana_Usuario();
        }
    }
}