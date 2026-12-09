package playlistmaker.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.gson.Gson
import org.koin.androidx.compose.koinViewModel
import playlistmaker.domain.model.Track
import playlistmaker.ui.details.DetailsScreen
import playlistmaker.ui.main.DrawMainScreen
import playlistmaker.ui.playlist.PlaylistsScreen
import playlistmaker.ui.search.SearchScreen
import playlistmaker.ui.settings.DrawSettingsScreen
import playlistmaker.ui.view_model.PlaylistsViewModel
import playlistmaker.ui.view_model.SearchViewModel

enum class Routes(val route: String){
    MAIN("playlistmaker/ui/main"),
    SEARCH("playlistmaker/ui/search"),
    SETTINGS("playlistmaker/ui/settings"),
    PLAYLISTS("playlistmaker/ui/playlist"),
    DETAILS("details/{trackJson}"),

}

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = Routes.MAIN.route,
    navController: NavHostController,
    gson: Gson,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Routes.MAIN.route) {
            DrawMainScreen(
                navigateToSearch = { navController.navigate(Routes.SEARCH.route) },
                navigateToPlaylists = { navController.navigate(Routes.PLAYLISTS.route) },
                navigateToFavourites = {  },
                navigateToSettings = { navController.navigate(Routes.SETTINGS.route) },
            )
        }




        composable(route = Routes.SEARCH.route) {
            val searchViewModel: SearchViewModel = koinViewModel()
            SearchScreen(
                modifier = modifier,
                searchViewModel = searchViewModel,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = Routes.PLAYLISTS.route) {
            val playlistsViewModel: PlaylistsViewModel = koinViewModel()
            PlaylistsScreen(
                modifier = modifier,
                playlistsViewModel = playlistsViewModel,
                {},
                { index ->
                   // val trackJson = playlistsViewModel.getTrackJson(index)
                    //navController.navigate("${Routes.DETAILS.route}?trackJson=$trackJson")
                } ,
                navigateBack = { navController.popBackStack() }
            )
        }


        composable(
            route = Routes.DETAILS.route
        ) { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                //DetailsScreen(track = track)
            }
        }

        composable(route = Routes.SETTINGS.route) {
            DrawSettingsScreen(

            )
        }



    }
}



