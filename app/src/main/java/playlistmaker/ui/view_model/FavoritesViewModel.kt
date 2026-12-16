package playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import playlistmaker.domain.api.TracksRepository
import playlistmaker.domain.model.Track

class FavoritesViewModel(
    tracksRepository: TracksRepository,
) : ViewModel() {

    val favoriteTracks: Flow<List<Track>> = tracksRepository.getFavoriteTracks()
}
