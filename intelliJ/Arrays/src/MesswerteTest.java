import static org.junit.jupiter.api.Assertions.*;

class MesswerteTest {

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
    }

    @org.junit.jupiter.api.Test
    void durschnittsWert() {
        Messwerte mw = new Messwerte();
        mw.durschnittsWert();
        assertEquals(-1.7142857142857142,mw.durschnittsWert());
    }
}