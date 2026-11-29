package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        // mock data
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        // formulario
        MyTextField subjectField = new MyTextField("Materia", baseTheme);
        MyTextField gradeField = new MyTextField("Nota (0-100)", baseTheme);
        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);
        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);

        JLabel averageLabel = new JLabel("", SwingConstants.CENTER);
        averageLabel.setFont(baseTheme.font(Font.BOLD, 16));
        averageLabel.setForeground(baseTheme.primary());

        // promedio (se reutiliza en los tres botones)
        Runnable updateAverage = () -> {
            if (table.isEmpty()) {
                averageLabel.setText("No hay notas");
            } else {
                averageLabel.setText(String.format("Promedio: %.2f", table.getAverage()));
            }
        };
        updateAverage.run();

        addButton.addActionListener(e -> {
            String subject = subjectField.getText().trim();
            if (subject.isEmpty()) {
                JOptionPane.showMessageDialog(this, "La materia no puede estar vacía.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int grade;
            try {
                grade = Integer.parseInt(gradeField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La nota debe ser un número entero.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this, "La nota debe estar entre 0 y 100.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            table.addRow(new Object[] { subject, grade });
            subjectField.setText("");
            gradeField.setText("");
            updateAverage.run();
        });

        deleteButton.addActionListener(e -> {
            if (!table.removeSelectedRow()) {
                JOptionPane.showMessageDialog(this, "Selecciona una fila para borrar.",
                        "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            updateAverage.run();
        });

        averageButton.addActionListener(e -> updateAverage.run());

        // paneles del formulario
        MyPanel fieldsRow = new MyPanel(baseTheme, 10, new FlowLayout(FlowLayout.CENTER, 10, 0));
        fieldsRow.add(subjectField);
        fieldsRow.add(gradeField);

        MyPanel buttonsRow = new MyPanel(baseTheme, 10, new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonsRow.add(addButton);
        buttonsRow.add(deleteButton);
        buttonsRow.add(averageButton);

        MyPanel bottomPanel = new MyPanel(baseTheme, 10, new GridLayout(3, 1, 0, 10));
        bottomPanel.add(fieldsRow);
        bottomPanel.add(buttonsRow);
        bottomPanel.add(averageLabel);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
