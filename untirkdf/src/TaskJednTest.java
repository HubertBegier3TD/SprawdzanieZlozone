import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
class TaskJednTest {
    private TaskRep repository;
    private TaskJedn service;
    private KolejnyTaskC controller;
    @BeforeEach
    void setUp() {
        repository = mock(TaskRep.class);
        service = new TaskJedn();
        controller = new KolejnyTaskC(repository, service);
    }
    @Test
    void testPoprawny() {
        Task task = new Task(0, "zadni", "coos", false);
        boolean result = controller.addTask(task);
        assertTrue(result);
        verify(repository, times(1)).save(task);
    }
    @Test
    void testkrotki() {
        Task task = new Task(0, "niunb", "kolejnycos", false);
        assertThrows(IllegalArgumentException.class, () -> controller.addTask(task));
        verify(repository, never()).save(any());
    }
    @Test
    void testBlad() {
        Task task = new Task(0, "Poprawny tytul", "opis", false);
        RuntimeException ex = assertThrows(RuntimeException.class, () -> controller.addTask(task));
        assertEquals("Brak polaczenia z DB", ex.getMessage());
    }
}
