package utils;
import java.util.Scanner;

import business.Song;

/**
 *
 * @author michelle
 */
public class SongUtils {

    /**
     * Returns an array of songs that contain the specified tag (case-insensitive).
     * If the input array or tag is {@code null}, an empty array is returned.
     * Null elements within the input array are ignored.
     *
     * @param songs the array of songs to search (may be {@code null})
     * @param tag   the tag to search for (may be {@code null})
     * @return an array of songs containing the tag; empty if none found or inputs are null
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
     *
     * @param songs     the array of songs to search (must be sorted by title, case-insensitive)
     * @param songTitle the title to search for
     * @return the matching Song, or {@code null} if not found or if inputs are {@code null}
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

    /**
     * Finds the song with the highest rating in the given array.
     * If the array is {@code null} or empty, returns {@code null}.
     * Null elements within the array are ignored.
     *
     * @param songs the array of songs to search (may be {@code null})
     * @return the song with the highest rating, or {@code null} if no valid songs exist
     */
    public static Song findMostPopular(Song [] songs){
        // todo: ADD findMostPopular() LOGIC
        if (songs == null || songs.length == 0){
            return null;
        }
        Song mostPopular = songs[0];
        for (int i = 1; i < songs.length; i++) {
            if (songs[i]!= null && songs[i].getRating() > mostPopular.getRating()) {
                mostPopular = songs[i];
            }
        }
        return mostPopular;
    }

    /**
     * Sorts the given array of songs by title in case-insensitive ascending order.
     * Uses bubble sort. The array is sorted in place.
     * If the array is {@code null}, the method does nothing.
     *
     * @param songs the array of songs to sort (may be {@code null})
     */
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

    /**
     * Sorts the given array of songs by the number of tags in descending order
     * (songs with more tags come first). Uses selection sort. The array is sorted in place.
     * If the array is {@code null}, the method does nothing.
     *
     * @param songs the array of songs to sort (may be {@code null})
     */
    public static void sortSongsByNumTags(Song [] songs){
        // todo: ADD sortSongsByNumTags() LOGIC
        for (int i = 0; i < songs.length - 1; i++) {
            int maxIndex = i;

            for (int j = i + 1; j < songs.length; j++) {
                if (songs[j].getTagCount() > songs[maxIndex].getTagCount()) {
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
     * Finds the most common tag among the given candidate tags, based on how many songs
     * in the array contain that tag (case-insensitive). If multiple tags have the same
     * highest count, the last one encountered in {@code candidateTags} is returned.
     * Null elements in {@code candidateTags} are ignored.
     * If {@code songs} or {@code candidateTags} is {@code null}, returns {@code null}.
     * If no candidate tag appears in any song, returns {@code null}.
     *
     * @param songs         the array of songs to search (may be {@code null})
     * @param candidateTags the tags to consider as candidates (may be {@code null})
     * @return the most common tag, or {@code null} if none found or inputs are invalid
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
                mostCommon = candidate;
            }
        }

        return mostCommon;
    }
}
