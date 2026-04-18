package javaGuiApp;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StatsGUI extends JFrame {

    private JTextField observationsField;
    private JPanel inputPanel;
    private JTextArea resultArea;
    private ArrayList<JTextField> midxFields = new ArrayList<>();
    private ArrayList<JTextField> freqFields = new ArrayList<>();
    private JButton computeButton;
    private JTable dataTable;
    private JScrollPane tableScroll;

    public StatsGUI() {
        setTitle("Grouped Data Statistics");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        observationsField = new JTextField(5);
        JButton createFieldsButton = new JButton("Create Fields");
        topPanel.add(new JLabel("Enter number of observations:"));
        topPanel.add(observationsField);
        topPanel.add(createFieldsButton);
        add(topPanel, BorderLayout.NORTH);

        inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(0, 2));
        add(new JScrollPane(inputPanel), BorderLayout.CENTER);

        resultArea = new JTextArea(10, 70);
        resultArea.setEditable(false);
        add(new JScrollPane(resultArea), BorderLayout.SOUTH);

        computeButton = new JButton("Compute");
        computeButton.addActionListener(e -> computeStatistics());

        createFieldsButton.addActionListener(e -> createInputFields());
    }

    private void createInputFields() {
        inputPanel.removeAll();
        midxFields.clear();
        freqFields.clear();

        int nob = Integer.parseInt(observationsField.getText());
        for (int i = 0; i < nob; i++) {
            JTextField midx = new JTextField(5);
            JTextField freq = new JTextField(5);
            inputPanel.add(new JLabel("Midx " + (i + 1) + ":"));
            inputPanel.add(midx);
            inputPanel.add(new JLabel("Frequency " + (i + 1) + ":"));
            inputPanel.add(freq);
            midxFields.add(midx);
            freqFields.add(freq);
        }

        inputPanel.add(computeButton);
        revalidate();
        repaint();
    }

    private void computeStatistics() {
        try {
            int nob = midxFields.size();
            float[] midx = new float[nob];
            float[] f = new float[nob];

            for (int i = 0; i < nob; i++) {
                midx[i] = Float.parseFloat(midxFields.get(i).getText());
                f[i] = Float.parseFloat(freqFields.get(i).getText());
            }

            float dif = midx[1] - midx[0];
            float[] lowerl = new float[nob];
            float[] upperl = new float[nob];
            float[] cf = new float[nob];
            float[] d = new float[nob];
            float[] fd = new float[nob];
            float[] fdsq = new float[nob];

            for (int i = 0; i < nob; i++) {
                lowerl[i] = midx[i] - (dif / 2);
                upperl[i] = midx[i] + (dif / 2);
            }

            int nd2 = nob / 2;
            float A = midx[nd2];

            cf[0] = f[0];
            for (int i = 0; i < nob; i++) {
                d[i] = (midx[i] - A) / dif;
                if (i > 0) cf[i] = cf[i - 1] + f[i];
                fd[i] = f[i] * d[i];
                fdsq[i] = f[i] * d[i] * d[i];
            }

            float sumf = 0, sumfd = 0, sumfdsq = 0;
            for (int i = 0; i < nob; i++) {
                sumf += f[i];
                sumfd += fd[i];
                sumfdsq += fdsq[i];
            }

            float mean = A + ((sumfd / sumf) * dif);

            float fb2 = sumf / 2;
            float mf = 0, m = 0, ml = 0;
            for (int i = 0; i < nob - 1; i++) {
                if (cf[i] < fb2 && cf[i + 1] >= fb2) {
                    mf = f[i + 1];
                    m = cf[i];
                    ml = lowerl[i + 1];
                    break;
                }
            }
            float median = ml + (((fb2 - m) / mf) * dif);

            float mol = 0, mof0 = 0, mof1 = 0, mof2 = 0;
            for (int i = 1; i < nob - 1; i++) {
                if (f[i] > f[i - 1] && f[i] > f[i + 1]) {
                    mol = lowerl[i];
                    mof1 = f[i];
                    mof0 = f[i - 1];
                    mof2 = f[i + 1];
                    break;
                }
            }
            float mode = mol + (((mof1 - mof0) / ((2 * mof1) - mof2 - mof0)) * dif);

            float fb4 = sumf / 4;
            float q1f = 0, q1m = 0, q1l = 0;
            for (int i = 0; i < nob - 1; i++) {
                if (cf[i] < fb4 && cf[i + 1] >= fb4) {
                    q1f = f[i + 1];
                    q1m = cf[i];
                    q1l = lowerl[i + 1];
                    break;
                }
            }
            float q1 = q1l + (((fb4 - q1m) / q1f) * dif);

            float f3b4 = (sumf * 3) / 4;
            float q3f = 0, q3m = 0, q3l = 0;
            for (int i = 0; i < nob - 1; i++) {
                if (cf[i] < f3b4 && cf[i + 1] >= f3b4) {
                    q3f = f[i + 1];
                    q3m = cf[i];
                    q3l = lowerl[i + 1];
                    break;
                }
            }
            float q3 = q3l + (((f3b4 - q3m) / q3f) * dif);

            double SD = Math.sqrt((sumfdsq / sumf) - Math.pow(sumfd / sumf, 2)) * dif;
            float Skb = (q3 - (2 * median) + q1) / (q3 - q1);

            // Show all data in a table
            String[] columns = {"Midx", "Freq", "Lower", "Upper", "d", "fd", "fd²", "cf"};
            Object[][] tableData = new Object[nob][8];
            for (int i = 0; i < nob; i++) {
                tableData[i][0] = midx[i];
                tableData[i][1] = f[i];
                tableData[i][2] = lowerl[i];
                tableData[i][3] = upperl[i];
                tableData[i][4] = String.format("%.2f", d[i]);
                tableData[i][5] = String.format("%.2f", fd[i]);
                tableData[i][6] = String.format("%.2f", fdsq[i]);
                tableData[i][7] = cf[i];
            }

            if (dataTable != null && tableScroll != null) {
                remove(tableScroll);
            }

            dataTable = new JTable(new DefaultTableModel(tableData, columns));
            tableScroll = new JScrollPane(dataTable);
            add(tableScroll, BorderLayout.EAST);

            resultArea.setText(String.format(
                "Mean = %.2f\nMedian = %.2f\nMode = %.2f\nSD = %.2f\nQ1 = %.2f\nQ2 = %.2f\nQ3 = %.2f\nSk = %.2f",
                mean, median, mode, SD, q1, median, q3, Skb
            ));

            revalidate();
            repaint();

        } catch (Exception ex) {
            resultArea.setText("Error: Please check your input values.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StatsGUI app = new StatsGUI();
            app.setVisible(true);
        });
    }
}
