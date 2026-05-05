import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AbajurInterativo extends JPanel {

    private boolean ligado = false;

    public AbajurInterativo() {
        // Interação de clique
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ligado = !ligado;
                repaint(); // Redesenha a tela com o novo estado
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centroX = getWidth() / 2;

        // 1. FUNDO DINÂMICO (Fica levemente mais claro quando a luz liga)
        if (ligado) {
            g2d.setColor(new Color(45, 45, 50));
        } else {
            g2d.setColor(new Color(20, 20, 25));
        }
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // 2. EFEITO DE LUZ 
        if (ligado) {
            float[] dist = {0.0f, 0.5f, 1.0f};
            Color[] colors = {
                new Color(255, 255, 200, 150), 
                new Color(255, 240, 150, 50), 
                new Color(255, 255, 255, 0)
            };
            RadialGradientPaint luzAmbiente = new RadialGradientPaint(
                new Point(centroX, 250), 350, dist, colors
            );
            g2d.setPaint(luzAmbiente);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }

        // 3. HASTE E PÉ 
        GradientPaint metal = new GradientPaint(centroX - 20, 0, new Color(100, 100, 100), 
                                                centroX + 20, 0, new Color(50, 50, 55));
        g2d.setPaint(metal);
        g2d.fillRect(centroX - 10, 250, 20, 180); // Haste fina
        g2d.fillOval(centroX - 60, 420, 120, 30);  // Base arredondada

        // 4. CÚPULA 
        Path2D cupula = new Path2D.Double();
        cupula.moveTo(centroX - 100, 250);
        cupula.lineTo(centroX + 100, 250);
        cupula.lineTo(centroX + 150, 100);
        cupula.lineTo(centroX - 150, 100);
        cupula.closePath();

        if (ligado) {
            g2d.setPaint(new GradientPaint(0, 100, new Color(255, 240, 180), 0, 250, new Color(255, 200, 50)));
        } else {
            g2d.setPaint(new GradientPaint(0, 100, new Color(80, 80, 85), 0, 250, new Color(50, 50, 55)));
        }
        g2d.fill(cupula);
        
        g2d.setColor(new Color(0, 0, 0, 100)); // Contorno suave
        g2d.setStroke(new BasicStroke(3));
        g2d.draw(cupula);

        // 5. MENSAGEM
        g2d.setFont(new Font("Arial", Font.ITALIC, 14));
        g2d.setColor(ligado ? Color.YELLOW : Color.GRAY);
        String txt = ligado ? "LUZ LIGADA" : "CLIQUE PARA LIGAR";
        g2d.drawString(txt, centroX - 60, 480);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Abajur Interativo");
        frame.add(new AbajurInterativo());
        frame.setSize(600, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}