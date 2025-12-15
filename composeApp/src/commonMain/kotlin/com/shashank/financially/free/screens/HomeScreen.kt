package com.shashank.financially.free.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.shashank.financially.free.components.CategoryFilterRow


@Composable
fun HomeScreen(
    onNavigateToProfile: () -> Unit = {}
) {
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Stocks", "Mutual Funds", "Property", "Gold", "Cash")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp)) // Added a spacer to separate from the card

        Card(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors().copy(containerColor = Color(0xff161F32))
        ) {
            Column(
                modifier = Modifier.padding(
                    top = 12.dp,
                    start = 8.dp,
                    end = 8.dp,
                    bottom = 16.dp
                )
            ) {
                Text(
                    "Total Net Worth",
                    color = Color.White,
                    fontSize = 14.sp
                )
                Text(
                    "₹ 5000.00",
                    color = Color.White,
                    fontSize = 32.sp
                )
                Text(
                    "Includes assets in INR and USD (converted @ ₹83.5)",
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(64.dp))
            }

        }
        CategoryFilterRow(
            categories = categories,
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Selected: $selectedCategory")

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Preview(backgroundColor = 0xFFFFFFFF, showBackground = true)
@Composable
fun PreviewHomeScreen() {
    HomeScreen()
}