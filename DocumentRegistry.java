import java.util.HashMap;
import java.util.Map;

public class DocumentRegistry {

    private final Map<String, Document> prototypes = new HashMap<>();

    public void register(String key, Document prototype) {
        if (key != null && prototype != null) {
            prototypes.put(key, prototype);
        }
    }

    public Document create(String key) {
        Document prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Прототип не найден: " + key);
        }
        return prototype.copy();
    }

    public int size() {
        return prototypes.size();
    }

    public void remove(String key) {
        prototypes.remove(key);
    }
}