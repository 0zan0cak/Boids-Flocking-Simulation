
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class FlockSimulation extends JPanel implements ActionListener, MouseMotionListener {

    List<Boid> flock;
    Vector2D predator;
    int width = 800;
    int height = 600;
    Timer timer;

    public FlockSimulation() {
        flock = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            flock.add(new Boid(width, height));
        }

        predator = new Vector2D(-100, -100);

        addMouseMotionListener(this);

        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(new Color(20, 25, 40));
        g2d.fillRect(0, 0, width, height);

        g2d.setColor(new Color(200, 200, 255));
        for (Boid b : flock) {
            int size = 6;
            g2d.fillOval((int) b.position.x, (int) b.position.y, size, size);

            // g2d.drawLine((int)b.position.x + size/2, (int)b.position.y + size/2, 
            //             (int)(b.position.x + size/2 - b.velocity.x * 3), 
            //             (int)(b.position.y + size/2 - b.velocity.y * 3));
        }

        g2d.setColor(Color.RED);
        g2d.fillOval((int) predator.x - 5, (int) predator.y - 5, 10, 10);

        g2d.setColor(new Color(255, 0, 0, 50));
        g2d.fillOval((int) predator.x - 100, (int) predator.y - 100, 200, 200);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (Boid b : flock) {
            b.edges(width, height);
            b.flee(predator);
            b.flock(flock);
            b.update();
        }
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        predator.x = e.getX();
        predator.y = e.getY();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Boids AI");
        FlockSimulation sim = new FlockSimulation();
        frame.add(sim);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
