public class Main {
    public static void main(String[] args) {

        LightSystem lights = new LightSystem();
        TemperatureSystem temp = new TemperatureSystem();
        SecuritySystem security = new SecuritySystem();
        EnergyMonitor energy = new EnergyMonitor();

        System.out.println("=== SMART HOME CONTROL CENTER ===\n");

        lights.turnOn();
        temp.setTemperature(22);
        security.lock();
        energy.showUsage();

        System.out.println("\nAll devices controlled successfully!");
    }
}
