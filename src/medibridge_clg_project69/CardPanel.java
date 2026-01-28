package medibridge_clg_project69;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.Timer;

public class CardPanel extends JPanel {

    private int radius = 20;
    private int shadowSize = 8;
    private int lift = 0;
    private int targetLift = 0;

    public CardPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
        enableHover();
    }

    private void enableHover() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                targetLift = 8;
                animate();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                targetLift = 0;
                animate();
            }
        });
    }

    private void animate() {
        Timer timer = new Timer(15, null);
        timer.addActionListener(e -> {
            if (lift < targetLift) {
                lift++;
            } else if (lift > targetLift) {
                lift--;
            } else {
                timer.stop();
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        int x = shadowSize;
        int y = shadowSize - lift;
        int w = getWidth() - shadowSize * 2;
        int h = getHeight() - shadowSize * 2;

        // Shadow
        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillRoundRect(x, y + shadowSize, w, h, radius, radius);

        // Card background
        g2.setColor(getBackground());
        g2.fillRoundRect(x, y, w, h, radius, radius);

        g2.dispose();
        super.paintComponent(g);
    }
}
