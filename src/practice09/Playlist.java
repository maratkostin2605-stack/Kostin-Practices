package practice09;

public class Playlist {
    private String name;
    private final AudioTrack[] tracks;
    private int trackCount;

    public Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "Плейлист" : name.trim();
        this.tracks = new AudioTrack[Math.max(1, capacity)];
        this.trackCount = 0;
    }

    public boolean addTrack(AudioTrack track) {
        if (track == null || trackCount >= tracks.length) {
            return false;
        }
        tracks[trackCount++] = track;
        return true;
    }

    public int getTotalDurationSeconds() {
        int total = 0;
        for (int i = 0; i < trackCount; i++) {
            total += tracks[i].getDurationSeconds();
        }
        return total;
    }

    public String getName() {
        return name;
    }

    public int getTrackCount() {
        return trackCount;
    }

    @Override
    public String toString() {
        int totalSec = getTotalDurationSeconds();
        int minutes = totalSec / 60;
        int seconds = totalSec % 60;
        StringBuilder sb = new StringBuilder();
        sb.append("Плейлист '").append(name).append("' (треків: ").append(trackCount).append("):")
                .append(System.lineSeparator());
        for (int i = 0; i < trackCount; i++) {
            sb.append("  ").append(i + 1).append(". ").append(tracks[i]).append(System.lineSeparator());
        }
        sb.append("Загальна тривалість: ").append(minutes).append(" хв ").append(seconds).append(" сек");
        return sb.toString();
    }
}
