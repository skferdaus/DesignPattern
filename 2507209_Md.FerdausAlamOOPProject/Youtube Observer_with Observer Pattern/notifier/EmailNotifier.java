package notifier;

import observer.Observer;
import observer.Video;

public class EmailNotifier implements Observer {

    private final String toEmail;

    public EmailNotifier(String toEmail) {
        this.toEmail = toEmail;
    }

    @Override
    public void update(Video video) {
        // Simulated email notification (no SMTP, no JavaMail)
        System.out.println("-------------------------------------------------");
        System.out.println("[SIMULATED EMAIL]");
        System.out.println("To      : " + toEmail);
        System.out.println("Subject : New Video Uploaded!");
        System.out.println("Title   : " + video.getTitle());
        System.out.println("Message : " + video.getDescription());
        System.out.println("Link    : " + video.getUrl());
        System.out.println("-------------------------------------------------");
    }
}
