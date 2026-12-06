package utils;
import java.util.Scanner;

import business.Song;

/**
 *
 * @author michelle
 */
public class SongUtils {
    /**
     * Returns every song containing the requested tag (case-insensitive).
     * Use a linear scan and Song.containsTag(); return an empty array if none match.
     */
    public static Song[] searchByTag(Song [] songs, String tag){
        // todo: ADD searchByTag() LOGIC
        Song[] matches = new Song[songs.length];
        int Count = 0;
        for (Song song : songs) {
            if (song.containsTag(tag)) {
                matches[Count] = song;
                Count++;
            }
        }
        Song[] result = new Song[Count];
        for (int i = 0; i < Count; i++) {
            result[i] = matches[i];
        }
        return result;
    }

    /**
     * Binary-searches a song array already sorted by title (case-insensitive).
     * Returns the matching Song, or null if not found.
     */
    public static Song searchBySongTitle(Song [] songs, String songTitle){
        // todo: ADD searchBySongTitle() LOGIC
        // Should implement binary search
        int left = 0;
        int right = songs.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = songs[mid].getTitle().compareToIgnoreCase(songTitle);
            if (cmp == 0) {
                return new Song[] { songs[mid] };
            }
            else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }

        }
        return null;
    }

    public static Song findMostPopular(Song [] songs){
        // todo: ADD findMostPopular() LOGIC
        int maxIndex = 0;
        double maxRating = songs[0].getRating();
        for (int i = 1; i < songs.length; i++) {
            if (songs[i].getRating() > maxRating) {
                maxRating = songs[i].getRating();
                maxIndex = i;
            }
        }
        return songs[maxIndex];
    }

    public static void sortSongsBySongTitle(Song [] songs){
        // todo: ADD sortSongsBySongTitle() LOGIC
        // Should implement for-loop based bubble sort
        int n = songs.length;
        for (int i = 0; i < n - 2; i++) {
            for (int j = 0; j < n - i - 2; j++) {
                if (songs[j].getTitle().compareTo(songs[j + 1].getTitle()) > 0) {
                    // swap songs[j] and songs[j+1]
                    Song temp = songs[j];
                    songs[j] = songs[j + 1];
                    songs[j + 1] = temp;
                }
            }
        }
    }

    public static void sortSongsByNumTags(Song [] songs){
        // todo: ADD sortSongsByNumTags() LOGIC
        // Should implement selection sort
        int n = songs.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (songs[j].getTags().length > songs[maxIndex].getTags().length) {
                    maxIndex = j;
                }
            }
            // Swap the found minimum element with the first element
            Song temp = songs[maxIndex];
            songs[maxIndex] = songs[i];
            songs[i] = temp;
        }
    }

    /**
     * Returns the most frequently occurring candidate tag across the songs.
     * Ignore case; break ties in favour of the LAST candidate; return null if none match.
     */
    public static String findMostCommonTag(Song [] songs, String[] candidateTags){
        // todo: ADD findMostCommonTag() LOGIC
        String[] uniquetags = new String[songs.length];
        int[] counts = new int[songs.length];
        int numUnique = 0;
        for (Song song : songs) {
            for (int i = 0; i < song.getTags().length; i++) {
                String tag = song.getTags()[i].toLowerCase();
                boolean found = false;
                for (int j = 0; j < numUnique; j++) {
                    if (uniquetags[j].equals(tag)) {
                        counts[j]++;
                        found = true;

                    }
                }
                if (!found) {
                    uniquetags[numUnique] = tag;
                    counts[numUnique] = 1;
                    numUnique++;
                }

            }
        }
        int maxCount = 0;
        String bestTag = "";
        for (int j = 0; j < numUnique; j++) {
            if (counts[j] > maxCount) {
                maxCount = counts[j];
                bestTag = uniquetags[j];
            }
        }
        return bestTag;
    }
}
