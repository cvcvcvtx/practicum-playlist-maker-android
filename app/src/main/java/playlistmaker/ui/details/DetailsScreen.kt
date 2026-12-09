package playlistmaker.ui.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.rounded.PlaylistAdd
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.PlaylistAdd
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android_dmitrikovvitaly.R
import playlistmaker.domain.model.Track

@Preview
@Composable
fun DetailsScreen(
    //track: Track,
    //navigateBack: () -> Unit
){

    Column(
       modifier = Modifier.fillMaxSize().statusBarsPadding()
    ){
        Row(
            modifier = Modifier.statusBarsPadding().fillMaxWidth().height(56.dp).padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    //navigateBack()
                          },
                modifier = Modifier.padding(12.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null
                )
            }



            Spacer(
                modifier = Modifier.weight(1f)
            )
        }



        Box(
            modifier = Modifier.padding(top = 26.dp, start = 24.dp, end = 24.dp)
                .clip(RoundedCornerShape(8.dp))
                .fillMaxWidth()
                .aspectRatio(1f)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ){
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                contentDescription = null
            )
        }

        Text(
            modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 24.dp),
            text = "Track name",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 12.dp),
            text = "Artist",
            fontSize = 14.sp,
        )

        Spacer(Modifier.weight(0.2f))

        Row(
            modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 48.dp)
        ){


            IconButton(
                onClick = {
                //
                },
                modifier = Modifier
                    .size(51.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.PlaylistAdd,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(Modifier.weight(1f))

            IconButton(
                onClick = {
                    //
                },
                modifier = Modifier
                    .size(51.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            ) {
                Icon(
                    imageVector = Icons.Rounded.FavoriteBorder,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }


        Row(Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp)){
            Text("Длительность")
            Spacer(Modifier.weight(1f))
            Text("3:45")
        }

        Spacer(Modifier.weight(0.8f))

    }

}