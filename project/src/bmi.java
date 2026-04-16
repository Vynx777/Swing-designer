import javax.swing.*;
import java.awt.Color;

public class bmi extends JFrame {

    private JPanel mainPanel;
    private JButton submitButton;
    private JTextField weightField;
    private JTextField heightField;
    private JLabel resultLabel;

    public bmi() {
        setContentPane(mainPanel);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 300);
        setLocationRelativeTo(null);
        setVisible(true);

        submitButton.addActionListener(e -> {
            try {
                double heightCm = Double.parseDouble(heightField.getText());
                double weight = Double.parseDouble(weightField.getText());

                double heightM = heightCm / 100.0;

                double bmiValue = weight / (heightM * heightM);

                String resultText = String.format("Twoje BMI wynosi: %.2f", bmiValue);
                resultLabel.setForeground(Color.BLACK);
                resultLabel.setText(resultText);

            } catch (NumberFormatException ex) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Wprowadź poprawne dane");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new bmi());
    }
}