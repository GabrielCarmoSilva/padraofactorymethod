package casadeeventos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EventoFestaAniversarioTest {

    @Test
    void deveAgendarFestaAniversario() {
        IEvento evento = EventoFactory.obterEvento("FestaAniversario");
        assertEquals("Festa de aniversário agendada", evento.agendar());
    }

    @Test
    void deveCancelarFestaAniversario() {
        IEvento evento = EventoFactory.obterEvento("FestaAniversario");
        assertEquals("Festa de aniversário cancelada", evento.cancelar());
    }
}
