package utils;
package business;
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
    public static Song[] searchByTag(Song[] songs, String tag) {
        // todo: ADD searchByTag() LOGIC
        if (songs == null || tag == null) {
            return new Song[0];
        }

        int Count = 0;
        for (Song song : songs) {
            if (song != null && song.containsTag(tag)) {
                Count++;
            }
        }
        Song[] match = new Song[Count];
        int i = 0;
        for (Song song : songs) {
            if (song != null && song.containsTag(tag)) {
                match[i] = song;
                i++;
            }
        }
        return match;
    }

    /**
     * Binary-searches a song array already sorted by title (case-insensitive).
     * Returns the matching Song, or null if not found.
     */
    public static Song searchBySongTitle(Song [] songs, String songTitle){
        // todo: ADD searchBySongTitle() LOGIC
        if (songs == null || songTitle == null){
            return null;
        }

        int low = 0;
        int high = songs.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = songs[mid].getTitle().compareToIgnoreCase(songTitle);
            if (compare == 0) {
                return songs[mid];
            }
            else if (compare < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }
        return null;
    }

    public static Song findMostPopular(Song [] songs){
        // todo: ADD findMostPopular() LOGIC
        if (songs == null || songs.length == 0){
            return null;
        }
        Song mostpopular = songs[0];
        for (int i = 1; i < songs.length; i++) {
            if (songs[i]!= null && songs[i].getRating() > mostPopular.getRating()) {
                mostpopular = songs[i];
            }
        }
        return mostpopular;
    }

    public static void sortSongsBySongTitle(Song [] songs){
        // todo: ADD sortSongsBySongTitle() LOGIC
        for (int i = 0; i < songs.length - 1 ; i++) {
            for (int j = 0; j < songs.length - 1 - i; j++) {
                if (songs[j].getTitle().compareToIgnoreCase(songs[j + 1].getTitle()) > 0) {

                    Song temp = songs[j];
                    songs[j] = songs[j + 1];
                    songs[j + 1] = temp;
                }
            }
        }
    }

    public static void sortSongsByNumTags(Song [] songs){
        // todo: ADD sortSongsByNumTags() LOGIC
        for (int i = 0; i < songs.length - 1; i++) {
            int maxIndex = i;

            for (int j = i + 1; j < songs.length; j++) {
                if (songs[j].getTagCount() > songs[maxIndex].getTagsCount()) {
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                Song temp = songs[i];
                songs[i] = songs[maxIndex];
                songs[maxIndex] = temp;
            }
        }
    }

    /**
     * Returns the most frequently occurring candidate tag across the songs.
     * Ignore case; break ties in favour of the LAST candidate; return null if none match.
     */
    public static String findMostCommonTag(Song [] songs, String[] candidateTags) {
        // todo: ADD findMostCommonTag() LOGIC
        if (songs == null || candidateTags == null) {
            return null;
        }

        String mostCommon = null;
        int highestCount = 0;

        for (String candidate : candidateTags) {
            if (candidate == null) {
                continue;
            }

            int count = 0;
            for (Song song : songs) {
                if (song != null && song.containsTag(candidate)) {
                    count++;
                }
            }

            if (count > 0 && count >= highestCount) {
                highestCount = count;
                mostCommon = candidate
            }
        }

        return mostCommon;
    }
}
