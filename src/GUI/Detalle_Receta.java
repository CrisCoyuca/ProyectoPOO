package GUI;

import Archivos.Generador_PDF;
import Modelo.Receta_Datos;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Detalle_Receta extends JFrame {

    // =====================================
    // DECLARACIÓN DE COMPONENTES
    // =====================================

    JLabel nombre, info, clave, foto;
    JLabel lingredientes, lpreparacion;

    JTextArea tingredientes, tpreparacion;

    JScrollPane scrollIngredientes, scrollPreparacion;

    JButton descargar, imprimir, cerrar;

    Receta_Datos receta;

    // =====================================
    // COLORES DEL SISTEMA
    // =====================================

    private final Color AZUL = new Color(25, 42, 70);
    private final Color AZUL_CLARO = new Color(38, 65, 105);
    private final Color TURQUESA = new Color(0, 184, 169);

    private final Color BLANCO = Color.WHITE;
    private final Color FONDO = new Color(238, 243, 249);
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color GRIS = new Color(215, 223, 233);

    private final Font FUENTE = new Font("Segoe UI", Font.PLAIN, 14);

    // =====================================
    // CONSTRUCTOR
    // =====================================

    public Detalle_Receta(Receta_Datos receta) {

        this.receta = receta;

        setTitle("Detalle de receta | Recetario");
        setSize(1050, 760);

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

        // =====================================
        // ENCABEZADO
        // =====================================

        JLabel encabezado = new JLabel("DETALLE DE LA RECETA");

        encabezado.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );

        encabezado.setForeground(BLANCO);

        encabezado.setBounds(30, 20, 650, 35);

        fondo.add(encabezado);

        JLabel subtitulo = new JLabel(
                "Conoce los ingredientes y el proceso de preparación."
        );

        subtitulo.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitulo.setForeground(new Color(215, 225, 240));

        subtitulo.setBounds(33, 57, 650, 25);

        fondo.add(subtitulo);

        // =====================================
        // NOMBRE DE LA RECETA
        // =====================================

        JPanel panelNombre = crearPanel();

        panelNombre.setBounds(25, 105, 980, 85);

        fondo.add(panelNombre);

        nombre = new JLabel(
                "<html><div style='text-align:center;'>"
                + receta.getNombre()
                + "</div></html>",
                SwingConstants.CENTER
        );

        nombre.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );

        nombre.setForeground(AZUL);

        nombre.setBounds(15, 10, 950, 40);

        panelNombre.add(nombre);

        clave = new JLabel(
                "CLAVE: " + receta.getClave()
        );

        clave.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        clave.setForeground(TURQUESA);

        clave.setHorizontalAlignment(SwingConstants.CENTER);

        clave.setBounds(15, 52, 950, 20);

        panelNombre.add(clave);

        // =====================================
        // PANEL IZQUIERDO
        // =====================================

        JPanel panelIzquierdo = crearPanel();

        panelIzquierdo.setBounds(25, 210, 450, 440);

        fondo.add(panelIzquierdo);

        JLabel tituloFoto = crearTitulo(
                "FOTOGRAFÍA DEL PLATILLO"
        );

        tituloFoto.setBounds(20, 15, 410, 25);

        panelIzquierdo.add(tituloFoto);

        // FOTOGRAFÍA

        foto = new JLabel(
                "Sin imagen disponible",
                SwingConstants.CENTER
        );

        foto.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        foto.setForeground(new Color(120, 135, 155));

        foto.setBackground(new Color(244, 247, 251));

        foto.setOpaque(true);

        foto.setBounds(25, 55, 400, 235);

        foto.setBorder(
                BorderFactory.createLineBorder(GRIS, 2)
        );

        cargarImagen();

        panelIzquierdo.add(foto);

        // =====================================
        // INFORMACIÓN DE LA RECETA
        // =====================================

        JLabel tituloInfo = crearTitulo(
                "INFORMACIÓN GENERAL"
        );

        tituloInfo.setBounds(20, 310, 410, 25);

        panelIzquierdo.add(tituloInfo);

        // CATEGORÍA

        JLabel categoria = new JLabel(
                "Categoría: " + receta.getCategoria()
        );

        // TIEMPO

        JLabel tiempo = new JLabel(
                "Tiempo de cocción: "
                + receta.getTiempoCoccion() + " minutos"
        );

        // PORCIONES

        JLabel porciones = new JLabel(
                "Porciones: " + receta.getPorciones()
        );

        configurarInformacion(categoria);
        configurarInformacion(tiempo);
        configurarInformacion(porciones);

        categoria.setBounds(25, 345, 400, 25);
        tiempo.setBounds(25, 375, 400, 25);
        porciones.setBounds(25, 405, 400, 25);

        panelIzquierdo.add(categoria);
        panelIzquierdo.add(tiempo);
        panelIzquierdo.add(porciones);

        // =====================================
        // PANEL DERECHO
        // =====================================

        JPanel panelDerecho = crearPanel();

        panelDerecho.setBounds(495, 210, 510, 440);

        fondo.add(panelDerecho);

        // INGREDIENTES

        lingredientes = crearTitulo(
                "INGREDIENTES"
        );

        lingredientes.setBounds(20, 15, 460, 25);

        panelDerecho.add(lingredientes);

        tingredientes = crearArea(
                receta.getIngredientes()
        );

        scrollIngredientes = crearScroll(tingredientes);

        scrollIngredientes.setBounds(20, 45, 470, 145);

        panelDerecho.add(scrollIngredientes);

        // PREPARACIÓN

        lpreparacion = crearTitulo(
                "MODO DE PREPARACIÓN"
        );

        lpreparacion.setBounds(20, 205, 460, 25);

        panelDerecho.add(lpreparacion);

        tpreparacion = crearArea(
                receta.getPreparacion()
        );

        scrollPreparacion = crearScroll(tpreparacion);

        scrollPreparacion.setBounds(20, 235, 470, 185);

        panelDerecho.add(scrollPreparacion);

        // =====================================
        // BOTONES INFERIORES
        // =====================================

        descargar = crearBoton(
                "DESCARGAR PDF",
                TURQUESA,
                BLANCO
        );

        descargar.setBounds(495, 680, 165, 42);

        descargar.addActionListener(
                e -> descargarPdf()
        );

        fondo.add(descargar);

        imprimir = crearBoton(
                "IMPRIMIR",
                AZUL_CLARO,
                BLANCO
        );

        imprimir.setBounds(675, 680, 145, 42);

        imprimir.addActionListener(
                e -> imprimirReceta()
        );

        fondo.add(imprimir);

        cerrar = crearBoton(
                "CERRAR",
                BLANCO,
                AZUL
        );

        cerrar.setBounds(835, 680, 170, 42);

        cerrar.setBorder(
                BorderFactory.createLineBorder(BLANCO, 2)
        );

        cerrar.addActionListener(
                e -> dispose()
        );

        fondo.add(cerrar);
    }

    // =====================================
    // CARGAR FOTOGRAFÍA
    // =====================================

    private void cargarImagen() {

        String rutaImagen = receta.getRutaImagen();

        if (rutaImagen != null
                && !rutaImagen.isEmpty()
                && new File(rutaImagen).exists()) {

            ImageIcon icono = new ImageIcon(rutaImagen);

            if (icono.getIconWidth() > 0) {

                Image imagen = icono.getImage();

                Image escalada = imagen.getScaledInstance(
                        foto.getWidth(),
                        foto.getHeight(),
                        Image.SCALE_SMOOTH
                );

                foto.setIcon(new ImageIcon(escalada));

                foto.setText(null);
            }
        }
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

    private JLabel crearTitulo(String texto) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        etiqueta.setForeground(AZUL);

        return etiqueta;
    }

    private void configurarInformacion(JLabel etiqueta) {

        etiqueta.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        etiqueta.setForeground(TEXTO);
    }

    private JTextArea crearArea(String texto) {

        JTextArea area = new JTextArea(texto);

        area.setFont(FUENTE);

        area.setForeground(TEXTO);

        area.setBackground(new Color(248, 250, 253));

        area.setLineWrap(true);

        area.setWrapStyleWord(true);

        area.setEditable(false);

        area.setMargin(new Insets(10, 10, 10, 10));

        return area;
    }

    private JScrollPane crearScroll(JTextArea area) {

        JScrollPane scroll = new JScrollPane(area);

        scroll.setBorder(
                BorderFactory.createLineBorder(GRIS)
        );

        scroll.getVerticalScrollBar().setUnitIncrement(15);

        return scroll;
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
    // GENERAR Y DESCARGAR PDF
    // =====================================

    public void descargarPdf() {

        JFileChooser selector = new JFileChooser();

        selector.setDialogTitle("Guardar receta en PDF");

        selector.setSelectedFile(
                new File(receta.getClave() + ".pdf")
        );

        int resultado = selector.showSaveDialog(this);

        if (resultado != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File destino = selector.getSelectedFile();

        // AGREGAR EXTENSIÓN PDF

        if (!destino.getName().toLowerCase().endsWith(".pdf")) {

            destino = new File(
                    destino.getParentFile(),
                    destino.getName() + ".pdf"
            );
        }

        // GENERAR DOCUMENTO

        try {

            Generador_PDF.generar(receta, destino);

            JOptionPane.showMessageDialog(
                    this,
                    "¡El PDF se generó correctamente!\n\n"
                    + destino.getAbsolutePath(),
                    "Descarga exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo generar el PDF:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================
    // IMPRIMIR RECETA
    // =====================================

    public void imprimirReceta() {

        File temporal = null;

        try {

            temporal = File.createTempFile(
                    "receta_" + receta.getClave() + "_",
                    ".pdf"
            );

            Generador_PDF.generar(receta, temporal);

            if (!Desktop.isDesktopSupported()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No se encuentra disponible la función de impresión.",
                        "Impresión no disponible",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            Desktop escritorio = Desktop.getDesktop();

            if (escritorio.isSupported(Desktop.Action.PRINT)) {

                escritorio.print(temporal);

            } else if (escritorio.isSupported(Desktop.Action.OPEN)) {

                escritorio.open(temporal);

                JOptionPane.showMessageDialog(
                        this,
                        "El PDF se abrió correctamente.\n"
                        + "Puedes imprimirlo desde el visor.",
                        "Imprimir receta",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No hay una aplicación disponible para abrir el PDF.\n"
                        + temporal.getAbsolutePath(),
                        "Impresión no disponible",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (IOException | UnsupportedOperationException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo imprimir la receta:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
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