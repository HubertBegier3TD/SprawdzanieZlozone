public class TaskJedn {
    public void validate(Task task) {
        if (task.getTitle() == null || task.getTitle().trim().length() < 3) {
            throw new IllegalArgumentException("Tytul musi mieć co najmniej 3 znaki");
        }
    }
}
