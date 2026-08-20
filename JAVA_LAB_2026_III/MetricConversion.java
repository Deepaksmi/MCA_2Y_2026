//EXERCISE 04 ------- JAVA


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MetricConversion extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField t1, t2;
    JButton b;

    MetricConversion() {

        l1 = new JLabel("Centimeter:");
        l2 = new JLabel("Inches:");

        t1 = new JTextField();
        t2 = new JTextField();

        b = new JButton("Convert");
        b.addActionListener(this);

        setLayout(new GridLayout(3, 2, 10, 10));

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(new JLabel(""));
        add(b);

        setTitle("Metric Conversion");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        double cm = Double.parseDouble(t1.getText());
        double inch = cm / 2.54;

        t2.setText(String.format("%.2f", inch));
    }

    public static void main(String[] args) {
        new MetricConversion();
    }
}