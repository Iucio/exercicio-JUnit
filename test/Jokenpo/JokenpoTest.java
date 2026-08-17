package Jokenpo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JokenpoTest {

    private Jokenpo jokenpo;

    @BeforeEach
    void setUp() {
        jokenpo = new Jokenpo();
    }

    @Test
    void testEmpatePapel() {
        assertEquals(0, jokenpo.jogar(1, 1));
    }

    @Test
    void testEmpatePedra() {
        assertEquals(0, jokenpo.jogar(2, 2));
    }

    @Test
    void testEmpateTesoura() {
        assertEquals(0, jokenpo.jogar(3, 3));
    }

    @Test
    void testJogador1Vence() {
        assertEquals(1, jokenpo.jogar(1, 2));
    }

    @Test
    void testJogador1VenceOutraCombinacao() {
        assertEquals(1, jokenpo.jogar(2, 3));
    }

    @Test
    void testJogador1VenceOutraCombinacao2() {
        assertEquals(1, jokenpo.jogar(3, 1));
    }

    @Test
    void testJogador2Vence() {
        assertEquals(2, jokenpo.jogar(2, 1));
    }

    @Test
    void testJogador2VenceOutraCombinacao() {
        assertEquals(2, jokenpo.jogar(3, 2));
    }

    @Test
    void testJogador2VenceOutraCombinacao2() {
        assertEquals(2, jokenpo.jogar(1, 3));
    }

    @Test
    void testJogador1Invalido() {
        assertEquals(-1, jokenpo.jogar(0, 2));
    }

    @Test
    void testJogador2Invalido() {
        assertEquals(-1, jokenpo.jogar(1, 0));
    }

    @Test
    void testJogador1MaiorQue3() {
        assertEquals(-1, jokenpo.jogar(4, 2));
    }

    @Test
    void testJogador2MaiorQue3() {
        assertEquals(-1, jokenpo.jogar(1, 4));
    }

    @Test
    void testAmbosInvalidos() {
        assertEquals(-1, jokenpo.jogar(0, 4));
    }
}