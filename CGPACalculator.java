package signup;

import javax.swing.*;
        import java.awt.*;
        import java.awt.event.*;

public class CGPACalculator extends JFrame implements ActionListener {

    JLabel titleLabel, resultLabel;
    JLabel[] subjectLabels;
    JTextField[] gradeFields, creditFields;
    JButton calculateButton, clearButton;

    int subjects = 5;

    public CGPACalculator() {

        setTitle("CGPA Calculator");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container c = getContentPane();
        c.setLayout(new GridLayout(subjects + 4, 3, 10, 10));

        titleLabel = new JLabel("CGPA Calculator", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        c.add(titleLabel);
        c.add(new JLabel(""));
        c.add(new JLabel(""));

        c.add(new JLabel("Subject"));
        c.add(new JLabel("Grade Point"));
        c.add(new JLabel("Credit"));

        subjectLabels = new JLabel[subjects];
        gradeFields = new JTextField[subjects];
        creditFields = new JTextField[subjects];

        for (int i = 0; i < subjects; i++) {
            subjectLabels[i] = new JLabel("Subject " + (i + 1));
            gradeFields[i] = new JTextField();
            creditFields[i] = new JTextField();

            c.add(subjectLabels[i]);
            c.add(gradeFields[i]);
            c.add(creditFields[i]);
        }

        calculateButton = new JButton("Calculate CGPA");
        clearButton = new JButton("Clear");

        calculateButton.addActionListener(this);
        clearButton.addActionListener(this);

        c.add(calculateButton);
        c.add(clearButton);

        resultLabel = new JLabel("CGPA: ", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));

        c.add(resultLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == calculateButton) {

            try {
                double totalPoints = 0;
                double totalCredits = 0;

                for (int i = 0; i < subjects; i++) {

                    double grade = Double.parseDouble(gradeFields[i].getText());
                    double credit = Double.parseDouble(creditFields[i].getText());

                    totalPoints += (grade * credit);
                    totalCredits += credit;
                }

                double cgpa = totalPoints / totalCredits;

                resultLabel.setText("CGPA: " + String.format("%.2f", cgpa));

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid numbers!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == clearButton) {

            for (int i = 0; i < subjects; i++) {
                gradeFields[i].setText("");
                creditFields[i].setText("");
            }

            resultLabel.setText("CGPA: ");
        }
    }

    public static void main(String[] args) {
        new CGPACalculator();
    }
}