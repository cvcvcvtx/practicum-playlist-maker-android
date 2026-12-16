package playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import playlistmaker.domain.model.Track

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>

    fun getTrackByNameAndArtist(track: Track): Flow<Track?>

    fun getTrackById(trackId: Long): Flow<Track?>

    fun getFavoriteTracks(): Flow<List<Track>>

    suspend fun saveTrack(track: Track)

    suspend fun addTrackToPlaylist(trackId: Long, playlistId: Long)

    suspend fun removeTrackFromPlaylist(trackId: Long, playlistId: Long)

    suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean)
}