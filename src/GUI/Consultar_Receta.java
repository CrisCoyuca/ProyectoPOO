package GUI;

import Control.Receta_Control;
import Modelo.Receta_Datos;

import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import java.awt.*;

public class Consultar_Receta extends JFrame {

    // =================================
    // DECLARACIÓN DE COMPONENTES
    // =================================

    JLabel titulo, subtitulo, lclave, icono;
    JTextField tclave;
    JButton consultar, cancelar;

    // =================================
    // COLORES DEL SISTEMA
    // =================================

    private final Color AZUL = new Color(25, 42, 70);
    private final Color AZUL_CLARO = new Color(38, 65, 105);
    private final Color TURQUESA = new Color(0, 184, 169);
    private final Color BLANCO = Color.WHITE;
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color GRIS = new Color(210, 219, 230);

    // =================================
    // VALIDACIONES
    // =================================

    private static final String PATRON_CLAVE = "[A-Za-z0-9_-]{2,10}";
    private static final int MAX_CLAVE = 10;

    // =================================
    // CONSTRUCTOR
    // =================================

    public Consultar_Receta() {

        setTitle("Consultar receta | Sistema de recetas");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        FondoPanel fondo = new FondoPanel();
        fondo.setLayout(null);

        setContentPane(fondo);

        componentes();

        setVisible(true);
    }

    // =================================
    // CREACIÓN DE COMPONENTES
    // =================================

    public void componentes() {

        JPanel fondo = (JPanel) getContentPane();

        // ENCABEZADO

        titulo = new JLabel("CONSULTAR RECETA");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        titulo.setForeground(BLANCO);
        titulo.setBounds(35, 25, 500, 35);

        subtitulo = new JLabel(
                "Encuentra fácilmente una receta registrada en el sistema."
        );

        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(215, 225, 240));
        subtitulo.setBounds(38, 62, 520, 25);

        fondo.add(titulo);
        fondo.add(subtitulo);

        // =================================
        // TARJETA DE BÚSQUEDA
        // =================================

        JPanel tarjeta = new JPanel();

        tarjeta.setLayout(null);
        tarjeta.setBackground(BLANCO);

        tarjeta.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 228, 238), 1
                )
        );

        tarjeta.setBounds(55, 115, 475, 210);

        fondo.add(tarjeta);

        // ICONO

        icono = new JLabel("⌕", SwingConstants.CENTER);

        icono.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 48));
        icono.setForeground(TURQUESA);
        icono.setBounds(190, 5, 95, 55);

        tarjeta.add(icono);

        // TEXTO PRINCIPAL

        JLabel mensaje = new JLabel(
                "Busca una receta por su clave"
        );

        mensaje.setFont(new Font("Segoe UI", Font.BOLD, 17));
        mensaje.setForeground(AZUL);
        mensaje.setHorizontalAlignment(SwingConstants.CENTER);
        mensaje.setBounds(40, 60, 395, 30);

        tarjeta.add(mensaje);

        // ETIQUETA

        lclave = new JLabel("Clave de la receta");

        lclave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lclave.setForeground(TEXTO);
        lclave.setBounds(45, 100, 200, 22);

        tarjeta.add(lclave);

        // CAMPO DE TEXTO

        tclave = new JTextField();

        tclave.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tclave.setForeground(TEXTO);

        tclave.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(GRIS),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );

        tclave.setBounds(45, 125, 240, 35);

        limitarClave();

        tarjeta.add(tclave);

        // BOTÓN CONSULTAR

        consultar = new JButton("BUSCAR");

        consultar.setBounds(300, 125, 130, 35);

        consultar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        consultar.setForeground(BLANCO);
        consultar.setBackground(TURQUESA);

        consultar.setFocusPainted(false);
        consultar.setBorderPainted(false);
        consultar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efecto al pasar el cursor

        consultar.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                consultar.setBackground(new Color(0, 150, 140));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                consultar.setBackground(TURQUESA);
            }
        });

        consultar.addActionListener(e -> buscar());

        tarjeta.add(consultar);

        // BOTÓN CANCELAR

        cancelar = new JButton("CERRAR");

        cancelar.setBounds(190, 340, 120, 35);

        cancelar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cancelar.setForeground(BLANCO);
        cancelar.setBackground(AZUL_CLARO);

        cancelar.setFocusPainted(false);
        cancelar.setBorderPainted(false);
        cancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        cancelar.addActionListener(e -> dispose());

        fondo.add(cancelar);

        // PERMITIR BÚSQUEDA CON ENTER

        getRootPane().setDefaultButton(consultar);
    }

    // =================================
    // VALIDACIÓN DE LA CLAVE
    // =================================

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

                if (texto != null &&
                        texto.matches("[A-Za-z0-9_-]+") &&
                        fb.getDocument().getLength() + texto.length() <= MAX_CLAVE) {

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

                if (resultado.matches("[A-Za-z0-9_-]*") &&
                        resultado.length() <= MAX_CLAVE) {

                    super.replace(fb, offset, length, texto, attrs);
                }
            }
        });
    }

    // =================================
    // BUSCAR RECETA
    // =================================

    public void buscar() {

        String clave = tclave.getText().trim();

        // VALIDAR CAMPO VACÍO

        if (clave.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingresa la clave de la receta que deseas consultar.",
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
                    "La clave debe tener entre 2 y 10 caracteres.\n"
                    + "Solo se permiten letras, números, guion y guion bajo.",
                    "Clave inválida",
                    JOptionPane.WARNING_MESSAGE
            );

            tclave.requestFocusInWindow();

            return;
        }

        // BUSCAR EN EL CONTROLADOR

        Receta_Datos receta = Receta_Control.buscar(clave);

        // VERIFICAR RESULTADO

        if (receta == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se encontró ninguna receta con la clave: " + clave,
                    "Receta no encontrada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            tclave.requestFocusInWindow();

            tclave.selectAll();

            return;
        }

        // ABRIR DETALLE DE LA RECETA

        new Detalle_Receta(receta);
    }

    // =================================
    // FONDO DEGRADADO
    // =================================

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