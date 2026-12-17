package practice09;

import java.util.Locale;

public class AudioTrack {
    private final String title;
    private final String artist;
    private final int durationSeconds;

    public AudioTrack(String title, String artist, int durationSeconds) {
        this.title = (title == null || title.isBlank()) ? "Без назви" : title.trim();
        this.artist = (artist == null || artist.isBlank()) ? "Невідомий виконавець" : artist.trim();
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public String getFormattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return String.format(Locale.US, "%02d:%02d", minutes, seconds);
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public String toString() {
        return artist + " - " + title + " [" + getFormattedDuration() + "]";
    }
}
