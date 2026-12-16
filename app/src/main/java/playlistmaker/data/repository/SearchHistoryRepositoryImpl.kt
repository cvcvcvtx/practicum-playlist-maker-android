package playlistmaker.data.repository

import playlistmaker.data.database.DatabaseMock
import playlistmaker.domain.api.SearchHistoryRepository

class SearchHistoryRepositoryImpl(
    private val database: DatabaseMock
) : SearchHistoryRepository {

    override suspend fun getHistory(): List<String> {
        return database.getHistory()
    }

    override fun addToHistory(word: String) {
        database.addToHistory(word= word)
    }
}