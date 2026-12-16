package playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import playlistmaker.domain.api.PlaylistsRepository
import playlistmaker.domain.api.TracksRepository
import playlistmaker.domain.model.Playlist
import playlistmaker.domain.model.Track

class PlaylistsViewModel(
    private val playlistsRepository: PlaylistsRepository,
    private val tracksRepository: TracksRepository,
) : ViewModel() {

    val playlists: Flow<List<Playlist>> = flow {
        val collectedPlaylists = mutableListOf<Playlist>()
        playlistsRepository.getAllPlaylists().collect { playlists ->
            collectedPlaylists.clear()
            collectedPlaylists.addAll(playlists)
            emit(collectedPlaylists.toList())
        }
    }

    val favoriteList: Flow<List<Track>> = tracksRepository.getFavoriteTracks()

    suspend fun createNewPlayList(namePlaylist: String, description: String) {
        playlistsRepository.addNewPlaylist(namePlaylist, description, null)
    }

    suspend fun addTrackToPlaylist(trackId: Long, playlistId: Long) {
        tracksRepository.addTrackToPlaylist(trackId, playlistId)
    }

    suspend fun toggleFavorite(track: Track, isFavorite: Boolean) {
        tracksRepository.updateTrackFavoriteStatus(track, isFavorite)
    }

    suspend fun removeTrackFromPlaylist(trackId: Long, playlistId: Long) {
        tracksRepository.removeTrackFromPlaylist(trackId, playlistId)
    }

    suspend fun deletePlaylistById(id: Long) {
        playlistsRepository.deletePlaylistById(id)
    }

    suspend fun isExist(track: Track): Track? {
        return tracksRepository.getTrackByNameAndArtist(track = track).firstOrNull()
    }
}
