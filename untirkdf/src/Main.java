import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main extends JFrame {
    private JTable table;
    private JLabel statusLabel;
    private JButton loadButton;
    public Main() {
        setTitle("Menedzer Zadan");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        table = new JTable(new DefaultTableModel(
                new Object[]{"ID", "Tytul", "Opis", "Zrobione"}, 0));
        statusLabel = new JLabel("Status: Oczekiwanie");
        loadButton = new JButton("Wczytaj Zadania");
        JButton addButton = new JButton("Dodaj Zadanie");
        JTextField titleField = new JTextField(12);
        JTextField descField = new JTextField(12);
        JPanel top = new JPanel();
        top.add(loadButton);
        top.add(new JLabel("Tytul:"));
        top.add(titleField);
        top.add(new JLabel("Opis:"));
        top.add(descField);
        top.add(addButton);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
        loadButton.addActionListener(e -> {
            statusLabel.setText("ladowanie danych");
            loadButton.setEnabled(false);
            new LoadTasksWorker(table, statusLabel, loadButton).execute();
        });
        addButton.addActionListener(e -> {
            Task task = new Task(
                    0,
                    titleField.getText(),
                    descField.getText(),
                    false
            );
            new AddTaskWorker(
                    task,
                    statusLabel,
                    () -> new LoadTasksWorker(table, statusLabel, loadButton).execute()
            ).execute();
        });
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
