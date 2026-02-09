import javax.swing.*;
import java.sql.*;

public class AddTaskWorker extends SwingWorker<Boolean, Void> {

    private Task task;
    private JLabel statusLabel;
    private Runnable refresh;

    private static final String URL = "jdbc:mysql://localhost:3306/task_manager";
    private static final String USER = "root";
    private static final String PASS = "";

    public AddTaskWorker(Task task, JLabel statusLabel, Runnable refresh) {
        this.task = task;
        this.statusLabel = statusLabel;
        this.refresh = refresh;
    }

    @Override
    protected Boolean doInBackground() throws Exception {
        String sql = "INSERT INTO tasks(title, description, is_done) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setBoolean(3, task.isDone());
            ps.executeUpdate();
            return true;
        }
    }

    @Override
    protected void done() {
        try {
            if (get()) {
                statusLabel.setText("Zadanie dodane.");
                refresh.run();
            }
        } catch (Exception e) {
            statusLabel.setText("Blad zapisu zadania.");
        }
    }
}
