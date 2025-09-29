package casadeeventos;

public class EventoFactory {
    public static IEvento obterEvento(String evento) {
        Class classe = null;
        Object objeto = null;
        try {
            classe = Class.forName("casadeeventos.Evento" + evento);
            objeto = classe.newInstance();
        } catch (Exception e) {
            throw new IllegalArgumentException("Evento indisponível");
        }
        if (!(objeto instanceof IEvento)) {
            throw new IllegalArgumentException("Evento inválido");
        }
        return (IEvento) objeto;
    }
}
