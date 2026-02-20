package TallerPrototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MaintenanceRoutine implements Prototype<MaintenanceRoutine> {

    private final String routineName;
    private final String targetDevice;
    private final String technician;
    private final int estimatedMinutes;
    private final List<String> tasks;

    private MaintenanceRoutine(Builder builder) {
        this.routineName = builder.routineName;
        this.targetDevice = builder.targetDevice;
        this.technician = builder.technician;
        this.estimatedMinutes = builder.estimatedMinutes;
        this.tasks = Collections.unmodifiableList(new ArrayList<>(builder.tasks));
    }

    // Constructor de copia (para Prototype)
    private MaintenanceRoutine(MaintenanceRoutine other) {
        this.routineName = other.routineName;
        this.targetDevice = other.targetDevice;
        this.technician = other.technician;
        this.estimatedMinutes = other.estimatedMinutes;
        this.tasks = Collections.unmodifiableList(new ArrayList<>(other.tasks));
    }

    @Override
    public MaintenanceRoutine copy() {
        return new MaintenanceRoutine(this);
    }

    public Builder toBuilder() {
        return new Builder()
                .routineName(this.routineName)
                .targetDevice(this.targetDevice)
                .technician(this.technician)
                .estimatedMinutes(this.estimatedMinutes)
                .tasks(this.tasks);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Routine: ").append(routineName).append("\n");
        sb.append("  Device: ").append(targetDevice).append("\n");
        sb.append("  Technician: ").append(technician).append("\n");
        sb.append("  Estimated Minutes: ").append(estimatedMinutes).append("\n");
        sb.append("  Tasks:\n");

        for (int i = 0; i < tasks.size(); i++) {
            sb.append("    ").append(i + 1).append(". ").append(tasks.get(i)).append("\n");
        }

        return sb.toString();
    }

    public static final class Builder {
        private String routineName;
        private String targetDevice = "PC Genérico";
        private String technician = "Técnico";
        private int estimatedMinutes = 30;
        private final List<String> tasks = new ArrayList<>();

        public Builder routineName(String routineName) {
            this.routineName = routineName;
            return this;
        }

        public Builder targetDevice(String targetDevice) {
            if (targetDevice != null && !targetDevice.isBlank()) {
                this.targetDevice = targetDevice.trim();
            }
            return this;
        }

        public Builder technician(String technician) {
            if (technician != null && !technician.isBlank()) {
                this.technician = technician.trim();
            }
            return this;
        }

        public Builder estimatedMinutes(int minutes) {
            if (minutes > 0) this.estimatedMinutes = minutes;
            return this;
        }

        public Builder addTask(String task) {
            if (task != null && !task.isBlank()) {
                this.tasks.add(task.trim());
            }
            return this;
        }

        public Builder tasks(List<String> tasks) {
            this.tasks.clear();
            if (tasks != null) {
                for (String t : tasks) addTask(t);
            }
            return this;
        }

        public MaintenanceRoutine build() {
            if (routineName == null || routineName.isBlank()) {
                throw new IllegalStateException("routineName es obligatorio.");
            }
            if (tasks.isEmpty()) {
                throw new IllegalStateException("Debe tener al menos 1 tarea.");
            }
            return new MaintenanceRoutine(this);
        }
    }
}
