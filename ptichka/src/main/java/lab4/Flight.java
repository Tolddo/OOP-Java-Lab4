package lab4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Flight extends JPanel {
    private int y = 180;
    private int speed = 0;
    private int passed = 0;
    private int x = 370;
    private int[] height = {180, 90, 240, 150, 270, 100, 210, 170};
    private boolean up = false;
    private Timer timer = new Timer(25, e -> moveBird());
    private String message = "Удерживай пробел для подъёма, отпусти для снижения";

    public Flight() {
        setPreferredSize(new Dimension(620, 400));
        setBackground(new Color(192, 230, 250));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && !up) {
                    if (!timer.isRunning()) {
                        start();
                    }
                    up = true;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    up = false;
                }
            }
        });
    }

    private void start() {
        y = 180;
        speed = 0;
        passed = 0;
        x = 370;
        message = "Облети все тучи";
        timer.start();
    }

    private void moveBird() {
        if (up) {
            speed = Math.max(speed - 1, -4);
        } else {
            speed = Math.min(speed + 1, 4);
        }
        y += speed;

        x -= 4;
        int cloud = x + passed * 310;
        int h = height[passed];
        boolean hit = Math.abs(cloud - 100) < 60 && Math.abs(h - y) < 39;
        if (y < 13 || y > 347 || hit) {
            message = "Игра окончена. Пробел - начать заново";
            timer.stop();
        } else if (cloud < 40) {
            passed++;
            if (passed == height.length) {
                message = "Маршрут пройден! Пробел - ещё раз";
                timer.stop();
            }
        }
        repaint();
    }

    private void drawCloud(Graphics g, int cx, int cy) {
        g.setColor(Color.GRAY);
        g.fillOval(cx - 50, cy - 15, 100, 40);
        g.fillOval(cx - 26, cy - 30, 52, 48);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillOval(83, y - 12, 34, 24);
        g.setColor(Color.RED);
        g.fillPolygon(new int[]{116, 126, 116}, new int[]{y - 4, y, y + 4}, 3);
        g.fillOval(82, up ? y - 12 : y, 18, 12);
        g.setColor(Color.BLACK);
        g.fillOval(106, y - 6, 5, 5);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(115, 175, 115));
        g.fillPolygon(new int[]{0, 150, 320}, new int[]{360, 260, 360}, 3);
        g.fillPolygon(new int[]{250, 450, 620}, new int[]{360, 240, 360}, 3);

        for (int i = 0; i < height.length; i++) {
            drawCloud(g, x + i * 310, height[i]);
        }
        drawBird(g);
        g.setColor(Color.DARK_GRAY);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Пройдено: " + passed + " / " + height.length, 15, 26);
        g.fillRect(0, 360, 620, 40);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.drawString(message, 15, 386);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Полёт над горами");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Flight game = new Flight();
        frame.add(game);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.requestFocusInWindow();
    }
}
