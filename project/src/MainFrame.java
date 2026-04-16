import javax.swing.*;

public class MainFrame extends JFrame {
    private JPanel mainPanel; // To pole musi mieć 'field name' w Designerze
    private JButton submitButton;
    private JPanel panel1;

    public MainFrame() {
        setContentPane(mainPanel);
        setTitle("Moja Aplikacja");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);

        submitButton.addActionListener(e -> {
            System.out.println("Kliknięto przycisk!");
        });
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}