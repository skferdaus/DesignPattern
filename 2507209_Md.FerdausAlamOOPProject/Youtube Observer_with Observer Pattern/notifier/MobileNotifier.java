package notifier;

import observer.Observer;
import observer.Video;

public class MobileNotifier implements Observer {

    private final String deviceToken; // placeholder

    public MobileNotifier(String deviceToken) {
        this.deviceToken = deviceToken;
    }

    @Override
    public void update(Video video) {
        // In real system: call push notification service (FCM/APNs)
        System.out.println("[Push] Device: " + deviceToken + " | New video: " + video.getTitle());
    }
}
