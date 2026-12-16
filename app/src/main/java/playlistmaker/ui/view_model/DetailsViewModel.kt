package playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import playlistmaker.domain.api.PlaylistsRepository
import playlistmaker.domain.api.TracksRepository
import playlistmaker.domain.model.Playlist
import playlistmaker.domain.model.Track

class DetailsViewModel(
    private val tracksRepository: TracksRepository,
    private val playlistsRepository: PlaylistsRepository,
) : ViewModel() {

    private var currentTrack: Track? = null

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    val playlists: StateFlow<List<Playlist>> = _playlists.asStateFlow()

    init {
        refreshPlaylists()
    }

    fun loadTrack(track: Track) {
        currentTrack = track
        _isFavorite.value = track.favorite
        viewModelScope.launch(Dispatchers.IO) {
            // В результатах поиска состояние «Избранное» может быть устаревшим —
            // берём актуальное значение из хранилища.
            val savedTrack = tracksRepository.getTrackByNameAndArtist(track).firstOrNull()
            if (savedTrack != null) {
                _isFavorite.value = savedTrack.favorite
            }
        }
    }

    fun toggleFavorite() {
        val track = currentTrack ?: return
        val newFavoriteState = !_isFavorite.value
        _isFavorite.value = newFavoriteState
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.updateTrackFavoriteStatus(track, newFavoriteState)
        }
    }

    fun addTrackToPlaylist(playlistId: Long) {
        val track = currentTrack ?: return
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.addTrackToPlaylist(track.id, playlistId)
            refreshPlaylists()
        }
    }

    private fun refreshPlaylists() {
        viewModelScope.launch(Dispatchers.IO) {
            playlistsRepository.getAllPlaylists().firstOrNull()?.let { loadedPlaylists ->
                _playlists.value = loadedPlaylists
            }
        }
    }
}
