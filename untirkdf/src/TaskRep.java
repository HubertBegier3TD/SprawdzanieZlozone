import java.util.List;
public interface TaskRep {
    void save(Task task);
    List<Task> findAll();
}
