package casadeeventos;

public class EventoFestaAniversario implements IEvento {
    public String agendar() {
        return "Festa de aniversário agendada";
    }

    public String cancelar() {
        return "Festa de aniversário cancelada";
    }
}
