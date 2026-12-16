package playlistmaker

import android.app.Application
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import playlistmaker.data.di.repositoryModule
import playlistmaker.ui.view_model.DetailsViewModel
import playlistmaker.ui.view_model.FavoritesViewModel
import playlistmaker.ui.view_model.PlaylistViewModel
import playlistmaker.ui.view_model.PlaylistsViewModel
import playlistmaker.ui.view_model.SearchViewModel

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get())
                }
                viewModel {
                    PlaylistsViewModel(get(), get())
                }
                viewModel {
                    DetailsViewModel(get(), get())
                }
                viewModel {
                    FavoritesViewModel(get())
                }
                viewModel { params ->
                    PlaylistViewModel(get(), params.get<Long>(0))
                }
            }
            modules(repositoryModule, viewModelModule)
        }
    }
}
