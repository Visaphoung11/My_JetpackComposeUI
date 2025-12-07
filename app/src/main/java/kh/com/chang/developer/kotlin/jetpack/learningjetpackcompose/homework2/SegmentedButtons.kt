package kh.com.chang.developer.kotlin.jetpack.learningjetpackcompose.homework2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun SingleSelectSegmentedButtonExample() {
    // State: Tracks the index of the currently selected button
    var selectedIndex by remember { mutableStateOf(0) }

    val options = listOf("Daily", "Weekly", "Monthly")

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Report View:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        // Key Composable: SingleChoiceSegmentedButtonRow
        SingleChoiceSegmentedButtonRow(
            // Modifier to control the width and apply padding
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEachIndexed { index, label ->
                // The actual button component inside the Row
                SegmentedButton(
                    selected = selectedIndex == index, // <-- selected/unselected behavior
                    onClick = { selectedIndex = index },
                    shape = RoundedCornerShape(9.dp),
                    // Customization of Colors and Border
                    colors = SegmentedButtonDefaults.colors(
                        activeContainerColor = Color(0xFFE0B0FF),
                        inactiveContainerColor = Color.White,
                        activeContentColor = Color.Black,
                        inactiveContentColor = Color.Gray,
                        activeBorderColor = Color(0xFF6A1B9A),
                        inactiveBorderColor = Color.LightGray
                    ),

                    border = BorderStroke(2.dp, if (selectedIndex == index) Color(0xFF6A1B9A) else Color.LightGray)
                ) {
                    Text(label)
                }
            }
            println(selectedIndex)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Selected: ${options[selectedIndex]}")
    }
}

@Preview(showBackground = true)
@Composable
fun SingleSelectSegmentedButtonExamplePreview(){
    SingleSelectSegmentedButtonExample()
}
