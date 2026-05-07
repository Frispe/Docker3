import javax.swing.*;
public class Calculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Calc");
        JButton button = new JButton("Нажми меня");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(button);
        frame.setSize(300, 200);
        frame.setVisible(true);
    }
}