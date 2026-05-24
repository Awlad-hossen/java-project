package signup;
import javax.swing.*;
        import java.awt.*;
        import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CurrencyConverter extends JFrame implements ActionListener {

    JLabel titleLabel, amountLabel, fromLabel, toLabel, resultLabel;
    JTextField amountField;
    JComboBox<String> fromCurrency, toCurrency;
    JButton convertButton;

    // Currency names
    String[] currencies = {"USD", "BDT", "EUR", "GBP", "INR", "JPY"};

    // Sample exchange rates relative to USD
    double[] rates = {1.0, 117.0, 0.92, 0.79, 83.0, 157.0};

    public CurrencyConverter() {

        setTitle("Currency Converter");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        titleLabel = new JLabel("Currency Converter");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBounds(90, 20, 250, 30);
        add(titleLabel);

        amountLabel = new JLabel("Enter Amount:");
        amountLabel.setBounds(40, 80, 120, 25);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(160, 80, 150, 25);
        add(amountField);

        fromLabel = new JLabel("From:");
        fromLabel.setBounds(40, 130, 100, 25);
        add(fromLabel);

        fromCurrency = new JComboBox<>(currencies);
        fromCurrency.setBounds(160, 130, 150, 25);
        add(fromCurrency);

        toLabel = new JLabel("To:");
        toLabel.setBounds(40, 180, 100, 25);
        add(toLabel);

        toCurrency = new JComboBox<>(currencies);
        toCurrency.setBounds(160, 180, 150, 25);
        add(toCurrency);

        convertButton = new JButton("Convert");
        convertButton.setBounds(130, 230, 120, 35);
        convertButton.addActionListener(this);
        add(convertButton);

        resultLabel = new JLabel("Result: ");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setBounds(40, 280, 300, 25);
        add(resultLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            double amount = Double.parseDouble(amountField.getText());

            int fromIndex = fromCurrency.getSelectedIndex();
            int toIndex = toCurrency.getSelectedIndex();

            // Convert to USD first
            double usdAmount = amount / rates[fromIndex];

            // Convert USD to target currency
            double convertedAmount = usdAmount * rates[toIndex];

            resultLabel.setText(
                    "Result: " + String.format("%.2f", convertedAmount)
                            + " " + currencies[toIndex]);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid amount!");
        }
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}