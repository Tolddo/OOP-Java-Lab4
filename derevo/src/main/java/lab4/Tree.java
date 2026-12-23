package lab4;

import javax.swing.*;
import java.awt.*;

public class Tree extends JPanel {
    public Tree() {
        setPreferredSize(new Dimension(600, 500));
        setBackground(Color.WHITE);
    }

    private void branch(Graphics2D g, int x, int y, double length, int angle, int level) {
        if (level == 0) {
            return;
        }

        double a = Math.toRadians(angle);
        int x2 = x + (int) Math.round(length * Math.cos(a));
        int y2 = y + (int) Math.round(length * Math.sin(a));

        if (level > 4) {
            g.setColor(new Color(112, 72, 43));
        } else {
            g.setColor(new Color(43, 145 - level * 14, 63));
        }
        g.setStroke(new BasicStroke(level));
        g.drawLine(x, y, x2, y2);

        // две ветки из одной точки
        branch(g, x2, y2, length * 0.74, angle - 26, level - 1);
        branch(g, x2, y2, length * 0.74, angle + 26, level - 1);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        branch(g, getWidth() / 2, getHeight() - 25, 125, -90, 10);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Фрактальное дерево");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Tree());
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
