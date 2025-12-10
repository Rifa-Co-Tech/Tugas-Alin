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
 * Sistem koordinat:
 * - Titik (0,0) di tengah kanvas
 * - Sumbu X positif ke kanan
 * - Sumbu Y positif ke atas (dibalik dari default Java)
 */
public class TransformasiLinear extends JFrame {

    private CanvasPanel canvas;
    private JTextField txField, tyField, rotField, sxField, syField;

    public TransformasiLinear() {
        setTitle("Visualisasi Transformasi Linear 2D");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // panel utama
        canvas = new CanvasPanel();
        add(canvas, BorderLayout.CENTER);

        // panel kontrol
        JPanel controlPanel = new JPanel(new GridLayout(5, 2, 10, 10));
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
        SwingUtilities.invokeLater(() -> new TransformasiLinear().setVisible(true));
    }

    // Panel gambar
    class CanvasPanel extends JPanel {
        private Shape objek;
        private AffineTransform transform;

        public CanvasPanel() {
            setBackground(Color.WHITE);
            objek = new Ellipse2D.Double(-40, -40, 80, 80); // lingkaran pusat di (0,0)
            transform = new AffineTransform();
        }

        public void transform(double dx, double dy, double theta, double sx, double sy) {
            // urutan transformasi
            transform.translate(dx, dy);
            transform.rotate(theta);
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

            int width = getWidth();
            int height = getHeight();

            // Pindahkan (0,0) ke tengah dan balik sumbu Y
            g2.translate(width / 2, height / 2);
            g2.scale(1, -1);

            // Gambar grid
            g2.setStroke(new BasicStroke(1f));
            g2.setColor(new Color(230, 230, 230));
            for (int i = -width / 2; i <= width / 2; i += 50)
                g2.drawLine(i, -height / 2, i, height / 2);
            for (int j = -height / 2; j <= height / 2; j += 50)
                g2.drawLine(-width / 2, j, width / 2, j);

            // Gambar sumbu X dan Y
            g2.setColor(Color.GRAY);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(-width / 2, 0, width / 2, 0);  // sumbu X
            g2.drawLine(0, -height / 2, 0, height / 2); // sumbu Y

            // Gambar objek asli (biru)
            g2.setColor(new Color(0, 100, 255, 120));
            g2.fill(objek);

            // Gambar hasil transformasi (merah)
            g2.setColor(new Color(255, 0, 0, 180));
            Shape hasil = transform.createTransformedShape(objek);
            g2.fill(hasil);

            // Balik lagi supaya teks normal (nggak terbalik)
            g2.scale(1, -1);
            g2.setColor(Color.BLACK);
            g2.drawString("Titik pusat (0,0)", 10 - width / 2, height / 2 - 20);
            g2.drawString("Objek biru = posisi awal, merah = hasil transformasi", 10 - width / 2, height / 2 - 40);
        }
    }
}
