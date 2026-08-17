import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main jogo;

    @BeforeEach
    public void inicializa() {
        jogo = new Main();
    }

    @Test
    public void Empate() {
        assertEquals(0, jogo.jogar(1, 1));
        assertEquals(0, jogo.jogar(2, 2));
        assertEquals(0, jogo.jogar(3, 3));
    }

    @Test
    public void pessoa1Ganha() {
        assertEquals(1, jogo.jogar(1, 2));
        assertEquals(1, jogo.jogar(2, 3));
        assertEquals(1, jogo.jogar(3, 1));
    }

    @Test
    public void pessoa2Ganha() {
        assertEquals(2, jogo.jogar(2, 1));
        assertEquals(2, jogo.jogar(3, 2));
        assertEquals(2, jogo.jogar(1, 3));
    }
}
