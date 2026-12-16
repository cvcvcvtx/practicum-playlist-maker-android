package playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import playlistmaker.domain.api.PlaylistsRepository
import playlistmaker.domain.model.Playlist

class PlaylistViewModel(
    playlistsRepository: PlaylistsRepository,
    playlistId: Long,
) : ViewModel() {
    val playlist: Flow<Playlist?> = playlistsRepository.getPlaylist(playlistId)
}
