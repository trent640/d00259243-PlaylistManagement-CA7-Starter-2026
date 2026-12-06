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


        if (containsTag(tag)) {
            return false;
        }

        String[] newTags = new String[tagCount + 1];
        int i = 0;
        while (i < tagCount && tags[i].compareToIgnoreCase(tag) < 0) {
            newTags[i ] = tags[i];
            i++;
        }
        //Insert tag
        newTags[i ] = tag;

        for (int j = i; j< tagCount; j++) {
            newTags[j + 1] = tags[j];
        }

        tags = newTags;
        tagCount++;
        return true;
    }




    public boolean removeTag(String tag) {
        // todo: ADD removeTag() LOGIC
        if (tag == null) {
            throw new IllegalArgumentException("tag cannot be null");
        }

        int index = -1;
        for (int i = 0; i< tagCount; i++){
            if (tags[i].equalsIgnoreCase(tag)) {
                index = i;
                break;
            }
        }

        if (index == -1){
            return false;
        }

        String[] newTags = new String[tagCount - 1];
        int j = 0;
        for (int i = 0; i < tagCount; i++) {
            if (i != index) {
                newTags[j] = tags[i];
                j++;
            }
        }


        tags = newTags;
        tagCount--;
        return true;
    }



    public boolean containsTag(String tag){
        // todo: ADD containsTag() LOGIC
        if (tag == null) {
            throw new IllegalArgumentException("tag cannot be null");
        }

        int low = 0;
        int high = tagCount - 1;


        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = tags[mid].compareToIgnoreCase(tag);

            if (compare == 0) {
                return true;
            }else if (compare < 0) {
                low  = mid + 1;
            } else {
                high = mid - 1;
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


