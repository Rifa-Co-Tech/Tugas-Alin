import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import javax.swing.*;

/**
 * Mini Project Aljabar Linear
 * Visualisasi Transformasi Linear 2D pada Objek Koordinat
 * 
 * Fitur:
 * - Translasi (dx, dy)
 * - Rotasi (θ derajat)
 * - Scaling (sx, sy)
 * 
 * Teknologi: Java Swing + Java2D
 * Objek awal: lingkaran di koordinat (100, 100)
 */
public class TransformasiLinear extends JFrame {

    private CanvasPanel canvas;
    private JTextField txField, tyField, rotField, sxField, syField;

    public TransformasiLinear() {
        setTitle("Visualisasi Transformasi Linear 2D");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // panel utama
        canvas = new CanvasPanel();
        add(canvas, BorderLayout.CENTER);

        // panel kontrol
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(5, 2, 10, 10));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Input Transformasi"));

        // translasi
        controlPanel.add(new JLabel("Translasi dx:"));
        txField = new JTextField("0");
        controlPanel.add(txField);

        controlPanel.add(new JLabel("Translasi dy:"));
        tyField = new JTextField("0");
        controlPanel.add(tyField);

        // rotasi
        controlPanel.add(new JLabel("Rotasi (derajat):"));
        rotField = new JTextField("0");
        controlPanel.add(rotField);

        // skala
        controlPanel.add(new JLabel("Skala sx:"));
        sxField = new JTextField("1.0");
        controlPanel.add(sxField);

        controlPanel.add(new JLabel("Skala sy:"));
        syField = new JTextField("1.0");
        controlPanel.add(syField);

        // tombol transformasi
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnTransform = new JButton("Terapkan Transformasi");
        JButton btnReset = new JButton("Reset");
        buttonPanel.add(btnTransform);
        buttonPanel.add(btnReset);

        // event tombol
        btnTransform.addActionListener(e -> applyTransform());
        btnReset.addActionListener(e -> canvas.resetObject());

        // panel bawah
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(controlPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void applyTransform() {
        try {
            double dx = Double.parseDouble(txField.getText());
            double dy = Double.parseDouble(tyField.getText());
            double deg = Math.toRadians(Double.parseDouble(rotField.getText()));
            double sx = Double.parseDouble(sxField.getText());
            double sy = Double.parseDouble(syField.getText());

            canvas.transform(dx, dy, deg, sx, sy);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Input harus berupa angka!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TransformasiLinear().setVisible(true);
        });
    }

    // Panel gambar
    class CanvasPanel extends JPanel {
        private Shape objek;
        private AffineTransform transform;
        private int startX = 100;
        private int startY = 100;

        public CanvasPanel() {
            setBackground(Color.WHITE);
            objek = new Ellipse2D.Double(startX, startY, 80, 80); // lingkaran
            transform = new AffineTransform();
        }

        public void transform(double dx, double dy, double theta, double sx, double sy) {
            // Reset transformasi agar berurutan
            transform.translate(dx, dy);
            transform.rotate(theta, startX + 40, startY + 40);
            transform.scale(sx, sy);
            repaint();
        }

        public void resetObject() {
            transform = new AffineTransform();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // grid dan sumbu koordinat
            g2.setColor(new Color(230, 230, 230));
            for (int i = 0; i < getWidth(); i += 50)
                g2.drawLine(i, 0, i, getHeight());
            for (int j = 0; j < getHeight(); j += 50)
                g2.drawLine(0, j, getWidth(), j);

            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(0, getHeight()/2, getWidth(), getHeight()/2);
            g2.drawLine(getWidth()/2, 0, getWidth()/2, getHeight());

            // gambar objek awal
            g2.setColor(Color.BLUE);
            g2.fill(objek);

            // gambar objek setelah transformasi
            g2.setColor(new Color(200, 0, 0, 150));
            Shape transformed = transform.createTransformedShape(objek);
            g2.fill(transformed);

            // label posisi
            g2.setColor(Color.BLACK);
            g2.drawString("Objek Awal (biru) di (100,100)", 20, 20);
            g2.drawString("Objek Hasil Transformasi (merah)", 20, 40);
        }
    }
}
