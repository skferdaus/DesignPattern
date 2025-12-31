public class LightSystem {
    public void turnOn() {
        HomeController.getInstance().controlLights(true);
    }
    public void turnOff() {
        HomeController.getInstance().controlLights(false);
    }
}
