package playlistmaker.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.google.gson.Gson
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import playlistmaker.domain.model.Track
import playlistmaker.ui.details.DetailsScreen
import playlistmaker.ui.favorites.FavoritesScreen
import playlistmaker.ui.main.DrawMainScreen
import playlistmaker.ui.newplaylist.NewPlaylistScreen
import playlistmaker.ui.playlist.PlaylistScreen
import playlistmaker.ui.playlist.PlaylistsScreen
import playlistmaker.ui.search.SearchScreen
import playlistmaker.ui.settings.DrawSettingsScreen
import playlistmaker.ui.view_model.DetailsViewModel
import playlistmaker.ui.view_model.FavoritesViewModel
import playlistmaker.ui.view_model.PlaylistViewModel
import playlistmaker.ui.view_model.PlaylistsViewModel
import playlistmaker.ui.view_model.SearchViewModel

enum class Routes(val route: String) {
    MAIN("playlistmaker/ui/main"),
    SEARCH("playlistmaker/ui/search"),
    SETTINGS("playlistmaker/ui/settings"),
    PLAYLISTS("playlistmaker/ui/playlist"),
    PLAYLIST("playlistmaker/ui/playlist/{playlistId}"),
    FAVORITES("playlistmaker/ui/favorites"),
    NEW_PLAYLIST("playlistmaker/ui/new_playlist"),
    DETAILS("details/{trackJson}"),
}

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = Routes.MAIN.route,
    navController: NavHostController,
    gson: Gson,
) {
    val navigateToTrackDetails: (Track) -> Unit = { track ->
        val trackJson = Uri.encode(gson.toJson(track))
        navController.navigate(
            Routes.DETAILS.route.replace("{trackJson}", trackJson)
        )
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Routes.MAIN.route) {
            DrawMainScreen(
                navigateToSearch = { navController.navigate(Routes.SEARCH.route) },
                navigateToPlaylists = { navController.navigate(Routes.PLAYLISTS.route) },
                navigateToFavourites = { navController.navigate(Routes.FAVORITES.route) },
                navigateToSettings = { navController.navigate(Routes.SETTINGS.route) },
            )
        }

        composable(route = Routes.SEARCH.route) {
            val searchViewModel: SearchViewModel = koinViewModel()
            SearchScreen(
                modifier = modifier,
                searchViewModel = searchViewModel,
                navigateToDetails = navigateToTrackDetails,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = Routes.FAVORITES.route) {
            val favoritesViewModel: FavoritesViewModel = koinViewModel()
            FavoritesScreen(
                favoritesViewModel = favoritesViewModel,
                navigateToDetails = navigateToTrackDetails,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = Routes.PLAYLISTS.route) {
            val playlistsViewModel: PlaylistsViewModel = koinViewModel()
            PlaylistsScreen(
                modifier = Modifier,
                playlistsViewModel = playlistsViewModel,
                addNewPlaylist = { navController.navigate(Routes.NEW_PLAYLIST.route) },
                navigateToPlaylist = { playlistId ->
                    navController.navigate(
                        Routes.PLAYLIST.route.replace("{playlistId}", playlistId.toString())
                    )
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.PLAYLIST.route,
            arguments = listOf(navArgument("playlistId") { type = NavType.LongType })
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId")
                ?: return@composable
            val playlistViewModel: PlaylistViewModel = koinViewModel {
                parametersOf(playlistId)
            }
            PlaylistScreen(
                playlistViewModel = playlistViewModel,
                navigateToTrack = navigateToTrackDetails,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = Routes.NEW_PLAYLIST.route) {
            val playlistsViewModel: PlaylistsViewModel = koinViewModel()
            NewPlaylistScreen(
                playlistsViewModel = playlistsViewModel,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.DETAILS.route,
            arguments = listOf(navArgument("trackJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                val detailsViewModel: DetailsViewModel = koinViewModel()
                val playlists by detailsViewModel.playlists.collectAsState()
                val isFavorite by detailsViewModel.isFavorite.collectAsState()

                LaunchedEffect(track.id) {
                    detailsViewModel.loadTrack(track)
                }

                DetailsScreen(
                    track = track,
                    playlists = playlists,
                    isFavorite = isFavorite,
                    navigateBack = { navController.popBackStack() },
                    onToggleFavorite = { detailsViewModel.toggleFavorite() },
                    onAddToPlaylist = { playlistId ->
                        detailsViewModel.addTrackToPlaylist(playlistId)
                    }
                )
            }
        }

        composable(route = Routes.SETTINGS.route) {
            DrawSettingsScreen()
        }
    }
}
