package app;

import business.Song;
import utils.SongFileUtils;

import java.util.Scanner;

import static utils.SongUtils.*;

/**
 * Playlist management console application.
 * Complete the menu actions to meet the requirements in the CA7 brief.
 */
public class PlaylistApplication {
    /**
     * Reads the supplied song file and runs the playlist menu.
     *
     * @param args command-line arguments
     *
     */


    public static void main(String[] args) {
        Song[] songs = SongFileUtils.readSongFile("sampleSongInput.txt");
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = input.nextLine();
            switch (choice) {
                case "1":
                    // Student A: display all songs using Song.format().
                    Song.format(songs);
                    break;
                case "2":
                    // Student B: sort by song title and display the playlist.
                    sortSongsBySongTitle(songs);
                    break;
                case "3":
                    // Student B: sort by number of tags and display the playlist.
                    sortSongsByNumTags(songs);
                    break;
                case "4":
                    // Student A: search for songs with a specified tag and display matches.
                    searchByTag(songs);
                    break;
                case "5":
                    // Student B: sort by title before searching for a song by title.
                    sortSongsBySongTitle(songs);
                    searchBySongTitle(songs);
                    break;
                case "6":
                    // Student A: select a song and add a tag.
                    searchBySongTitle(songs);
                    addTag(songs);
                    break;
                case "7":
                    // Student B: select a song and remove a tag.
                    searchBySongTitle(songs);
                    addTag(songs);
                    break;
                case "8":
                    // Student A: find and display the most popular song.

                    break;
                case "9":
                    // Student B: supply candidate tags and find the most common tag.
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Please enter a valid option.");
            }
        }
        input.close();
    }

    /**
     * Displays the playlist menu.
     */
    private static void displayMenu() {
        System.out.println("\nPlaylist Management");
        System.out.println("1) Display all songs");
        System.out.println("2) Sort songs by title");
        System.out.println("3) Sort songs by number of tags");
        System.out.println("4) Search for songs by tag");
        System.out.println("5) Search for a song by title");
        System.out.println("6) Add a tag to a song");
        System.out.println("7) Remove a tag from a song");
        System.out.println("8) Find the most popular song");
        System.out.println("9) Find the most common candidate tag");
        System.out.println("0) Exit");
        System.out.print("Select an option: ");
    }
}


private static void searchByTag(Song[] songs) {
    System.out.print("Enter tag to search: ");
    String tag = keyboard.nextLine();

    Song[] results = SongUtils.searchByTag(songs, tag);

    if (results.length == 0) {
        System.out.println("No songs found with that tag.");
    } else {
        for (Song s : results) {
            System.out.println(s.format());
        }
    }
}

private static void searchByTitle(Song[] songs) {
    SongUtils.sortSongsBySongTitle(songs);

    System.out.print("Enter song title: ");
    String title = keyboard.nextLine();

    Song found = SongUtils.searchBySongTitle(songs, title);

    if (found == null) {
        System.out.println("Song not found.");
    } else {
        System.out.println(found.format());
    }
}
}