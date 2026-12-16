package playlistmaker.data.dto

import com.google.gson.annotations.SerializedName

data class TrackDto(
    @SerializedName("trackId")
    val id: Long = 0,
    val trackName: String = "",
    val artistName: String = "",
    val trackTimeMillis: Long = 0,
    @SerializedName("artworkUrl100")
    val artworkUrl100: String? = null,
)
