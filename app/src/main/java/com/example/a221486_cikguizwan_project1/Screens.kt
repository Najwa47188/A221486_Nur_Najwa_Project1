package com.example.a221486_cikguizwan_project1

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

// --- 1. TOGETHER SCREEN (Borang Input Projek) ---
@Composable
fun TogetherScreen(viewModel: FitViewModel, navController: NavHostController) {
    var goalTitle by remember { mutableStateOf("") }
    var goalDesc by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp).verticalScroll(rememberScrollState())) {
        Text("Community Goals", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8BC34A))
        Text("SDG 3: Good Health and Well-being", fontSize = 12.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = goalTitle,
            onValueChange = { goalTitle = it },
            label = { Text("Health Goal (e.g. Daily Jogging)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = goalDesc,
            onValueChange = { goalDesc = it },
            label = { Text("Description / Notes") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (goalTitle.isNotBlank()) {
                    viewModel.addGoal(goalTitle, goalDesc)
                    navController.navigate("summary")
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8BC34A))
        ) {
            Text("SAVE TO SUMMARY", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(30.dp))
        // Gambar map dari Lab 4 diletakkan di bawah borang
        Image(painterResource(R.drawable.together_map), null, modifier = Modifier.fillMaxWidth().height(150.dp))
    }
}

// --- 2. SUMMARY SCREEN (Paparan List - Shared State) ---
@Composable
fun SummaryScreen(viewModel: FitViewModel, navController: NavHostController) {
    val goals by viewModel.goalsList.collectAsState()

    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(16.dp)) {
        Text("My Health Summary", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("History of your targets", fontSize = 12.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))

        if (goals.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No data yet. Add something in 'Together'!", color = Color.LightGray)
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(goals) { goal ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)),
                        border = BorderStroke(1.dp, Color(0xFFDCEDC8))
                    ) {
                        ListItem(
                            headlineContent = { Text(goal.title, fontWeight = FontWeight.Bold) },
                            supportingContent = { Text(goal.description) },
                            leadingContent = { Icon(Icons.Default.CheckCircle, tint = Color(0xFF8BC34A), contentDescription = null) }
                        )
                    }
                }
            }
        }
    }
}

// --- 3. PROFILE SCREENS (Kekalkan Gaya Lab 4) ---
@Composable
fun ProfileDisplayScreen(viewModel: FitViewModel, navController: NavHostController) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).background(Color.White), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("User Profile", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8BC34A))
        Spacer(modifier = Modifier.height(30.dp))

        ProfileDetailRow("Name", uiState.name)
        ProfileDetailRow("Age", uiState.age)
        ProfileDetailRow("Weight", uiState.weight)
        ProfileDetailRow("Gender", uiState.gender)

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = { navController.navigate("edit_profile") }, modifier = Modifier.fillMaxWidth().height(50.dp)) {
            Text("EDIT PROFILE")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("BACK")
        }
    }
}

@Composable
fun EditProfileScreen(viewModel: FitViewModel, navController: NavHostController) {
    val uiState by viewModel.uiState.collectAsState()
    var name by remember { mutableStateOf(uiState.name) }
    var age by remember { mutableStateOf(uiState.age) }
    var weight by remember { mutableStateOf(uiState.weight) }
    var gender by remember { mutableStateOf(uiState.gender) }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) {
        Text("Edit Details", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = age, onValueChange = { age = it }, label = { Text("Age") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = weight, onValueChange = { weight = it }, label = { Text("Weight") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = gender, onValueChange = { gender = it }, label = { Text("Gender") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                viewModel.updateProfile(name, age, weight, gender)
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8BC34A))
        ) { Text("SAVE CHANGES", fontWeight = FontWeight.Bold) }
    }
}

// --- 4. MORE & UTILS ---
@Composable
fun MoreScreen(navController: NavHostController) {
    val items = listOf("Profile", "Settings", "Help")
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
            Text("More", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        HorizontalDivider(thickness = 1.dp, color = Color(0xFFF5F5F5))
        items.forEach { item ->
            ListItem(
                headlineContent = { Text(item) },
                trailingContent = { Icon(Icons.Default.KeyboardArrowRight, null) },
                modifier = Modifier.clickable { if (item == "Profile") navController.navigate("profile_display") }
            )
        }
    }
}

@Composable
fun ProfileDetailRow(label: String, value: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(label, fontSize = 12.sp, color = Color.Gray)
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Medium)
        HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFEEEEEE))
    }
}

@Composable
fun HealthDetailScreen(activityName: String?, navController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp).background(Color.White), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Icon(Icons.Default.Info, null, modifier = Modifier.size(64.dp), tint = Color(0xFF4DB6AC))
        Text(text = activityName ?: "Activity", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Go Back")
        }
    }
}