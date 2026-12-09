package playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import playlistmaker.data.database.DatabaseMock
import playlistmaker.data.repository.PlaylistsRepositoryImpl
import playlistmaker.data.repository.TracksRepositoryImpl
import playlistmaker.domain.api.PlaylistsRepository
import playlistmaker.domain.api.TracksRepository
import playlistmaker.domain.model.Playlist
import playlistmaker.domain.model.Track

class PlaylistsViewModel() : ViewModel() {
    private val database = DatabaseMock()
    private val playlistsRepository: PlaylistsRepository = PlaylistsRepositoryImpl(database)
    private val tracksRepository: TracksRepository = TracksRepositoryImpl(database)

    val playlists: Flow<List<Playlist>> = flow {
        val collectedPlaylists = mutableListOf<Playlist>()
        playlistsRepository.getAllPlaylists().collect { playlist ->
            collectedPlaylists.addAll(playlist)
            emit(collectedPlaylists.toList())
        }
    }
    val favoriteList: Flow<List<Track>> = tracksRepository.getFavoriteTracks()

    fun createNewPlayList(namePlaylist: String, description: String) {
        viewModelScope.launch(Dispatchers.IO) {
            playlistsRepository.addNewPlaylist(namePlaylist, description, null)
        }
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