import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {
    @Test
    void pageHasMessage() { assertTrue(App.page().contains("Jenkins")); }
}
