package casadeeventos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EventoShowTest {

    @Test
    void deveAgendarShow() {
        IEvento evento = EventoFactory.obterEvento("Show");
        assertEquals("Show agendado", evento.agendar());
    }

    @Test
    void deveCancelarShow() {
        IEvento evento = EventoFactory.obterEvento("Show");
        assertEquals("Show cancelado", evento.cancelar());
    }
}
