package business;

import java.util.Arrays;
import java.util.Objects;

public class Song {
    private String title;
    private String artist;
    private String album;
    private double rating;
    private String genre;
    private String [] tags;
    private int tagCount;

    public Song(String title, String artist, String album, double rating, String genre, String[] tags) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.rating = rating;
        this.genre = genre;
        this.tags = tags;
        this.tagCount = tags.length;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String[] getTags() {
        return tags;
    }

    // You may not add the setTags method

    public int getTagCount() {
        return tagCount;
    }

    public void setTagCount(int tagCount) {
        this.tagCount = tagCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return Objects.equals(title, song.title) && Objects.equals(artist, song.artist) && Objects.equals(album, song.album);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist, album);
    }

    @Override
    public String toString() {
        return "Song{" +
                "title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", album='" + album + '\'' +
                ", rating=" + rating +
                ", genre='" + genre + '\'' +
                ", tags=" + Arrays.toString(tags) +
                ", tagCount=" + tagCount +
                '}';
    }

    public boolean addTag(String tag){
        // todo: ADD addTag() LOGIC
        if (tag == null) {
            throw new NullPointerException("tag cannot be null");
        }

        //check capacity(optional)
        if (tagCount == tags.length) {
            return false;
        }
        //find correct index to insert(sorted order)
        int i = tagCount - 1;
        while (i > 0 && containsTag(tags[i], tags) > 0) {
            tags[i + 1] = tags[i];
            i--;
        }
        //Insert tag
        tags[i + 1] = tag;
        tagCount++;

        return false;
    }

        //
    }

    public boolean removeTag(String tag) {
        // todo: ADD removeTag() LOGIC
        if (tag == null) {
            throw new IllegalArgumentException("tag cannot be null");
        }

        //binary search for index
        int start = 0;
        int end = tagCount - 1;
        int index = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            int cmp = tag.compareTo(tags[mid]);

            if (cmp == 0) {
                index = mid;
                break;
            } else if (cmp < 0) {
                end = mid - 1;
            } else {
                start = mid - 1;
            }
            if (index == -1) {
                return false;
            }

            for (int i = index; i < tags.length; i++) {
                tags[i] = tags[i + 1];
            }
            tagCount--;
        }
        return true;
    }



    public boolean containsTag(String tag){
        // todo: ADD containsTag() LOGIC
        if (tag == null) {
            throw new IllegalArgumentException("tag cannot be null");
        }

        int start = 0;
        int finish = tagCount - 1;
        tag = tag.toLowerCase();

        while (start <= finish) {
            int mid = (start + finish) / 2;
            int cmp = tag.compareTo(tags[mid]);

            if (cmp == 0) {
                return true;
            }else if (cmp < 0) {
                finish  = mid + 1;
            } else {
                finish = mid - 1;
            }
        }
        return false;
    }

    public String format(){
        // todo: ADD format() LOGIC
        StringBuilder sb = new StringBuilder();
        sb.append("Title: ").append(this.title).append("\n");
        sb.append("Artist: ").append(this.artist).append("\n");
        sb.append("Album: ").append(this.album).append("\n");
        sb.append("Rating: ").append(this.rating).append("\n");
        sb.append("Genre: ").append(this.genre).append("\n");
        sb.append("Tags: ");

        if(tagCount == 0) {
            sb.append("None");
        }  else {
            for (int i = 0; i < tagCount; i++) {
                sb.append(tags[i]);
                if(i != tagCount - 1) {
                    sb.append(", ");
                }
            }
        }
        return sb.toString();
    }


