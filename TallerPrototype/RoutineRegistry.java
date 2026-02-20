package TallerPrototype;

import java.util.HashMap;
import java.util.Map;

public final class RoutineRegistry {

    private final Map<String, MaintenanceRoutine> templates = new HashMap<>();

    public void register(String key, MaintenanceRoutine routine) {
        templates.put(key.toLowerCase().trim(), routine);
    }

    public MaintenanceRoutine create(String key) {
        MaintenanceRoutine template = templates.get(key.toLowerCase().trim());
        if (template == null) {
            throw new IllegalArgumentException("No existe plantilla con key: " + key);
        }
        return template.copy(); // Prototype
    }
}