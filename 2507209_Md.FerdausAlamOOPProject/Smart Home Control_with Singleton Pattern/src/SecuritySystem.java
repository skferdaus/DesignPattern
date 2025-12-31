public class SecuritySystem {
    public void lock() {
        HomeController.getInstance().lockDoor(true);
    }
    public void unlock() {
        HomeController.getInstance().lockDoor(false);
    }
}
