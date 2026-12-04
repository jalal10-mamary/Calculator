import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Stack;
class Main {
    public static int prec(char c) {
        if (c == '+' || c == '-')
            return 1;
        else if (c == '/' || c == '*' || c == '%')
            return 2;
        else
            return 3;
    }

    public static String toPostfix(String s) {
        Stack<Character> operators = new Stack<>();
        StringBuilder output = new StringBuilder();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                number.append(c);
            } else if (c == '-' && (i == 0 || s.charAt(i - 1) == '(')) {
                number.append(c);
            } else {
                output.append(number);
                output.append(" ");
                number.setLength(0);
                if (c == '(') {
                    operators.push(c);
                } else if (c == ')') {
                    while (!operators.empty() && operators.peek() != '(') {
                        output.append(operators.peek());
                        output.append(" ");
                        operators.pop();
                    }
                    operators.pop();
                } else {
                    if (operators.empty()) {
                        operators.push(c);
                    } else {
                        while (!operators.empty() && operators.peek() != '(' && prec(operators.peek()) >= prec(c)) {
                            output.append(operators.peek());
                            operators.pop();
                            output.append(" ");
                        }
                        operators.push(c);
                    }
                }
            }
        }

        output.append(number);
        output.append(" ");
        while (!operators.empty()) {
            output.append(operators.pop());
            output.append(" ");
        }
        return output.toString();
    }

    public static String postfix(String s) {
        Stack<Double> number = new Stack<>();
        String[] arr = s.trim().split("\\s+");
        for (int i = 0; i < arr.length; i++) {
            String cur = arr[i];
            if (cur.equals("%") || cur.equals("/") || cur.equals("*") || cur.equals("-") || cur.equals("+")) {
                double first_number = number.pop();
                double second_number = number.pop();
                if (cur.equals("/") || cur.equals("%")) {
                    if (first_number == 0) {
                        return "Error";
                    } else {
                        if (cur.equals("/"))
                            number.push(second_number / first_number);
                        else
                            number.push(second_number % first_number);
                    }

                } else if (cur.equals("*")) {
                    number.push(second_number * first_number);
                } else if (cur.equals("+")) {
                    number.push(second_number + first_number);
                } else {
                    number.push(second_number - first_number);
                }
            } else {
                number.push(Double.parseDouble(cur));
            }
        }

        double result = number.pop();
        if (result == (long) result)
            return String.valueOf((long) result);
        else
            return String.valueOf(result);
    }

    public static String calculate(String s) {
        String post = toPostfix(s);
        return postfix(post);
    }

    public static void border(JButton but) {
        but.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                but.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
            }

            public void mouseExited(MouseEvent e) {
                but.setBorder(null);
            }
        });
    }

    public static void Interface() {
        JFrame calc = new JFrame("Calculator");
        calc.setSize(300, 500);
        calc.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        calc.setLocationRelativeTo(null);
        calc.setLayout(new BorderLayout());
        calc.setResizable(false);
        JPanel pan1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        JTextField field = new JTextField();
        field.setEditable(false);
        field.setFont(new Font("Arial", Font.BOLD, 18));
        field.setForeground(new Color(255, 255, 255));
        field.setBackground(new Color(0, 0, 0));
        field.setCaretColor(Color.WHITE);
        field.setBorder(null);
        pan1.setBackground(new Color(0, 0, 0));
        field.setPreferredSize(new Dimension(280, 40));
        pan1.add(field);
        calc.add(pan1, BorderLayout.NORTH);
        JPanel pan2 = new JPanel(new GridLayout(5, 4, 4, 4));
        JButton equal = new JButton("=");
        String[] arr = {"%", "(", ")", "/", "7", "8", "9", "*", "4", "5", "6", "-", "1", "2", "3", "+"};
        for (int i = 0; i < arr.length; i++) {
            JButton but = new JButton(arr[i]);
            but.setFont(new Font("Arial", Font.BOLD, 20));
            but.addActionListener(e -> {

                if (e.getActionCommand().equals("/") || e.getActionCommand().equals("*") || e.getActionCommand().equals("%") || e.getActionCommand().equals("-") || e.getActionCommand().equals("+")) {
                    if (!field.getText().isEmpty()) {
                        if (field.getText().charAt(field.getText().length() - 1) == '+' || field.getText().charAt(field.getText().length() - 1) == '-' || field.getText().charAt(field.getText().length() - 1) == '*' || field.getText().charAt(field.getText().length() - 1) == '/' || field.getText().charAt(field.getText().length() - 1) == '%') {
                            field.setText(field.getText());

                        } else {
                            field.setText(field.getText() + e.getActionCommand());
                            equal.setEnabled(true);
                        }
                    } else {
                        if (e.getActionCommand().equals("/") || e.getActionCommand().equals("*") || e.getActionCommand().equals("%")  || e.getActionCommand().equals("+")) {
                            field.setText(null);
                        }
                        else{
                            field.setText(field.getText() + e.getActionCommand());
                            equal.setEnabled(true);
                        }

                    }
                }
                else {
                    field.setText(field.getText() + e.getActionCommand());
                    equal.setEnabled(true);
                }
            });
            if (arr[i].equals("%") || arr[i].equals("(") || arr[i].equals(")") || arr[i].equals("/") || arr[i].equals("*") || arr[i].equals("-") || arr[i].equals("+"))
                but.setForeground(new Color(14, 174, 14));
            else
                but.setForeground(new Color(255, 255, 255));
            but.setFocusPainted(false);
            but.setBackground(new Color(44, 44, 44));
            but.setBorder(null);
            border(but);
            pan2.add(but);
        }
        JButton C = new JButton("C");
        C.setFont(new Font("Arial", Font.BOLD, 20));
        C.addActionListener(e -> {
            field.setText(null);
            equal.setEnabled(true);
        });
        C.setForeground(new Color(255, 69, 0));
        C.setFocusPainted(false);
        C.setBackground(new Color(44, 44, 44));
        C.setBorder(null);
        border(C);
        pan2.add(C);
        JButton zero = new JButton("0");
        zero.setFont(new Font("Arial", Font.BOLD, 20));
        zero.addActionListener(e -> {
            field.setText(field.getText() + "0");
            equal.setEnabled(true);
        });
        zero.setForeground(new Color(255, 255, 255));
        zero.setFocusPainted(false);
        zero.setBackground(new Color(44, 44, 44));
        zero.setBorder(null);
        border(zero);
        pan2.add(zero);
        JButton del = new JButton("Del");
        del.setFont(new Font("Arial", Font.BOLD, 18));
        del.addActionListener(e -> {
            String s = field.getText();
            if (s.length() > 0) {
                s = s.substring(0, s.length() - 1);
            }
            field.setText(s);
            equal.setEnabled(true);
        });
        del.setForeground(new Color(255, 69, 0));
        del.setFocusPainted(false);
        del.setBackground(new Color(44, 44, 44));
        del.setBorder(null);
        border(del);
        pan2.add(del);

        equal.setFont(new Font("Arial", Font.BOLD, 20));
        equal.addActionListener(e -> {
            if (field.getText().charAt(field.getText().length() - 1) == '+' || field.getText().charAt(field.getText().length() - 1) == '-' || field.getText().charAt(field.getText().length() - 1) == '*' || field.getText().charAt(field.getText().length() - 1) == '/' || field.getText().charAt(field.getText().length() - 1) == '%') {
                field.setText(field.getText());
            } else if (!field.getText().equals("")) {
                field.setText(calculate(field.getText()));
                equal.setEnabled(false);

            }
        });
        equal.setForeground(new Color(14, 174, 14));
        equal.setFocusPainted(false);
        equal.setBackground(new Color(44, 44, 44));
        equal.setBorder(null);
        border(equal);
        pan2.add(equal);
        pan2.setPreferredSize(new Dimension(200, 300));
        pan2.setBackground(new Color(44, 44, 44));
        calc.add(pan2, BorderLayout.SOUTH);
        JPanel pan3 = new JPanel();
        pan3.setBackground(new Color(0, 0, 0));
        calc.add(pan3, BorderLayout.CENTER);
        calc.setVisible(true);
    }

    public static void main(String[] args) {
        Interface();
    }
}