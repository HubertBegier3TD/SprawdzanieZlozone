import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoadTasksWorker extends SwingWorker<List<Task>, Void> {

    private JTable table;
    private JLabel statusLabel;
    private JButton loadButton;
    private static final String URL = "jdbc:mysql://localhost:3306/task_manager?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";
    public LoadTasksWorker(JTable table, JLabel statusLabel, JButton loadButton) {
        this.table = table;
        this.statusLabel = statusLabel;
        this.loadButton = loadButton;
    }
    @Override
    protected List<Task> doInBackground() throws Exception {
        Thread.sleep(4000);
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT id, title, description, is_done FROM tasks";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                tasks.add(new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getInt("is_done") == 1
                ));
            }}
        return tasks;
    }
    @Override
    protected void done() {
        try {
            List<Task> tasks = get();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            for (Task t : tasks) {
                model.addRow(new Object[]{
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.isDone()
                });
            }
            statusLabel.setText("Gotowe. Wczytano " + tasks.size() + " zadań.");
        } catch (Exception e) {
            statusLabel.setText("BŁĄD: " + e.getMessage());
            e.printStackTrace();
        } finally {
            loadButton.setEnabled(true);
        }}
}
