package kh.com.chang.developer.kotlin.jetpack.learningjetpackcompose.homework2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.AccountCircle

import androidx.compose.material.icons.filled.Menu

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

import androidx.compose.material3.LocalTextStyle

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kh.com.chang.developer.kotlin.jetpack.learningjetpackcompose.ui.theme.LearningJetpackComposeTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyScreen() {
    var searchText by remember { mutableStateOf("") }
// Add state for tabs

    // Define custom colors
    val customTopBarBg = Color(0xFF4CAF50) // A shade of green for the top bar background
    val customSearchFieldBg = Color(0xFFF0F0F0) // A light gray for the search field background

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        OutlinedTextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            placeholder = {
                                Text(
                                    "Search product",
                                    color = Color.DarkGray,
                                    modifier = Modifier.fillMaxWidth(),
                                    textAlign = TextAlign.Center // Use textAlign for centering Text
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(30.dp),
                            singleLine = true,
                            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center), // Center the input text
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = customSearchFieldBg,
                                unfocusedContainerColor = customSearchFieldBg,
                                disabledContainerColor = customSearchFieldBg,
                                // You can also customize other colors like border and text color here
                                focusedBorderColor = Color.Transparent, // Make border invisible when focused
                                unfocusedBorderColor = Color.Transparent, // Make border invisible when unfocused
                                cursorColor = Color.Black // Customize the cursor color
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Menu, contentDescription = null, tint = Color.White)
                    }
                },
             actions =  {
                 BadgedBox(
                     badge = {
                         Badge(
                             containerColor = Color.Red,
                             contentColor = Color.Yellow
                         ) {
                             Text("9") // Number badge for unread items
                         }
                     }
                 ) {
                     IconButton(onClick = {/* handle action */}) {
                         Icon(Icons.Filled.AccountCircle, contentDescription = "Profile", tint = Color.Blue)
                     }
                 }
            },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = customTopBarBg, // Apply the background color here
                    titleContentColor = Color.White, // Set title color if needed
                    navigationIconContentColor = Color.White, // Set icon color
                    actionIconContentColor = Color.White // Set action icon color
                )
            )
        }
    )  { innerPadding ->
        var selectedTabIndex by remember { mutableIntStateOf(0) }
        val categories = listOf("All Products", "Electronics", "Clothing")

        // Sample data (filterable by searchText and tabs)
        val allProducts = listOf(
            "Laptop" to "Electronics",
            "Phone" to "Electronics",
            "T-Shirt" to "Clothing",
            "Jeans" to "Clothing",
            "Headphones" to "Electronics",
            "Iphone" to "Samsung",
            "Laptop" to "Desktop"
        )
        val filteredProducts = allProducts.filter { (name, category) ->
            name.contains(searchText, ignoreCase = true) &&
                    (selectedTabIndex == 0 || category == categories[selectedTabIndex])
        }
        Text(
            text = "Showing ${filteredProducts.size} items (search: '$searchText', tab: ${categories[selectedTabIndex]})",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )

        Column(modifier = Modifier.padding(innerPadding)) {
            // We'll add buttons here in the next steps
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredProducts) { (productName, _) ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = productName,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            // Placeholder for buttons (Step 4 will fill this)
                            Text("Add to cart", color = Color.DarkGray)
                        }
                    }
                }
            }
        }
    }


}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LearningJetpackComposeTheme {
        MyScreen()

    }
}