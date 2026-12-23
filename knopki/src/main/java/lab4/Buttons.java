package lab4;

import javax.swing.*;
import java.awt.*;

public class Buttons extends JPanel {
    private int count = 0;
    private JLabel label = new JLabel("Нажатий: 0", JLabel.CENTER);

    public Buttons() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(320, 140));
        label.setFont(new Font("Arial", Font.PLAIN, 22));
        add(label, BorderLayout.CENTER);

        JButton click = new JButton("Нажать");
        JButton reset = new JButton("Сбросить");

        click.addActionListener(e -> {
            count++;
            label.setText("Нажатий: " + count);
        });

        reset.addActionListener(e -> {
            count = 0;
            label.setText("Нажатий: 0");
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 18));
        buttons.add(click);
        buttons.add(reset);
        add(buttons, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Кнопки");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Buttons());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
