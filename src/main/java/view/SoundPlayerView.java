package view;

import model.Mood;
import model.Playlist;
import model.Song;

import java.util.List;

public interface SoundPlayerView {

    String showMainMenu();

    int showSongsMenu();

    int showPlaylistsMenu();

    int showPlaybackMenu();

    String readString(String message);

    String readRequiredString(String message);

    int readIntInRange(String message, int min, int max);

    int readPositiveInt(String message);

    Mood readMood();

    boolean readYesNo(String message);

    void showSongs(List<Song> songs);

    void showPlaylists(List<Playlist> playlists);

    void showPlaylistDetails(Playlist playlist, int durationSeconds,
                             int playable, int notPlayable);

    void showMessage(String message);

    void showSuccess(String message);

    void showError(String message);

    void showWarning(String message);

    String formatDuration(int seconds);
}
