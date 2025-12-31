public class HomeController {

    private static HomeController instance;

    private HomeController() {}

    public static HomeController getInstance() {
        if (instance == null) {
            instance = new HomeController();
        }
        return instance;
    }

    public void controlLights(boolean on) {
        if (on) System.out.println("Lights are ON");
        else System.out.println("Lights are OFF");
    }

    public void setTemperature(int temp) {
        System.out.println("Temperature set to " + temp + "°C");
    }

    public void lockDoor(boolean lock) {
        if (lock) System.out.println("Door is LOCKED");
        else System.out.println("Door is UNLOCKED");
    }

    public void showEnergyUsage() {
        System.out.println("Energy consumption today: 12.5 kWh");
    }
}
