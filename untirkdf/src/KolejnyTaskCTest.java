import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
class KolejnyTaskCTest {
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
    void testAddgoog() {
        Task task = new Task(0, "jakies zadanie", "coscoscos", false);
        boolean result = controller.addTask(task);
        assertTrue(result);
        verify(repository, times(1)).save(task);
    }
    @Test
    void testkrotki2() {
        Task task = new Task(0, "f", "coscos", true);
        assertThrows(IllegalArgumentException.class, () -> {
            controller.addTask(task);
        });
        verify(repository, never()).save(any());
    }
    @Test
    void testBazablad() {
        Task task = new Task(0, "Poprawny tytuk", "opis", false);
        doThrow(new RuntimeException("Brak polaczenia z DB"))
                .when(repository).save(any(Task.class));
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            controller.addTask(task);
        });
        assertEquals("Brak polaczenia z DB", ex.getMessage());
    }}
