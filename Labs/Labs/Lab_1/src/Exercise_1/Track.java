/**
 * Track.java
 * Represents a single music track in a streaming playlist.
 * Your Name:        ___________________________
 * Your Student ID:  240446034
 * Your Date:        05.10.26
 */

package Exercise_1;

public class Track {

    // Instance variables
    private String title;
    private String artist;
    private int durationSeconds;
    private boolean isExplicit;

    // Full constructor
    public Track(String title, String artist, int durationSeconds, boolean isExplicit) {
        this.title = title;
        this.artist = artist;
        this.isExplicit = isExplicit;

        // Checks if the duration value is negative
        if (durationSeconds < 0) {
            System.out.println("Warning: Invalid duration. Setting to 0.");
            this.durationSeconds = 0;
        } else {
            this.durationSeconds = durationSeconds;
        }
    }

    // Title & artist constructor
    public Track(String title, String artist) {
        this(title, artist, 0, false);
    }

    // Title-only constructor
    public Track(String title) {
        this(title, "Unknown Artist", 0, false);
    }

    // Default constructor
    public Track() {
        this("Unknown Title", "Unknown Artist", 0, false);
    }

    // Getters for all four fields
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public boolean isExplicit() {
        return isExplicit;
    }

    // Returns duration formatted as "m:ss"
    public String getDurationFormatted() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;

        return String.format("%d:%02d", minutes, seconds);
    }

    // Returns a single-line summary of the track
    @Override
    public String toString() {
        String trackInfo = "\"" + title + "\" by " + artist + " [" + getDurationFormatted() + "]";
        if (isExplicit) {
            trackInfo += " [EXPLICIT]";
        }
        return trackInfo;
    }
}