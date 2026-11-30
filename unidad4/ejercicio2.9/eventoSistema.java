import java.time.LocalDateTime;

public class eventoSistema {
    private final tipoAlerta tipo;
    private final severidad nivelSeveridad;
    private final String origen;
    private final String mensaje;
    private final LocalDateTime marcaTiempo;

    public eventoSistema(tipoAlerta tipo, severidad nivelSeveridad, String origen, String mensaje) {
        this.tipo = tipo;
        this.nivelSeveridad = nivelSeveridad;
        this.origen = origen;
        this.mensaje = mensaje;
        this.marcaTiempo = LocalDateTime.now();
    }

    public tipoAlerta getTipo() {
        return tipo;
    }

    public severidad getNivelSeveridad() {
        return nivelSeveridad;
    }

    public String getOrigen() {
        return origen;
    }

    public String getMensaje() {
        return mensaje;
    }

    public LocalDateTime getMarcaTiempo() {
        return marcaTiempo;
    }
}
