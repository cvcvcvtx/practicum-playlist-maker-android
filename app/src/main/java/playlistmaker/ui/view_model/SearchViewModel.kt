package playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import playlistmaker.data.database.DatabaseMock
import playlistmaker.data.repository.SearchHistoryRepositoryImpl
import playlistmaker.domain.api.TracksRepository

@OptIn(FlowPreview::class)
class SearchViewModel(
    private val tracksRepository: TracksRepository,
) : ViewModel() {
    private val searchHistoryRepository = SearchHistoryRepositoryImpl(DatabaseMock())
    private val _searchQuery = MutableStateFlow("")
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    private var lastFailedQuery: String? = null
    private var searchJob: Job? = null

    init {
        viewModelScope.launch {
            _searchQuery
                .debounce(1500)
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isNotBlank()) {
                        performSearch(query)
                    }
                }
        }
    }

    fun updateQuery(query: String) {
        _searchQuery.value = query
        if (query.isBlank()) {
            searchJob?.cancel()
            lastFailedQuery = null
            _searchScreenState.value = SearchState.Initial
        }
    }

    private fun performSearch(request: String, addToHistory: Boolean = true) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch(Dispatchers.IO) {
            _searchScreenState.value = SearchState.Searching
            if (addToHistory) {
                searchHistoryRepository.addToHistory(request)
            }
            try {
                val list = tracksRepository.searchTracks(expression = request)
                lastFailedQuery = null
                _searchScreenState.value = SearchState.Success(foundList = list)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                lastFailedQuery = request
                _searchScreenState.value = SearchState.Fail(e.message.orEmpty())
            }
        }
    }

    fun retryLastSearch() {
        lastFailedQuery?.let { query ->
            performSearch(query, addToHistory = false)
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        lastFailedQuery = null
        _searchScreenState.value = SearchState.Initial
    }

    suspend fun getHistoryList() = searchHistoryRepository.getHistory()
}
