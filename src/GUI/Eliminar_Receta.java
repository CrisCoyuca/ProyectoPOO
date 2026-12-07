package GUI;

import Control.Receta_Control;
import Modelo.Receta_Datos;

import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import java.awt.*;

public class Eliminar_Receta extends JFrame {

    // =====================================
    // DECLARACIÓN DE COMPONENTES
    // =====================================

    JLabel titulo, subtitulo;
    JLabel lclave, resultado, icono;
    JLabel nombreReceta, categoriaReceta;

    JTextField tclave;

    JButton buscar, eliminar, cancelar;

    Receta_Datos recetaEncontrada;

    // =====================================
    // COLORES DEL SISTEMA
    // =====================================

    private final Color AZUL = new Color(25, 42, 70);
    private final Color AZUL_CLARO = new Color(38, 65, 105);
    private final Color TURQUESA = new Color(0, 184, 169);

    private final Color ROJO = new Color(220, 65, 75);
    private final Color ROJO_OSCURO = new Color(185, 45, 55);

    private final Color BLANCO = Color.WHITE;
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color GRIS = new Color(215, 223, 233);

    private static final String PATRON_CLAVE =
            "[A-Za-z0-9_-]{2,10}";

    private static final int MAX_CLAVE = 10;

    // =====================================
    // CONSTRUCTOR
    // =====================================

    public Eliminar_Receta() {

        setTitle("Eliminar receta | Sistema de recetas");

        setSize(650, 490);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        FondoPanel fondo = new FondoPanel();

        fondo.setLayout(null);

        setContentPane(fondo);

        componentes();

        setVisible(true);
    }

    // =====================================
    // CREACIÓN DE COMPONENTES
    // =====================================

    public void componentes() {

        JPanel fondo = (JPanel) getContentPane();

        // ENCABEZADO

        titulo = new JLabel("ELIMINAR RECETA");

        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );

        titulo.setForeground(BLANCO);

        titulo.setBounds(30, 20, 500, 35);

        fondo.add(titulo);

        subtitulo = new JLabel(
                "Busca y elimina una receta registrada en el sistema."
        );

        subtitulo.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        subtitulo.setForeground(new Color(215, 225, 240));

        subtitulo.setBounds(33, 58, 550, 25);

        fondo.add(subtitulo);

        // =====================================
        // TARJETA PRINCIPAL
        // =====================================

        JPanel tarjeta = crearPanel();

        tarjeta.setBounds(40, 110, 555, 280);

        fondo.add(tarjeta);

        // ICONO

        icono = new JLabel("!", SwingConstants.CENTER);

        icono.setFont(
                new Font("Segoe UI", Font.BOLD, 32)
        );

        icono.setForeground(ROJO);

        icono.setBounds(245, 10, 65, 45);

        tarjeta.add(icono);

        // TEXTO PRINCIPAL

        JLabel mensaje = new JLabel(
                "Eliminar una receta",
                SwingConstants.CENTER
        );

        mensaje.setFont(
                new Font("Segoe UI", Font.BOLD, 19)
        );

        mensaje.setForeground(AZUL);

        mensaje.setBounds(30, 50, 495, 30);

        tarjeta.add(mensaje);

        // ETIQUETA DE CLAVE

        lclave = new JLabel("Clave de la receta");

        lclave.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        lclave.setForeground(TEXTO);

        lclave.setBounds(35, 95, 200, 22);

        tarjeta.add(lclave);

        // CAMPO DE CLAVE

        tclave = new JTextField();

        tclave.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        tclave.setForeground(TEXTO);

        tclave.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(GRIS),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );

        tclave.setBounds(35, 122, 325, 35);

        limitarClave();

        // Invalidar la búsqueda anterior cuando cambia la clave.

        tclave.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {
                limpiarResultado();
            }

            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {
                limpiarResultado();
            }

            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {
                limpiarResultado();
            }
        });

        tarjeta.add(tclave);

        // =====================================
        // BOTÓN BUSCAR
        // =====================================

        buscar = crearBoton(
                "BUSCAR",
                TURQUESA,
                BLANCO
        );

        buscar.setBounds(375, 122, 145, 35);

        buscar.addActionListener(e -> buscarReceta());

        tarjeta.add(buscar);

        // =====================================
        // INFORMACIÓN DE LA RECETA
        // =====================================

        resultado = new JLabel(
                "Ingresa una clave para buscar una receta."
        );

        resultado.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        resultado.setForeground(new Color(115, 130, 150));

        resultado.setBounds(35, 170, 485, 22);

        tarjeta.add(resultado);

        nombreReceta = new JLabel("");

        nombreReceta.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        nombreReceta.setForeground(AZUL);

        nombreReceta.setBounds(35, 195, 485, 25);

        tarjeta.add(nombreReceta);

        categoriaReceta = new JLabel("");

        categoriaReceta.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        categoriaReceta.setForeground(TEXTO);

        categoriaReceta.setBounds(35, 220, 485, 22);

        tarjeta.add(categoriaReceta);

        // =====================================
        // BOTÓN ELIMINAR
        // =====================================

        eliminar = crearBoton(
                "ELIMINAR RECETA",
                ROJO,
                BLANCO
        );

        eliminar.setBounds(40, 410, 235, 40);

        eliminar.setEnabled(false);

        eliminar.setBackground(new Color(190, 195, 205));

        eliminar.addActionListener(e -> eliminarReceta());

        fondo.add(eliminar);

        // =====================================
        // BOTÓN CANCELAR
        // =====================================

        cancelar = crearBoton(
                "CERRAR",
                BLANCO,
                AZUL
        );

        cancelar.setBounds(365, 410, 230, 40);

        cancelar.setBorder(
                BorderFactory.createLineBorder(BLANCO, 2)
        );

        cancelar.addActionListener(e -> dispose());

        fondo.add(cancelar);

        // ENTER PARA BUSCAR

        getRootPane().setDefaultButton(buscar);
    }

    // =====================================
    // MÉTODOS DE DISEÑO
    // =====================================

    private JPanel crearPanel() {

        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBackground(BLANCO);

        panel.setBorder(
                BorderFactory.createLineBorder(GRIS, 1)
        );

        return panel;
    }

    private JButton crearBoton(
            String texto,
            Color fondo,
            Color letra
    ) {

        JButton boton = new JButton(texto);

        boton.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        boton.setForeground(letra);

        boton.setBackground(fondo);

        boton.setFocusPainted(false);

        boton.setBorderPainted(false);

        boton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return boton;
    }

    // =====================================
    // VALIDAR CLAVE
    // =====================================

    private void limitarClave() {

        AbstractDocument documento =
                (AbstractDocument) tclave.getDocument();

        documento.setDocumentFilter(new DocumentFilter() {

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String texto,
                    AttributeSet attr
            ) throws BadLocationException {

                if (texto != null
                        && texto.matches("[A-Za-z0-9_-]+")
                        && fb.getDocument().getLength()
                        + texto.length() <= MAX_CLAVE) {

                    super.insertString(
                            fb, offset, texto, attr
                    );
                }
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String texto,
                    AttributeSet attrs
            ) throws BadLocationException {

                String actual = fb.getDocument().getText(
                        0,
                        fb.getDocument().getLength()
                );

                String resultado = actual.substring(0, offset)
                        + (texto == null ? "" : texto)
                        + actual.substring(offset + length);

                if (resultado.matches("[A-Za-z0-9_-]*")
                        && resultado.length() <= MAX_CLAVE) {

                    super.replace(
                            fb, offset, length, texto, attrs
                    );
                }
            }
        });
    }

    // =====================================
    // BUSCAR RECETA
    // =====================================

    public void buscarReceta() {

        String clave = tclave.getText().trim();

        // VALIDAR CAMPO VACÍO

        if (clave.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingresa la clave de la receta que deseas eliminar.",
                    "Dato requerido",
                    JOptionPane.WARNING_MESSAGE
            );

            tclave.requestFocusInWindow();

            return;
        }

        // VALIDAR FORMATO

        if (!clave.matches(PATRON_CLAVE)) {

            JOptionPane.showMessageDialog(
                    this,
                    "La clave debe tener entre 2 y 10 caracteres.",
                    "Clave inválida",
                    JOptionPane.WARNING_MESSAGE
            );

            tclave.requestFocusInWindow();

            return;
        }

        // BUSCAR RECETA

        recetaEncontrada = Receta_Control.buscar(clave);

        if (recetaEncontrada == null) {

            resultado.setText(
                    "No se encontró ninguna receta con esa clave."
            );

            resultado.setForeground(ROJO);

            nombreReceta.setText("");

            categoriaReceta.setText("");

            eliminar.setEnabled(false);

            eliminar.setBackground(new Color(190, 195, 205));

            JOptionPane.showMessageDialog(
                    this,
                    "No existe una receta registrada con la clave: "
                    + clave,
                    "Receta no encontrada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            tclave.requestFocusInWindow();

            tclave.selectAll();

            return;
        }

        // MOSTRAR INFORMACIÓN

        resultado.setText(
                "¡Receta encontrada correctamente!"
        );

        resultado.setForeground(TURQUESA);

        nombreReceta.setText(
                "Nombre: " + recetaEncontrada.getNombre()
        );

        categoriaReceta.setText(
                "Categoría: " + recetaEncontrada.getCategoria()
        );

        // HABILITAR ELIMINACIÓN

        eliminar.setEnabled(true);

        eliminar.setBackground(ROJO);
    }

    // =====================================
    // ELIMINAR RECETA
    // =====================================

    public void eliminarReceta() {

        if (recetaEncontrada == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Primero debes buscar una receta válida.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // CONFIRMACIÓN

        int opcion = JOptionPane.showConfirmDialog(
                this,

                "¿Estás seguro de que deseas eliminar esta receta?\n\n"
                + "Nombre: " + recetaEncontrada.getNombre()
                + "\nClave: " + recetaEncontrada.getClave()
                + "\n\nEsta acción no se puede deshacer.",

                "Confirmar eliminación",

                JOptionPane.YES_NO_OPTION,

                JOptionPane.WARNING_MESSAGE
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        // ELIMINAR DEL SISTEMA

        Receta_Control.eliminar(
                recetaEncontrada.getClave()
        );

        JOptionPane.showMessageDialog(
                this,
                "La receta se eliminó correctamente.",
                "Operación exitosa",
                JOptionPane.INFORMATION_MESSAGE
        );

        // LIMPIAR INFORMACIÓN

        recetaEncontrada = null;

        tclave.setText("");

        resultado.setText(
                "Ingresa una clave para buscar una receta."
        );

        resultado.setForeground(new Color(115, 130, 150));

        nombreReceta.setText("");

        categoriaReceta.setText("");

        eliminar.setEnabled(false);

        eliminar.setBackground(new Color(190, 195, 205));

        tclave.requestFocusInWindow();
    }

    // =====================================
    // LIMPIAR RESULTADO DE BÚSQUEDA
    // =====================================

    private void limpiarResultado() {

        recetaEncontrada = null;

        if (resultado != null) {

            resultado.setText(
                    "Realiza una nueva búsqueda."
            );

            resultado.setForeground(new Color(115, 130, 150));
        }

        if (nombreReceta != null) {
            nombreReceta.setText("");
        }

        if (categoriaReceta != null) {
            categoriaReceta.setText("");
        }

        if (eliminar != null) {

            eliminar.setEnabled(false);

            eliminar.setBackground(
                    new Color(190, 195, 205)
            );
        }
    }

    // =====================================
    // FONDO DEGRADADO
    // =====================================

    private class FondoPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            GradientPaint degradado = new GradientPaint(
                    0, 0, AZUL,
                    getWidth(), getHeight(), AZUL_CLARO
            );

            g2.setPaint(degradado);

            g2.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );
        }
    }
}