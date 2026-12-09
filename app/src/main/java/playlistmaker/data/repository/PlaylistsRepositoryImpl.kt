package playlistmaker.data.repository

import kotlinx.coroutines.flow.Flow
import playlistmaker.data.database.DatabaseMock
import playlistmaker.domain.api.PlaylistsRepository
import playlistmaker.domain.model.Playlist

class PlaylistsRepositoryImpl(
    private val database: DatabaseMock
) : PlaylistsRepository {

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> {
        return database.getPlaylist(playlistId)
    }

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return database.getAllPlaylists()
    }

    override suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        database.addNewPlaylist(name, description, coverImageUri)
    }

    override suspend fun deletePlaylistById(id: Long) {
        database.deletePlaylistById(playlistId = id)
    }
}