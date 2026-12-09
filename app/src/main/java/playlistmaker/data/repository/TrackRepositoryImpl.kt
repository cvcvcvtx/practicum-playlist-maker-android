package playlistmaker.data.repository

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import playlistmaker.data.NetworkClient
import playlistmaker.data.database.DatabaseMock
import playlistmaker.data.dto.TrackDto
import playlistmaker.data.dto.TracksSearchRequest
import playlistmaker.data.dto.TracksSearchResponse
import playlistmaker.domain.api.TracksRepository
import playlistmaker.domain.model.Track

class TracksRepositoryImpl(
    private val database: DatabaseMock
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        return database.searchTracks(expression)
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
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

val listTracks = listOf(
    Track(
        id = 1,
        trackName = "Yesterday (Remastered 2009)",
        artistName = "The Beatles",
        trackTime = "2:55",
        image = "",
        favorite = false,
    ),

    Track(
        id = 2,
        trackName = "Here Comes The Sun (Remastered 2009)",
        artistName = "The Beatles",
        trackTime = "4:01",
        image = "",
        favorite = false,
    ),

    Track(
        id = 3,
        trackName = "No Reply",
        artistName = "The Beatles",
        trackTime = "5:12",
        image = "",
        favorite = false,
    ),

    Track(
        id = 4,
        trackName = "Let It Be",
        artistName = "The Beatles",
        trackTime = "6:01",
        image = "",
        favorite = false,
    ),

    Track(
        id = 5,
        trackName = "Girl",
        artistName = "The Beatles",
        trackTime = "4:11",
        image = "",
        favorite = false,
    ),

    Track(
        id = 6,
        trackName = "Michelle",
        artistName = "The Beatles",
        trackTime = "3:01",
        image = "",
        favorite = false,
    ),

    Track(
        id = 7,
        trackName = "Eleanor Rigby",
        artistName = "The Beatles",
        trackTime = "6:12",
        image = "",
        favorite = false,
    ),

    Track(
        id = 8,
        trackName = "Come Together",
        artistName = "The Beatles",
        trackTime = "4:09",
        image = "",
        favorite = false,
    ),
)