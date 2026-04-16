import javax.swing.*;

public class SimpleTest extends JFrame {
    private JLabel myLabel;
    private JButton actionButton;
    private JPanel mainPanel;

    public SimpleTest() {
        setContentPane(mainPanel);
        setTitle("Moja Aplikacja");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);

        actionButton.addActionListener(e -> {
            myLabel.setText("Witaj w Swing!");
        });
    }

    public static void main(String[] args) {
        new SimpleTest();
    }
}
