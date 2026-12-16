package playlistmaker.data.di

import org.koin.dsl.module
import playlistmaker.data.NetworkClient
import playlistmaker.data.database.DatabaseMock
import playlistmaker.data.network.ITunesApiService
import playlistmaker.data.network.RetrofitNetworkClient
import playlistmaker.data.repository.PlaylistsRepositoryImpl
import playlistmaker.data.repository.TracksRepositoryImpl
import playlistmaker.domain.api.PlaylistsRepository
import playlistmaker.domain.api.TracksRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val ITUNES_BASE_URL = "https://itunes.apple.com/"

val repositoryModule = module {
    single<ITunesApiService> {
        Retrofit.Builder()
            .baseUrl(ITUNES_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ITunesApiService::class.java)
    }
    single<NetworkClient> {
        RetrofitNetworkClient(get())
    }

    single { DatabaseMock() }
    single<TracksRepository> {
        TracksRepositoryImpl(get(), get())
    }
    single<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }
}
