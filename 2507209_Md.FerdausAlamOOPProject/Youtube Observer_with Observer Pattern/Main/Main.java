package Main;

import observer.*;
import notifier.EmailNotifier;
import notifier.MobileNotifier;
import uploader.YouTubeUploader;

import java.io.File;

public class Main {
    public static void main(String[] args) {

        // Create channel (subject)
        YouTubeChannel channel = new YouTubeChannel("IIT Learners");

        // Register observers (subscribers/notifiers)
        channel.registerObserver(new Subscriber("Ferdaus Alam"));
        channel.registerObserver(new Subscriber("Zihad Alam"));

        channel.registerObserver(new MobileNotifier("Android"));
        channel.registerObserver(new EmailNotifier("ferdaus.du.emit@gmail.com"));

        // Uploader (simulate)
        YouTubeUploader uploader = new YouTubeUploader();

        // Simulate uploading 2 videos
        File f1 = new File("DesignPatternTutorial_1.mp4"); // placeholder - not required for simulation
        Video v1 = uploader.simulateUpload(f1, "How to use Observer Pattern", "Short demo video");
        channel.publish(v1);

        File f2 = new File("DesignPatternTutorial_2.mp4");
        Video v2 = uploader.simulateUpload(f2, "Advanced Java Patterns", "Deep dive");
        channel.publish(v2);

        // If you want to perform a real upload using the skeleton, call:
        // Video real = uploader.uploadToYouTube(f2, "Title", "Desc");
        // channel.publish(real);
    }
}
