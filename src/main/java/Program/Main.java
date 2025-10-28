package Program;

import java.util.Arrays;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    private static JTextArea outputArea;
    private static JTextField[][] inputFields;

//    numbers[0] = new int[]{2, 4, 3};
//    numbers[1] = new int[]{1, 8, 5};
//    numbers[2] = new int[]{7, 0, 6};

    public static void main(String[] args) {
        createGUI();
    }
    private static void createGUI() {
        JFrame frame = new JFrame("Пятнашки");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(4, 3, 5, 5));
        inputFields = new JTextField[4][3];

        int[][] numbers = new int[3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 8, 5};
        numbers[2] = new int[]{7, 0, 6};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inputFields[i][j] = new JTextField("0");
                inputPanel.add(inputFields[i][j]);
                inputFields[i][j].setText(String.valueOf(numbers[i][j]));
            }
        }

        JPanel paramPanel = new JPanel(new FlowLayout());
        paramPanel.add(new JLabel("Коэф. глубины:"));
        JTextField layerkField = new JTextField("1", 5);
        paramPanel.add(layerkField);
        paramPanel.add(new JLabel("Коэф. значений:"));
        JTextField errorkField = new JTextField("1", 5);
        paramPanel.add(errorkField);

        inputFields[3][0] = layerkField;
        inputFields[3][1] = errorkField;

        JButton startButton = new JButton("Решить");
        startButton.addActionListener(new SolveButtonListener());

        outputArea = new JTextArea(20, 30);
        outputArea.setEditable(false);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(inputPanel, BorderLayout.NORTH);
        northPanel.add(paramPanel, BorderLayout.SOUTH);

        frame.add(northPanel, BorderLayout.NORTH);
        frame.add(startButton, BorderLayout.CENTER);
        frame.add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static class SolveButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() {
                    solvePuzzle();
                    return null;
                }
            }.execute();
        }
    }
    private static void solvePuzzle() {
        try {
            TreeNode.Flush();

            TreeNode.layerk = Integer.parseInt(inputFields[3][0].getText());
            TreeNode.errork = Integer.parseInt(inputFields[3][1].getText());

            outputArea.setText("");
            int[][] numbers = new int[3][3];
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    numbers[i][j] = Integer.parseInt(inputFields[i][j].getText());
                }
            }

            TreeNode root = new TreeNode(numbers);
            root.CalcFunction();

            boolean valid = false;
            boolean found = false;
            int counter = 0;
            while (!found) {
                Object[] elements = TreeNode.estimate.toArray();
                Arrays.sort(elements);
                outputArea.append("Количество элементов дерева поиска решений: " + elements.length + "\n");

                while (!valid) {
                    TreeNode temp = (TreeNode) elements[counter];
                    boolean[] info = temp.CheckRepeat();

                    if (temp.СheckErrors() == 0) {
                        outputArea.append("Решение найдено!!!\n");
                        found = true;
                        valid = true;
                    }else if (!(info[0] || info[1] || info[2] || info[3])) {
                        counter++;
                    }else {
                        TreeNode newChild = new TreeNode(temp);
                        outputArea.append(newChild.PrintNumbers());
                        valid = true;
                    }
                }

                valid = false;
                counter = 0;
            }
            outputArea.append("КПД " + (1 / (float) TreeNode.estimate.toArray().length * 100) + "%\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Ошибка ввода данных: " + ex.getMessage());
        }
    }
}