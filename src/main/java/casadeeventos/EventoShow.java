package casadeeventos;

public class EventoShow implements IEvento {
    public String agendar() {
        return "Show agendado";
    }

    public String cancelar() {
        return "Show cancelado";
    }
}
