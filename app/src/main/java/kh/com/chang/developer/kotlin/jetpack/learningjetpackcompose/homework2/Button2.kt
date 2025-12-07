package kh.com.chang.developer.kotlin.jetpack.learningjetpackcompose.homework2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp

@Composable
fun StyledSettingsIconButton(){
    FilledIconButton(
        onClick = { /* Handle click */ },
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = MaterialTheme.colorScheme.primary, // Using theme primary color
            contentColor = Color.White // White icon color
        )

    ) {
        Icon(
            Icons.Filled.Settings,
            contentDescription = "Checkmark",
            tint = Color.DarkGray,
            modifier = Modifier.size(25.dp)

        )
    }
}
@Composable // Filled Tonal Button
fun TonalButtonExample() {
    Column (   //  Use a Column for vertical arrangement of buttons. I can either use a Column() or a Box()
        modifier = Modifier.fillMaxWidth().padding(top = 70.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        FilledTonalButton(
            onClick = { /* Handle click */ },
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.primary,
            ),
            shape = CutCornerShape(
                topStart = 8.dp,
                bottomEnd = 8.dp,
                topEnd = 8.dp,
                bottomStart = 8.dp
            )
        ) {
            Text("Tonal Button")
        }
        Spacer(modifier = Modifier.padding(10.dp))

        Box(  // Outlined Button
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            OutlinedButton(
                onClick = { /* Handle click */ },
                border = BorderStroke(2.dp, Color.Red), // Custom border thickness and color
                shape = CircleShape, // Fully circular shape
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.Red // Red text/icon color
                )
            ) {
                Text("Outlined Button")
            }
            Spacer(modifier = Modifier.padding(10.dp))

        }
        /**
         * Similar to the Filled button
         * but with a more pronounced shadow/elevation by default.
         */
        ElevatedButton(
            onClick = { /* Handle click */ },
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 10.dp,
                pressedElevation = 2.dp
            ),
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(
                topStart = 20.dp,
                bottomEnd = 20.dp,
                topEnd = 20.dp,
                bottomStart = 20.dp
            )
        ) {
            Text("Elevated Button")
        }
        Spacer(modifier = Modifier.padding(10.dp))

        TextButton(
            onClick = { /* Handle click */ },
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.onSecondaryFixedVariant,
            ),

            ) {
            Text("Text Button")

        }
    }

}






@Preview(showBackground = true)
@Composable
fun MyPreview(){
//    StyledSettingsIconButton()
    TonalButtonExample()

}