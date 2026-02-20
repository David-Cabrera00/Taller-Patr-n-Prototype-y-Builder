package TallerPrototype;

public class Main {
    public static void main(String[] args) {

        MaintenanceRoutine basicTemplate = new MaintenanceRoutine.Builder()
                .routineName("==Mantenimiento Básico==")
                .estimatedMinutes(55)
                .addTask("Limpiar archivos temporales")
                .addTask("Actualizar Windows y drivers")
                .addTask("Escaneo rápido de antivirus")
                .build();

        RoutineRegistry registry = new RoutineRegistry();
        registry.register("basic", basicTemplate);

        MaintenanceRoutine pcLab = registry.create("basic")
                .toBuilder()
                .routineName("Rutina - PC Laboratorio #12")
                .estimatedMinutes(40)
                .targetDevice("PC Laboratorio #12")
                .technician("David Cabrera")
                .addTask("Revisar impresora instalada")
                .build();

        System.out.println();
        System.out.println(basicTemplate);

        System.out.println("\n==Mantenimiento Basico CLon==");
        System.out.println(pcLab);
    }
}
