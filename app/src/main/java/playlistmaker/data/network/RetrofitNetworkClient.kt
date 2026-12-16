package playlistmaker.data.network

import kotlinx.coroutines.CancellationException
import playlistmaker.data.NetworkClient
import playlistmaker.data.dto.BaseResponse
import playlistmaker.data.dto.TracksSearchRequest
import playlistmaker.data.dto.TracksSearchResponse
import retrofit2.HttpException
import java.io.IOException

class RetrofitNetworkClient(
    private val api: ITunesApiService,
) : NetworkClient {

    override suspend fun doRequest(dto: Any): BaseResponse {
        return try {
            when (dto) {
                is TracksSearchRequest -> api.searchTracks(
                    query = dto.expression,
                    media = "music",
                    entity = "song",
                    limit = 50,
                ).apply {
                    resultCode = 200
                }

                else -> BaseResponse().apply {
                    resultCode = 400
                    errorMessage = "Invalid request type: expected TracksSearchRequest"
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: HttpException) {
            BaseResponse().apply {
                resultCode = e.code()
                errorMessage = "HTTP error: ${e.message()}"
            }
        } catch (e: IOException) {
            BaseResponse().apply {
                resultCode = -1
                errorMessage = "Network error: ${e.message ?: "Unknown IO error"}"
            }
        } catch (e: Exception) {
            BaseResponse().apply {
                resultCode = -2
                errorMessage = "Unexpected error: ${e.message ?: "Unknown error"}"
            }
        }
    }
}
