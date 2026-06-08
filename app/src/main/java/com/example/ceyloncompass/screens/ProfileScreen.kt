package com.example.ceyloncompass.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Wc
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.BorderStroke
import android.widget.Toast
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.PickVisualMediaRequest
import android.net.Uri
import android.content.Context
import androidx.compose.foundation.clickable
import coil.request.ImageRequest
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.example.ceyloncompass.ui.theme.LocalThemeToggle
import com.example.ceyloncompass.ui.theme.LocalDarkTheme

@Composable
fun ProfileScreen(
    paddingValues: PaddingValues = PaddingValues(),
    onNavigateToLogin: () -> Unit,
    onNavigateToSavedPlaces: () -> Unit = {}
) {
    var user by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser) }
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    if (user != null) {
        ProfileDetailsView(
            user = user!!,
            paddingValues = paddingValues,
            onSignOut = {
                FirebaseAuth.getInstance().signOut()
                user = null
                onNavigateToLogin()
            },
            onNavigateToSavedPlaces = onNavigateToSavedPlaces
        )
    } else {
        GuestProfileView(
            paddingValues = paddingValues,
            onNavigateToLogin = onNavigateToLogin
        )
    }
}

@Composable
fun ProfileDetailsView(
    user: FirebaseUser,
    paddingValues: PaddingValues,
    onSignOut: () -> Unit,
    onNavigateToSavedPlaces: () -> Unit = {}
) {
    val context = LocalContext.current
    val sharedPrefs = context.getSharedPreferences("profile_prefs", Context.MODE_PRIVATE)
    val toggleTheme = LocalThemeToggle.current
    val isDarkTheme = LocalDarkTheme.current
    var localPhotoUri by remember { 
        mutableStateOf(sharedPrefs.getString("profile_photo_uri_${user.uid}", null)?.let { Uri.parse(it) }) 
    }
    
    var localGender by remember { mutableStateOf(sharedPrefs.getString("gender_${user.uid}", "Not specified") ?: "Not specified") }
    var localOrigin by remember { mutableStateOf(sharedPrefs.getString("origin_${user.uid}", "Not specified") ?: "Not specified") }
    
    var isEditingProfile by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf(user.displayName ?: "") }
    var newGender by remember { mutableStateOf(localGender) }
    var newOrigin by remember { mutableStateOf(localOrigin) }
    
    var isDeletingAccount by remember { mutableStateOf(false) }
    
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            if (uri != null) {
                // Save to SharedPreferences
                sharedPrefs.edit().putString("profile_photo_uri_${user.uid}", uri.toString()).apply()
                localPhotoUri = uri
            }
        }
    )

    var showImageSourceDialog by remember { mutableStateOf(false) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview(),
        onResult = { bitmap ->
            if (bitmap != null) {
                val file = java.io.File(context.cacheDir, "profile_${user.uid}.jpg")
                file.outputStream().use { out ->
                    bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 100, out)
                }
                val uri = Uri.fromFile(file)
                sharedPrefs.edit().putString("profile_photo_uri_${user.uid}", uri.toString()).apply()
                localPhotoUri = uri
            }
        }
    )

    if (showImageSourceDialog) {
        AlertDialog(
            onDismissRequest = { showImageSourceDialog = false },
            title = { Text("Update Profile Picture", fontWeight = FontWeight.Bold, color = Color.Black) },
            text = { Text("Choose a source for your new profile picture.", color = Color.DarkGray) },
            confirmButton = {
                Button(
                    onClick = {
                        showImageSourceDialog = false
                        cameraLauncher.launch(null)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A693))
                ) { Text("Camera") }
            },
            dismissButton = {
                OutlinedButton(onClick = {
                    showImageSourceDialog = false
                    photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                }) { Text("Gallery", color = Color.DarkGray) }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(16.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .background(Color(0xFFF8F9FA))
            .verticalScroll(rememberScrollState())
    ) {
        // Stunning Header with Pattern
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF003B36), // Deep Jungle Green
                            Color(0xFF00897B), // Teal
                            Color(0xFF4DB6AC)  // Light Teal
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            // Subtle Background Pattern
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.05f),
                    radius = size.width * 0.4f,
                    center = androidx.compose.ui.geometry.Offset(size.width * 0.8f, 0f)
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.03f),
                    radius = size.width * 0.3f,
                    center = androidx.compose.ui.geometry.Offset(size.width * 0.2f, size.height * 0.8f)
                )
            }
            
            Text(
                text = "My Profile",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 80.dp)
            )
        }

        // Profile Card overlapping the header
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .offset(y = (-50).dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Profile Image with Premium Border
                Surface(
                    modifier = Modifier
                        .size(130.dp)
                        .clickable { showImageSourceDialog = true },
                    shape = CircleShape,
                    border = BorderStroke(4.dp, Color.White),
                    shadowElevation = 8.dp
                ) {
                    val displayPhoto = localPhotoUri ?: user.photoUrl
                    if (displayPhoto != null) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(displayPhoto)
                                .crossfade(true)
                                .build(),
                            contentDescription = "Profile Picture",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize().background(Color(0xFFE0F2F1)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Default Profile",
                                modifier = Modifier.size(72.dp),
                                tint = Color(0xFF00796B)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // User Name and Verified Badge
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = user.displayName ?: "Traveler",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1E293B) // Dark Slate
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = "Verified Tourist",
                        tint = Color(0xFF00A693),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(onClick = { isEditingProfile = true }, modifier = Modifier.size(32.dp)) {
                        Icon(imageVector = Icons.Default.Edit, contentDescription = "Edit Profile", modifier = Modifier.size(20.dp), tint = Color.Gray)
                    }
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // User Email
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Email",
                        tint = Color.Gray,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = user.email ?: "No email provided",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.Medium
                    )
                }


                
                if (isEditingProfile) {
                    AlertDialog(
                        onDismissRequest = { isEditingProfile = false },
                        title = { Text("Edit Profile Details", color = Color.Black) },
                        text = {
                            Column {
                                OutlinedTextField(
                                    value = newName,
                                    onValueChange = { newName = it },
                                    label = { Text("Display Name") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.Black,
                                        unfocusedTextColor = Color.Black,
                                        focusedBorderColor = Color(0xFF00A693),
                                        cursorColor = Color(0xFF00A693),
                                        focusedLabelColor = Color.DarkGray,
                                        unfocusedLabelColor = Color.Gray
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                var expandedGender by remember { mutableStateOf(false) }
                                val genderOptions = listOf("Male", "Female", "Other", "Prefer not to say")
                                
                                @OptIn(ExperimentalMaterial3Api::class)
                                ExposedDropdownMenuBox(
                                    expanded = expandedGender,
                                    onExpandedChange = { expandedGender = !expandedGender }
                                ) {
                                    OutlinedTextField(
                                        value = newGender,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Gender") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedGender) },
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedTextColor = Color.Black,
                                            unfocusedTextColor = Color.Black,
                                            focusedBorderColor = Color(0xFF00A693),
                                            focusedLabelColor = Color.DarkGray,
                                            unfocusedLabelColor = Color.Gray
                                        ),
                                        modifier = Modifier.fillMaxWidth().menuAnchor(),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedGender,
                                        onDismissRequest = { expandedGender = false },
                                        modifier = Modifier.background(Color.White)
                                    ) {
                                        genderOptions.forEach { selectionOption ->
                                            DropdownMenuItem(
                                                text = { Text(selectionOption, color = Color.Black) },
                                                onClick = {
                                                    newGender = selectionOption
                                                    expandedGender = false
                                                }
                                            )
                                        }
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                var expandedOrigin by remember { mutableStateOf(false) }
                                val originOptions = listOf("United Kingdom", "Germany", "India", "Australia", "France", "USA", "Russia", "China", "Canada", "Other")
                                
                                @OptIn(ExperimentalMaterial3Api::class)
                                ExposedDropdownMenuBox(
                                    expanded = expandedOrigin,
                                    onExpandedChange = { expandedOrigin = !expandedOrigin }
                                ) {
                                    OutlinedTextField(
                                        value = newOrigin,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Origin Country") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedOrigin) },
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedTextColor = Color.Black,
                                            unfocusedTextColor = Color.Black,
                                            focusedBorderColor = Color(0xFF00A693),
                                            focusedLabelColor = Color.DarkGray,
                                            unfocusedLabelColor = Color.Gray
                                        ),
                                        modifier = Modifier.fillMaxWidth().menuAnchor(),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedOrigin,
                                        onDismissRequest = { expandedOrigin = false },
                                        modifier = Modifier.background(Color.White)
                                    ) {
                                        originOptions.forEach { selectionOption ->
                                            DropdownMenuItem(
                                                text = { Text(selectionOption, color = Color.Black) },
                                                onClick = {
                                                    newOrigin = selectionOption
                                                    expandedOrigin = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        },
                        confirmButton = {
                            Button(
                                onClick = {
                                    val profileUpdates = com.google.firebase.auth.UserProfileChangeRequest.Builder()
                                        .setDisplayName(newName)
                                        .build()
                                    user.updateProfile(profileUpdates).addOnCompleteListener { task ->
                                        if (task.isSuccessful) {
                                            sharedPrefs.edit()
                                                .putString("gender_${user.uid}", newGender)
                                                .putString("origin_${user.uid}", newOrigin)
                                                .apply()
                                            localGender = newGender
                                            localOrigin = newOrigin
                                            Toast.makeText(context, "Profile updated successfully.", Toast.LENGTH_SHORT).show()
                                        } else {
                                            Toast.makeText(context, "Failed to update profile.", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                    isEditingProfile = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A693)),
                                shape = RoundedCornerShape(12.dp)
                            ) { Text("Save Changes") }
                        },
                        dismissButton = {
                            TextButton(onClick = { isEditingProfile = false }) { Text("Cancel", color = Color.Gray) }
                        },
                        containerColor = Color.White,
                        shape = RoundedCornerShape(24.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Spacer(modifier = Modifier.height(24.dp))

                // Extra Details (Settings Style)
                Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
                    Text("Personal Info", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray, modifier = Modifier.padding(start = 8.dp, bottom = 8.dp))
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            SettingsRow(
                                icon = Icons.Default.Wc,
                                iconBgColor = Color(0xFFE3F2FD),
                                iconColor = Color(0xFF1976D2),
                                title = "Gender",
                                value = localGender
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), modifier = Modifier.padding(start = 50.dp))
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            SettingsRow(
                                icon = Icons.Default.Public,
                                iconBgColor = Color(0xFFE8F5E9),
                                iconColor = Color(0xFF388E3C),
                                title = "Origin Country",
                                value = localOrigin
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), modifier = Modifier.padding(start = 50.dp))
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            SettingsRow(
                                icon = Icons.Default.Favorite,
                                iconBgColor = Color(0xFFFCE4EC),
                                iconColor = Color(0xFFE91E63),
                                title = "Saved Places",
                                value = "View my destinations",
                                onClick = onNavigateToSavedPlaces
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), modifier = Modifier.padding(start = 50.dp))
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            SettingsRow(
                                icon = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                                iconBgColor = Color(0xFFE1BEE7),
                                iconColor = Color(0xFF8E24AA),
                                title = "Dark Mode",
                                value = if (isDarkTheme) "On" else "Off",
                                onClick = { toggleTheme() }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Account Management (Settings Style)
                Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
                    Text("Account Management", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray, modifier = Modifier.padding(start = 8.dp, bottom = 8.dp))
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // Logout Row
                            Row(
                                modifier = Modifier.fillMaxWidth().clickable { onSignOut() }.padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier.size(40.dp).background(Color(0xFFFFF3E0), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Logout", tint = Color(0xFFF57C00), modifier = Modifier.size(20.dp))
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Text("Log Out", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.Black, modifier = Modifier.weight(1f))
                                Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), modifier = Modifier.padding(start = 50.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            // Delete Row
                            Row(
                                modifier = Modifier.fillMaxWidth().clickable { isDeletingAccount = true }.padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier.size(40.dp).background(Color(0xFFFFEBEE), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.Warning, contentDescription = "Delete Account", tint = Color(0xFFD32F2F), modifier = Modifier.size(20.dp))
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Text("Delete Account", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFD32F2F), modifier = Modifier.weight(1f))
                                Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))

                // Delete Account Confirmation Dialog
                if (isDeletingAccount) {
                    AlertDialog(
                        onDismissRequest = { isDeletingAccount = false },
                        title = { Text("Delete Account") },
                        text = { Text("Are you sure you want to permanently delete your account? This action cannot be undone.") },
                        confirmButton = {
                            Button(
                                onClick = {
                                    user.delete().addOnCompleteListener { task ->
                                        if (task.isSuccessful) {
                                            Toast.makeText(context, "Account deleted.", Toast.LENGTH_SHORT).show()
                                            onSignOut()
                                        } else {
                                            if (task.exception is com.google.firebase.auth.FirebaseAuthRecentLoginRequiredException) {
                                                Toast.makeText(context, "Security: Please log out and log back in to delete your account.", Toast.LENGTH_LONG).show()
                                                onSignOut()
                                            } else {
                                                Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                                            }
                                        }
                                    }
                                    isDeletingAccount = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                            ) { Text("Delete") }
                        },
                        dismissButton = {
                            TextButton(onClick = { isDeletingAccount = false }) { Text("Cancel") }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun StatItem(icon: androidx.compose.ui.graphics.vector.ImageVector, count: String, label: String, tint: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(imageVector = icon, contentDescription = label, tint = tint, modifier = Modifier.size(28.dp).padding(bottom = 4.dp))
        Text(text = count, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text(text = label, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun SettingsRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector, 
    iconBgColor: Color, 
    iconColor: Color, 
    title: String, 
    value: String,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(40.dp).background(iconBgColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = title, tint = iconColor, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Text(value, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Color.Black)
        }
    }
}

@Composable
fun GuestProfileView(
    paddingValues: PaddingValues,
    onNavigateToLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Guest",
            modifier = Modifier.size(100.dp),
            tint = Color.LightGray
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "You are not logged in",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Log in to view your profile, saved places, and more.",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = onNavigateToLogin,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A693))
        ) {
            Text("Log In or Sign Up", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}
