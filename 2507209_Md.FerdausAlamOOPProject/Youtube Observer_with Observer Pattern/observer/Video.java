package observer;

public class Video {
    private final String videoId;   // Youtube video id (if uploaded)
    private final String title;
    private final String description;
    private final String url;       // can be null for local/simulated

    public Video(String videoId, String title, String description, String url) {
        this.videoId = videoId;
        this.title = title;
        this.description = description;
        this.url = url;
    }

    public String getVideoId(){ return videoId; }
    public String getTitle(){ return title; }
    public String getDescription(){ return description; }
    public String getUrl(){ return url; }
}
