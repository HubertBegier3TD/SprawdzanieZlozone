import java.util.List;

public class KolejnyTaskC {
    private TaskRep repository;
    private TaskJedn service;

    public KolejnyTaskC(TaskRep repository, TaskJedn service) {
        this.repository = repository;
        this.service = service;
    }
    public boolean addTask(Task task) {
        if (task == null) return false;
        service.validate(task);
        repository.save(task);
        return true;
    }
    public List<Task> loadTasks() {
        return repository.findAll();
    }
}
