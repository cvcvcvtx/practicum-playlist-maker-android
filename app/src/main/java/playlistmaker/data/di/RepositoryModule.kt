package playlistmaker.data.di

import org.koin.dsl.module
import playlistmaker.data.NetworkClient
import playlistmaker.data.database.DatabaseMock
import playlistmaker.data.network.RetrofitNetworkClient
import playlistmaker.data.repository.PlaylistsRepositoryImpl
import playlistmaker.data.repository.TracksRepositoryImpl
import playlistmaker.domain.api.PlaylistsRepository
import playlistmaker.domain.api.TracksRepository

val repositoryModule = module {
    single<NetworkClient> {
        RetrofitNetworkClient()
    }
    // Единая in-memory база: треки, избранное и плейлисты должны быть
    // согласованы между экранами Search, Favorites, Playlists и Details.
    single { DatabaseMock() }
    single<TracksRepository> {
        TracksRepositoryImpl(get())
    }
    single<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }
}
