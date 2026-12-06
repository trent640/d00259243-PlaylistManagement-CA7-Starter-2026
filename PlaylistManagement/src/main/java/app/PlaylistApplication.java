package app;

import business.Song;
import utils.SongFileUtils;
import utils.SongUtils;

import java.util.Scanner;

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
                    for (Song song : songs){
                        System.out.println(song.format());
                    }
                    break;
                case "2":
                    // Student B: sort by song title and display the playlist.
                    SongUtils.sortSongsBySongTitle(songs);
                    for (Song song : songs) {
                        System.out.println(song.format());
                    }
                    break;
                case "3":
                    // Student B: sort by number of tags and display the playlist.
                    SongUtils.sortSongsByNumTags(songs);
                    for (Song song: songs){
                        System.out.println(song.format());
                    }
                    break;
                case "4":
                    // Student A: search for songs with a specified tag and display matches.
                    System.out.print("Enter tag: ");
                    String tagToSearch = input.nextLine();
                    Song[] tagMatches = SongUtils.searchByTag(songs, tagToSearch);
                    if (tagMatches.length == 0) {
                        System.out.println("No songs found with that tag.");
                    } else {
                        for (Song song : tagMatches) {
                            System.out.println(song.format());
                        }
                    }
                    break;
                case "5":
                    // Student B: sort by title before searching for a song by title.
                    SongUtils.sortSongsBySongTitle(songs);
                    System.out.print("Enter song title: ");
                    String titleToFind = input.nextLine();
                    Song foundSong = SongUtils.searchBySongTitle(songs, titleToFind);
                    System.out.println(foundSong == null ? "Song not found." : foundSong.format());
                    break;
                case "6":
                    // Student A: select a song and add a tag.
                    SongUtils.sortSongsBySongTitle(songs);
                    System.out.print("Enter song title: ");
                    String addTitle = input.nextLine();
                    Song songToAddTag = SongUtils.searchBySongTitle(songs, addTitle);
                    if (songToAddTag == null) {
                        System.out.println("Song not found.");
                    } else {
                        System.out.print("Enter tag to add: ");
                        String newTag = input.nextLine();
                        System.out.println(songToAddTag.addTag(newTag)
                                ? "Tag added."
                                : "Tag not added (duplicate or invalid).");
                    }
                    break;
                case "7":
                    // Student B: select a song and remove a tag.
                    SongUtils.sortSongsBySongTitle(songs);
                    System.out.print("Enter song title: ");
                    String removeTitle = input.nextLine();
                    Song songToRemoveTag = SongUtils.searchBySongTitle(songs, removeTitle);
                    if (songToRemoveTag == null) {
                        System.out.println("Song not found.");
                    } else {
                        System.out.print("Enter tag to remove: ");
                        String oldTag = input.nextLine();
                        System.out.println(songToRemoveTag.removeTag(oldTag)
                                ? "Tag removed."
                                : "Tag not found.");
                    }
                    break;
                case "8":
                    // Student A: find and display the most popular song.
                    Song popular = SongUtils.findMostPopular(songs);
                    System.out.println(popular == null ? "No songs available." : popular.format());
                    break;
                case "9":
                    // Student B: supply candidate tags and find the most common tag.
                    String[] candidateTags = {"pop", "rock", "drums", "synths", "80s", "danceable"};
                    String commonTag = SongUtils.findMostCommonTag(songs, candidateTags);
                    System.out.println(commonTag == null
                            ? "No candidate tag found."
                            : "Most common tag: " + commonTag);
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


