package casadeeventos;

public class EventoWorkshop implements IEvento {
    public String agendar() {
        return "Workshop agendado";
    }

    public String cancelar() {
        return "Workshop cancelado";
    }
}
