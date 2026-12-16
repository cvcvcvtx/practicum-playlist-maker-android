package playlistmaker.data.repository

import kotlinx.coroutines.flow.Flow
import playlistmaker.data.NetworkClient
import playlistmaker.data.database.DatabaseMock
import playlistmaker.data.dto.TrackDto
import playlistmaker.data.dto.TracksSearchRequest
import playlistmaker.data.dto.TracksSearchResponse
import playlistmaker.domain.api.TracksRepository
import playlistmaker.domain.model.Track
import java.io.IOException
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    private val database: DatabaseMock,
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode != 200) {
            throw IOException(response.errorMessage.ifBlank { "Server error: ${response.resultCode}" })
        }
        val searchResponse = response as? TracksSearchResponse
            ?: throw IOException("Unexpected response type")
        return searchResponse.results.orEmpty().map { it.toDomain() }
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
    }

    override fun getTrackById(trackId: Long): Flow<Track?> {
        return database.getTrackById(trackId)
    }

    override suspend fun saveTrack(track: Track) {
        database.insertTrack(track)
    }

    override suspend fun addTrackToPlaylist(trackId: Long, playlistId: Long) {
        database.addTrackToPlaylist(trackId, playlistId)
    }

    override suspend fun removeTrackFromPlaylist(trackId: Long, playlistId: Long) {
        database.removeTrackFromPlaylist(trackId, playlistId)
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.insertTrack(track.copy(favorite = isFavorite))
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return database.getFavoriteTracks()
    }
}

private fun TrackDto.toDomain(): Track = Track(
    id = id,
    trackName = trackName.orEmpty(),
    artistName = artistName.orEmpty(),
    trackTime = formatTrackTime(trackTimeMillis),
    image = artworkUrl100.orEmpty(),
    favorite = false,
)

private fun formatTrackTime(trackTimeMillis: Long): String {
    val totalSeconds = trackTimeMillis / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return String.format(Locale.getDefault(), "%d:%02d", minutes, seconds)
}
