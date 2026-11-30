import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class evento {
    private final String tipo;
    private final Map<String, Object> payload;

    public evento(String tipo, Map<String, Object> payload) {
        this.tipo = tipo;
        this.payload = Collections.unmodifiableMap(new HashMap<>(payload));
    }

    public String getTipo() {
        return tipo;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public Object get(String clave) {
        return payload.get(clave);
    }
}
