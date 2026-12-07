package GUI;

import Archivos.Imagen_Util;
import Control.Receta_Control;
import Modelo.Categorias_Comida;
import Modelo.Receta_Datos;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class Agregar_Receta extends JFrame {

    // ==============================
    // DECLARACIÓN DE COMPONENTES
    // ==============================

    JLabel lclave, lcategoria, lnombre, ltiempo, lporciones;
    JLabel lingredientes, lpreparacion, foto;

    JTextField tclave, tnombre, ttiempo, tporciones;

    JComboBox<String> ccategoria;

    JTextArea tingredientes, tpreparacion;

    JScrollPane scrollIngredientes, scrollPreparacion;

    JFileChooser fileChooser;

    JButton nuevo, guardar;

    File imagenSeleccionada;

    // ==============================
    // COLORES DEL SISTEMA
    // ==============================

    private final Color AZUL = new Color(25, 42, 70);
    private final Color AZUL_CLARO = new Color(38, 65, 105);
    private final Color TURQUESA = new Color(0, 184, 169);
    private final Color FONDO = new Color(238, 243, 249);
    private final Color BLANCO = Color.WHITE;
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color GRIS = new Color(210, 219, 230);

    private final Font FUENTE = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 25);
    private final Font FUENTE_ETIQUETA = new Font("Segoe UI", Font.BOLD, 14);

    // ==============================
    // REGLAS DE VALIDACIÓN
    // ==============================

    private static final String PATRON_CLAVE = "[A-Za-z0-9_-]{2,10}";
    private static final String PATRON_NOMBRE = "[\\p{L}0-9 ]{3,50}";

    private static final int MAX_TIEMPO = 999;
    private static final int MAX_PORCIONES = 99;
    private static final int MAX_INGREDIENTES = 1500;
    private static final int MAX_PREPARACION = 4000;

    // ==============================
    // CONSTRUCTOR
    // ==============================

    public Agregar_Receta() {

        setTitle("Agregar receta | Sistema de recetas");
        setSize(1020, 810);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        FondoPanel fondo = new FondoPanel();
        fondo.setLayout(null);
        setContentPane(fondo);

        componentes();

        setVisible(true);
    }

    // ==============================
    // CREACIÓN DE COMPONENTES
    // ==============================

    public void componentes() {

        JPanel fondo = (JPanel) getContentPane();

        // ENCABEZADO

        JLabel titulo = new JLabel("AGREGAR NUEVA RECETA");
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(BLANCO);
        titulo.setBounds(30, 15, 600, 35);

        JLabel subtitulo = new JLabel(
                "Completa los datos para incorporar una nueva receta al sistema."
        );

        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(210, 225, 240));
        subtitulo.setBounds(32, 53, 650, 25);

        fondo.add(titulo);
        fondo.add(subtitulo);

        // ==============================
        // PANEL DE INFORMACIÓN
        // ==============================

        JPanel panelDatos = crearPanel();
        panelDatos.setBounds(25, 105, 460, 590);

        fondo.add(panelDatos);

        JLabel tituloDatos = crearTituloPanel("INFORMACIÓN DE LA RECETA");
        tituloDatos.setBounds(20, 15, 410, 30);
        panelDatos.add(tituloDatos);

        // CLAVE

        lclave = crearEtiqueta("Clave de receta");
        lclave.setBounds(25, 65, 180, 25);

        tclave = crearCampo();
        tclave.setBounds(25, 92, 405, 35);

        // CATEGORÍA

        lcategoria = crearEtiqueta("Categoría");

        lcategoria.setBounds(25, 140, 180, 25);

        ccategoria = new JComboBox<>(Categorias_Comida.LISTA);
        ccategoria.setBounds(25, 167, 405, 35);
        ccategoria.setFont(FUENTE);
        ccategoria.setBackground(BLANCO);
        ccategoria.setForeground(TEXTO);

        // NOMBRE

        lnombre = crearEtiqueta("Nombre de la receta");
        lnombre.setBounds(25, 215, 200, 25);

        tnombre = crearCampo();
        tnombre.setBounds(25, 242, 405, 35);

        // TIEMPO

        ltiempo = crearEtiqueta("Tiempo de cocción (minutos)");
        ltiempo.setBounds(25, 290, 230, 25);

        ttiempo = crearCampo();
        ttiempo.setBounds(25, 317, 170, 35);

        soloNumeros(ttiempo, 3);

        // PORCIONES

        lporciones = crearEtiqueta("Número de porciones");
        lporciones.setBounds(225, 290, 205, 25);

        tporciones = crearCampo();
        tporciones.setBounds(225, 317, 205, 35);

        soloNumeros(tporciones, 2);

        // INGREDIENTES

        lingredientes = crearEtiqueta("Ingredientes (uno por línea)");
        lingredientes.setBounds(25, 365, 350, 25);

        tingredientes = crearArea();

        scrollIngredientes = new JScrollPane(tingredientes);
        scrollIngredientes.setBounds(25, 392, 405, 75);

        // PREPARACIÓN

        lpreparacion = crearEtiqueta("Modo de preparación");
        lpreparacion.setBounds(25, 480, 350, 25);

        tpreparacion = crearArea();

        scrollPreparacion = new JScrollPane(tpreparacion);
        scrollPreparacion.setBounds(25, 507, 405, 65);

        panelDatos.add(lclave);
        panelDatos.add(tclave);

        panelDatos.add(lcategoria);
        panelDatos.add(ccategoria);

        panelDatos.add(lnombre);
        panelDatos.add(tnombre);

        panelDatos.add(ltiempo);
        panelDatos.add(ttiempo);

        panelDatos.add(lporciones);
        panelDatos.add(tporciones);

        panelDatos.add(lingredientes);
        panelDatos.add(scrollIngredientes);

        panelDatos.add(lpreparacion);
        panelDatos.add(scrollPreparacion);

        // ==============================
        // PANEL DE IMAGEN
        // ==============================

        JPanel panelImagen = crearPanel();
        panelImagen.setBounds(505, 105, 485, 590);

        fondo.add(panelImagen);

        JLabel tituloImagen = crearTituloPanel("FOTOGRAFÍA DEL PLATILLO");
        tituloImagen.setBounds(20, 15, 440, 30);

        panelImagen.add(tituloImagen);

        // VISTA PREVIA

        foto = new JLabel("Selecciona una fotografía",
                SwingConstants.CENTER);

        foto.setBounds(25, 60, 435, 205);
        foto.setFont(new Font("Segoe UI", Font.BOLD, 16));
        foto.setForeground(new Color(120, 135, 155));
        foto.setBackground(new Color(244, 247, 251));
        foto.setOpaque(true);

        foto.setBorder(
                BorderFactory.createLineBorder(GRIS, 2)
        );

        panelImagen.add(foto);

        // SELECTOR DE IMÁGENES

        fileChooser = new JFileChooser();

        fileChooser.setBounds(15, 280, 455, 275);

        fileChooser.setControlButtonsAreShown(true);

        fileChooser.setAcceptAllFileFilterUsed(false);

        FileNameExtensionFilter filtroImagenes =
                new FileNameExtensionFilter(
                        "Imágenes JPG y PNG",
                        "jpg", "jpeg", "png"
                );

        fileChooser.addChoosableFileFilter(filtroImagenes);
        fileChooser.setFileFilter(filtroImagenes);

        fileChooser.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        ocultarBotonesDeVista(fileChooser);

        fileChooser.addActionListener((ActionEvent e) -> {

            if (e.getActionCommand().equals(
                    JFileChooser.APPROVE_SELECTION)) {

                File archivo = fileChooser.getSelectedFile();

                if (archivo != null && archivo.isFile()) {

                    ImageIcon icono = new ImageIcon(archivo.getPath());

                    if (icono.getIconWidth() <= 0) {

                        imagenSeleccionada = null;

                        foto.setIcon(null);
                        foto.setText("Selecciona una fotografía");

                        JOptionPane.showMessageDialog(
                                this,
                                "El archivo seleccionado no es una imagen válida.",
                                "Imagen inválida",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }

                    imagenSeleccionada = archivo;

                    Image imagen = icono.getImage();

                    Image escalada = imagen.getScaledInstance(
                            foto.getWidth(),
                            foto.getHeight(),
                            Image.SCALE_SMOOTH
                    );

                    foto.setIcon(new ImageIcon(escalada));
                    foto.setText(null);
                }

            } else if (e.getActionCommand().equals(
                    JFileChooser.CANCEL_SELECTION)) {

                imagenSeleccionada = null;

                foto.setIcon(null);
                foto.setText("Selecciona una fotografía");
            }
        });

        panelImagen.add(fileChooser);

        // ==============================
        // BOTONES
        // ==============================

        nuevo = new JButton("LIMPIAR");

        nuevo.setBounds(650, 715, 150, 40);

        nuevo.setFont(FUENTE_ETIQUETA);
        nuevo.setForeground(AZUL);
        nuevo.setBackground(BLANCO);
        nuevo.setFocusPainted(false);
        nuevo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nuevo.setBorder(BorderFactory.createLineBorder(AZUL, 2));

        nuevo.addActionListener(e -> limpiarFormulario());

        guardar = new JButton("GUARDAR RECETA");

        guardar.setBounds(815, 715, 175, 40);

        guardar.setFont(FUENTE_ETIQUETA);
        guardar.setForeground(BLANCO);
        guardar.setBackground(TURQUESA);
        guardar.setFocusPainted(false);
        guardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        guardar.setBorderPainted(false);

        guardar.addActionListener(e -> guardarReceta());

        fondo.add(nuevo);
        fondo.add(guardar);
    }

    // ==============================
    // MÉTODOS DE DISEÑO
    // ==============================

    private JPanel crearPanel() {

        JPanel panel = new JPanel();

        panel.setLayout(null);
        panel.setBackground(BLANCO);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 228, 238), 1
                )
        );

        return panel;
    }

    private JLabel crearEtiqueta(String texto) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(FUENTE_ETIQUETA);
        etiqueta.setForeground(TEXTO);

        return etiqueta;
    }

    private JLabel crearTituloPanel(String texto) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        etiqueta.setForeground(AZUL);

        return etiqueta;
    }

    private JTextField crearCampo() {

        JTextField campo = new JTextField();

        campo.setFont(FUENTE);
        campo.setForeground(TEXTO);
        campo.setBackground(BLANCO);

        campo.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(GRIS),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );

        return campo;
    }

    private JTextArea crearArea() {

        JTextArea area = new JTextArea();

        area.setFont(FUENTE);
        area.setForeground(TEXTO);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setBorder(
                BorderFactory.createEmptyBorder(7, 8, 7, 8)
        );

        return area;
    }

    // ==============================
    // FONDO CON DEGRADADO
    // ==============================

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
                    0, 0,
                    getWidth(),
                    getHeight()
            );
        }
    }

    // ==============================
    // VALIDACIÓN DE NÚMEROS
    // ==============================

    private void soloNumeros(JTextField campo, int maximo) {

        AbstractDocument documento =
                (AbstractDocument) campo.getDocument();

        documento.setDocumentFilter(new DocumentFilter() {

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String texto,
                    AttributeSet attr
            ) throws BadLocationException {

                if (texto != null &&
                        texto.matches("[0-9]+") &&
                        fb.getDocument().getLength() + texto.length() <= maximo) {

                    super.insertString(fb, offset, texto, attr);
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

                if (resultado.matches("[0-9]*") &&
                        resultado.length() <= maximo) {

                    super.replace(fb, offset, length, texto, attrs);
                }
            }
        });
    }

    // ==============================
    // GUARDAR RECETA
    // ==============================

    public void guardarReceta() {

        String clave = tclave.getText().trim();
        String nombre = tnombre.getText().trim();

        String ingredientes = tingredientes.getText().trim();
        String preparacion = tpreparacion.getText().trim();

        // VALIDAR CLAVE

        if (clave.isEmpty()) {
            advertir("La clave es obligatoria.", tclave);
            return;
        }

        if (!clave.matches(PATRON_CLAVE)) {
            advertir("La clave debe tener entre 2 y 10 caracteres.", tclave);
            return;
        }

        if (Receta_Control.existeClave(clave)) {
            advertir("Ya existe una receta con esa clave.", tclave);
            return;
        }

        // VALIDAR NOMBRE

        if (nombre.isEmpty()) {
            advertir("El nombre de la receta es obligatorio.", tnombre);
            return;
        }

        if (!nombre.matches(PATRON_NOMBRE)) {
            advertir("El nombre debe tener entre 3 y 50 caracteres.", tnombre);
            return;
        }

        // VALIDAR INGREDIENTES

        if (ingredientes.isEmpty()) {
            advertir("Debes ingresar los ingredientes.", tingredientes);
            return;
        }

        if (ingredientes.length() > MAX_INGREDIENTES) {
            advertir("Los ingredientes superan el límite permitido.", tingredientes);
            return;
        }

        // VALIDAR PREPARACIÓN

        if (preparacion.isEmpty()) {
            advertir("Debes ingresar el modo de preparación.", tpreparacion);
            return;
        }

        if (preparacion.length() > MAX_PREPARACION) {
            advertir("El modo de preparación supera el límite permitido.", tpreparacion);
            return;
        }

        // VALIDAR TIEMPO

        int tiempo;

        try {

            tiempo = Integer.parseInt(ttiempo.getText().trim());

        } catch (NumberFormatException e) {

            advertir("Ingresa el tiempo de cocción.", ttiempo);
            return;
        }

        if (tiempo <= 0 || tiempo > MAX_TIEMPO) {
            advertir("El tiempo debe estar entre 1 y 999 minutos.", ttiempo);
            return;
        }

        // VALIDAR PORCIONES

        int porciones;

        try {

            porciones = Integer.parseInt(tporciones.getText().trim());

        } catch (NumberFormatException e) {

            advertir("Ingresa el número de porciones.", tporciones);
            return;
        }

        if (porciones <= 0 || porciones > MAX_PORCIONES) {
            advertir("Las porciones deben estar entre 1 y 99.", tporciones);
            return;
        }

        // VALIDAR IMAGEN

        if (imagenSeleccionada == null) {

            advertir("Debes seleccionar una fotografía.", null);
            return;
        }

        if (!Imagen_Util.resolucionValida(imagenSeleccionada)) {

            advertir("La imagen debe tener una resolución mínima de 200x200 px.", null);
            return;
        }

        // COPIAR IMAGEN

        String rutaImagen = Imagen_Util.copiar(
                imagenSeleccionada,
                clave
        );

        if (rutaImagen == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo guardar la imagen.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // CREAR OBJETO RECETA

        String categoria = (String) ccategoria.getSelectedItem();

        if (categoria == null) {
            categoria = "";
        }

        Receta_Datos receta = new Receta_Datos(
                clave,
                nombre,
                categoria,
                ingredientes,
                preparacion,
                tiempo,
                porciones,
                rutaImagen
        );

        // GUARDAR EN EL CONTROLADOR

        Receta_Control.agregar(receta);

        JOptionPane.showMessageDialog(
                this,
                "¡La receta se agregó correctamente!",
                "Operación exitosa",
                JOptionPane.INFORMATION_MESSAGE
        );

        limpiarFormulario();
    }

    // ==============================
    // MENSAJES DE VALIDACIÓN
    // ==============================

    private void advertir(String mensaje, JComponent campo) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Verifica la información",
                JOptionPane.WARNING_MESSAGE
        );

        if (campo != null) {
            campo.requestFocusInWindow();
        }
    }

    // ==============================
    // LIMPIAR FORMULARIO
    // ==============================

    public void limpiarFormulario() {

        tclave.setText("");
        tnombre.setText("");

        ttiempo.setText("");
        tporciones.setText("");

        tingredientes.setText("");
        tpreparacion.setText("");

        ccategoria.setSelectedIndex(0);

        imagenSeleccionada = null;

        foto.setIcon(null);
        foto.setText("Selecciona una fotografía");

        fileChooser.setSelectedFile(null);

        tclave.requestFocusInWindow();
    }

    // ==============================
    // OCULTAR BOTONES DE VISTA
    // ==============================

    public void ocultarBotonesDeVista(Container contenedor) {

        for (Component comp : contenedor.getComponents()) {

            if (comp instanceof JToggleButton) {

                comp.setVisible(false);

            } else if (comp instanceof Container) {

                ocultarBotonesDeVista((Container) comp);
            }
        }
    }
}