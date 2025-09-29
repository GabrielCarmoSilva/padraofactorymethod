package casadeeventos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EventoWorkshopTest {

    @Test
    void deveAgendarWorkshop() {
        IEvento evento = EventoFactory.obterEvento("Workshop");
        assertEquals("Workshop agendado", evento.agendar());
    }

    @Test
    void deveCancelarWorkshop() {
        IEvento evento = EventoFactory.obterEvento("Workshop");
        assertEquals("Workshop cancelado", evento.cancelar());
    }
}
