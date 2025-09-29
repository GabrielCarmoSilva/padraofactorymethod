package casadeeventos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EventoFactoryTest {

    @Test
    void deveRetornarExcecaoParaEventoIndisponivel() {
        try {
            IEvento evento = EventoFactory.obterEvento("FestaCasamento");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Evento indisponível", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaEventoInvalido() {
        try {
            IEvento evento = EventoFactory.obterEvento("Conferencia");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Evento inválido", e.getMessage());
        }
    }
}
