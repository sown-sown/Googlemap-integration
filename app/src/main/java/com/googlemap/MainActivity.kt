package com.googlemap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.googlemap.ui.theme.GoogleMapTheme
import com.mapbox.mapboxsdk.Mapbox
import com.mapbox.mapboxsdk.WellKnownTileServer
import com.mapbox.mapboxsdk.camera.CameraPosition
import com.mapbox.mapboxsdk.geometry.LatLng
import com.mapbox.mapboxsdk.maps.MapView
import com.mapbox.mapboxsdk.maps.Style

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GoogleMapTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Mapbox.getInstance(
                        applicationContext,
                        "YOUR_MAPBOX_ACCESS_TOKEN",
                        WellKnownTileServer.Mapbox
                    )

                    setContent {
                        OpenStreetMapDemo()
                    }
                }
            }
        }
    }
}

@Composable
fun OpenStreetMapDemo() {
    AndroidView(factory = { context ->
        MapView(context).apply {
            getMapAsync { map ->
                map.setStyle(
                    Style.Builder().fromUri("https://demotiles.maplibre.org/style.json")
                )
                map.cameraPosition = CameraPosition.Builder()
                    .target(LatLng(13.0827, 80.2707)) // Chennai
                    .zoom(12.0)
                    .build()
            }
        }
    }, modifier = Modifier.fillMaxSize())
}
