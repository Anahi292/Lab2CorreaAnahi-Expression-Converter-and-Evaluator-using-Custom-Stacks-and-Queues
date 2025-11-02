package view;
import controller.PrefixPostfixNotation;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainWindow extends JFrame {

    private JTextField txtInfix;
    private JTextArea txtResult;
    private JButton btnConvert, btnEvaluate, btnPrefix;

    public MainWindow() {
        setTitle("INFIX TO POSTFIX & PREFIX CONVERTER");
        setSize(550, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(180, 210, 255));
        topPanel.add(new JLabel("INFIX EXPRESSION:"));
        txtInfix = new JTextField(25);
        topPanel.add(txtInfix);

        // BOTONES
        btnConvert = new JButton("Convert to Postfix");
        btnEvaluate = new JButton("Evaluate Postfix");
        btnPrefix = new JButton("Convert to Prefix");

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(200, 220, 255));
        buttonPanel.add(btnConvert);
        buttonPanel.add(btnEvaluate);
        buttonPanel.add(btnPrefix);

        //  RESULTADOS
        txtResult = new JTextArea();
        txtResult.setEditable(false);
        txtResult.setBackground(new Color(230, 240, 255));
        txtResult.setFont(new Font("Consolas", Font.PLAIN, 14));

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(txtResult), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        PrefixPostfixNotation controller = new PrefixPostfixNotation();

        // BOTON POSTFIJO
        btnConvert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String infix = txtInfix.getText();
                    String postfix = controller.convertToPostfix(infix);
                    txtResult.setText("POSTFIX EXPRESSION:\n" + postfix);
                } catch (Exception ex) {
                    txtResult.setText("ERROR: " + ex.getMessage());
                }
            }
        });

        // BOTON EVALUAR POSTFIJA
        btnEvaluate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String infix = txtInfix.getText();
                    String postfix = controller.convertToPostfix(infix);
                    String steps = controller.evaluatePostfixStepByStep(postfix);
                    txtResult.setText("POSTFIX EXPRESSION:\n" + postfix + "\n\n" + steps);
                } catch (Exception ex) {
                    txtResult.setText("ERROR: " + ex.getMessage());
                }
            }
        });

        // BOTON PREFIJO
        btnPrefix.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String infix = txtInfix.getText();
                    String prefix = controller.convertToPrefix(infix);
                    txtResult.setText("PREFIX EXPRESSION:\n" + prefix);
                } catch (Exception ex) {
                    txtResult.setText("ERROR: " + ex.getMessage());
                }
            }
        });
    }
}
