package model;

import java.util.HashMap;
import java.util.Map;

public class RegistroPrototipos {
    private Map<String, Prototipo> cache = new HashMap<>();

    public void registrar(String clave, Prototipo prototipo) {
        cache.put(clave, prototipo);
    }
    public Prototipo obtener(String clave) {
        Prototipo prototipo = cache.get(clave);
        if (prototipo == null) {
            throw new RuntimeException("No existe: " + clave);
        }
        return prototipo.clonar();
    }
}
