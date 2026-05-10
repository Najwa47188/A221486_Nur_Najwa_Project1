package com.example.a221486_cikguizwan_project1

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun MeScreen(viewModel: FitViewModel, navController: NavHostController, snackbarHostState: SnackbarHostState) {
    // Collect state dari ViewModel
    val uiState by viewModel.uiState.collectAsState()


    LaunchedEffect(Unit) {

        val status = snackbarHostState
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        // 1. App Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("GoFit", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.weight(1f))
            Text(uiState.name, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Default.AccountCircle, contentDescription = null, tint = Color(0xFF8BC34A), modifier = Modifier.size(28.dp))
        }

        // 2. Header Gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Brush.verticalGradient(listOf(Color(0xFF4DB6AC), Color(0xFF81D4FA))))
                .padding(20.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Row(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
                    // Guna AutoMirrored untuk DirectionsRun (ikut suggestion Android Studio)
                    Icon(Icons.AutoMirrored.Filled.DirectionsRun, null, tint = Color.White)
                    Icon(Icons.Default.Restaurant, null, tint = Color.White)
                    Icon(Icons.Default.NightlightRound, null, tint = Color.White)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "Set targets, track your everyday activities,\nand reach new milestones.",
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(15.dp))
                OutlinedButton(
                    onClick = { navController.navigate("together") },
                    border = BorderStroke(1.dp, Color.White)
                ) {
                    Text("Set goals", color = Color.White)
                }
            }
        }

        // 3. Steps Section
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, null, tint = Color(0xFF8BC34A), modifier = Modifier.size(30.dp))
                Text(" 0", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8BC34A))
                Text("/6000 steps", color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text("No recorded step data", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.Gray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = Color(0xFFEEEEEE))
        }

        // 4. Grid Aktiviti
        Column {
            Row(Modifier.fillMaxWidth().height(140.dp)) {
                // Sini punca error 'weight': Compiler keliru antara Modifier.weight dan uiState.weight
                // Pastikan guna Modifier.weight(1f) dengan betul
                FeatureCell("Running", "Start", R.drawable.running, Modifier.weight(1f)) {
                    navController.navigate("details/Running")
                }
                FeatureCell("Food", "Add", R.drawable.food, Modifier.weight(1f)) {
                    navController.navigate("details/Food")
                }
                FeatureCell("Weight", uiState.weight, R.drawable.weight, Modifier.weight(1f), "Record") {
                    navController.navigate("details/Weight")
                }
            }
            Row(Modifier.fillMaxWidth().height(140.dp)) {
                FeatureCell("Water", "0", R.drawable.water, Modifier.weight(1f), "+") {
                    navController.navigate("details/Water")
                }
                FeatureCell("Heart rate", "", R.drawable.heart, Modifier.weight(1f)) {
                    navController.navigate("details/Heart Rate")
                }
                FeatureCell("Walking", "Start", R.drawable.walking, Modifier.weight(1f)) {
                    navController.navigate("details/Walking")
                }
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun FeatureCell(title: String, value: String, img: Int, modifier: Modifier, btnText: String = "", onClick: () -> Unit) {
    Box(modifier = modifier
        .border(0.5.dp, Color(0xFFF5F5F5))
        .padding(8.dp)
        .clickable { onClick() }
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize()) {
            Image(painterResource(img), null, modifier = Modifier.size(30.dp))
            Spacer(modifier = Modifier.height(8.dp))

            // Fix warning: Guna ifEmpty (Kotlin Style)
            val displayValue = value.ifEmpty { "" }

            if (displayValue.isNotEmpty() && displayValue != "Start") {
                Text(displayValue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Text(title, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.weight(1f))
            if (btnText.isNotEmpty() || value == "Start") {
                OutlinedButton(
                    onClick = onClick,
                    modifier = Modifier.height(32.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(1.dp, Color(0xFFE0E0E0))
                ) {
                    Text(if(btnText.isNotEmpty()) btnText else value, fontSize = 11.sp, color = if(value == "Start") Color(0xFF8BC34A) else Color.Gray)
                }
            }
        }
    }
}