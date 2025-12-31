package observer;

public class Subscriber implements Observer {

    private final String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(Video video) {
        // simple in-app notification
        System.out.println("[In-App] " + name + " — New video: " + video.getTitle()
            + " (" + (video.getUrl() != null ? video.getUrl() : "local") + ")");
    }
}
