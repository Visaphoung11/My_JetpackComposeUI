package kh.com.chang.developer.kotlin.jetpack.learningjetpackcompose.homework2

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@SuppressLint("CoroutineCreationDuringComposition", "SuspiciousIndentation")
@Composable
fun CustomTextButtonWithStates() {
    //   State Management
    var isLoading by remember { mutableStateOf(false) } // Controls the loading spinner
    var isEnabled by remember { mutableStateOf(true) } // Controls the built-in disabled state
    // 2. Loading build in Simulation Coroutine
    val scope = rememberCoroutineScope()

    // The onClick logic to start the loading simulation

    val onClickAction: () -> Unit = {
        isLoading = true
        isEnabled = false
    }// Simulate a delay for 3 seconds
    scope.launch {
        delay(3000)
        isLoading = false
        isEnabled = true
    }
    Box(
        modifier = Modifier.fillMaxWidth().padding(top = 90.dp),
        contentAlignment = Alignment.Center
    ) {
        FilledTonalButton(
            onClick = onClickAction,
            enabled = isEnabled,
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.primary,
            ),
            modifier = Modifier.width(150.dp)
        ) {
            // Here is the condition content loading state

            if (isLoading){
                CircularProgressIndicator(
                    modifier = Modifier.size(26.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.primary
                )
            } else {
                Text("Login")
            }

        }
    }

}

@Preview(showBackground = true)
@Composable
fun MyPreviewButton (){
    CustomTextButtonWithStates()
}
