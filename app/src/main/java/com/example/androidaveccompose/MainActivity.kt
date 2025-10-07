package com.example.androidaveccompose
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.androidaveccompose.ui.MainScreen
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { MainScreen() } }
    }
}

@Composable
fun App() {
    MaterialTheme {
        Greeting()
    }
}

@Composable
fun Greeting() {
    var count by remember { mutableStateOf(0) }

    // Box = conteneur qui permet d'aligner son contenu
    Box(
        modifier = Modifier.fillMaxSize(),              // occupe tout l'écran
        contentAlignment = Alignment.Center             // centre le contenu
    ) {
        Button(onClick = { count++ }) {
            Text(text = stringResource(R.string.btn_hello))
        }
    }
}

@Composable
fun AvatarWithBadge() {
    Box(modifier = Modifier.size(72.dp)) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier.matchParentSize()
        )
        Surface(
            color = MaterialTheme.colorScheme.error,
            shape = CircleShape,
            modifier = Modifier
                .size(16.dp)
                .align(Alignment.BottomEnd)
        ) {}
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    MaterialTheme { MainScreen() }
}