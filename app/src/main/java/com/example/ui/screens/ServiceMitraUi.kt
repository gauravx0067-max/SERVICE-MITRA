package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.Booking
import com.example.data.ChatMessage
import com.example.data.ServiceProvider
import com.example.ui.MainViewModel
import com.example.ui.Screen
import android.content.Intent
import android.net.Uri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceMitraUi(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val selectedCity by viewModel.selectedCity.collectAsStateWithLifecycle()
    val allBookings by viewModel.allBookings.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            if (currentScreen !is Screen.CustomerDashboard && currentScreen !is Screen.Login) {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth().padding(end = 16.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Handyman,
                                    contentDescription = "App Logo",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Service Mitra",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 22.sp,
                                    fontFamily = FontFamily.SansSerif
                                )
                            }
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { viewModel.navigateBack() }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Go Back"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        },
        bottomBar = {
            val userRole by viewModel.userRole.collectAsStateWithLifecycle()
            if (currentScreen !is Screen.Login) {
                NavigationBar(
                    modifier = Modifier.navigationBarsPadding(),
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    if (userRole == "Customer") {
                        NavigationBarItem(
                            selected = currentScreen is Screen.CustomerDashboard || currentScreen is Screen.ProviderDetail || currentScreen is Screen.BookingScreen || currentScreen is Screen.LiveTracking || currentScreen is Screen.ChatProvider,
                            onClick = { viewModel.navigateTo(Screen.CustomerDashboard) },
                            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                            label = { Text("Customer") },
                            modifier = Modifier.testTag("nav_customer")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.AiHub,
                            onClick = { viewModel.navigateTo(Screen.AiHub) },
                            icon = { Icon(Icons.Default.Psychology, contentDescription = "AI Assistant") },
                            label = { Text("AI Magic") },
                            modifier = Modifier.testTag("nav_ai")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.InnovationsHub,
                            onClick = { viewModel.navigateTo(Screen.InnovationsHub) },
                            icon = { Icon(Icons.Default.GridView, contentDescription = "Innovations") },
                            label = { Text("Innovations") },
                            modifier = Modifier.testTag("nav_innovations")
                        )
                    } else if (userRole == "Provider") {
                        NavigationBarItem(
                            selected = currentScreen is Screen.ProviderHub || currentScreen is Screen.ChatProvider,
                            onClick = { viewModel.navigateTo(Screen.ProviderHub) },
                            icon = { Icon(Icons.Default.Person, contentDescription = "Provider Hub") },
                            label = { Text("Provider") },
                            modifier = Modifier.testTag("nav_provider")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.AiHub,
                            onClick = { viewModel.navigateTo(Screen.AiHub) },
                            icon = { Icon(Icons.Default.Psychology, contentDescription = "AI Assistant") },
                            label = { Text("AI Magic") },
                            modifier = Modifier.testTag("nav_ai")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.RevenueDashboard,
                            onClick = { viewModel.navigateTo(Screen.RevenueDashboard) },
                            icon = { Icon(Icons.Default.TrendingUp, contentDescription = "Revenue Hub") },
                            label = { Text("Revenue") },
                            modifier = Modifier.testTag("nav_revenue")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.InnovationsHub,
                            onClick = { viewModel.navigateTo(Screen.InnovationsHub) },
                            icon = { Icon(Icons.Default.GridView, contentDescription = "Innovations") },
                            label = { Text("Innovations") },
                            modifier = Modifier.testTag("nav_innovations")
                        )
                    } else if (userRole == "Admin") {
                        NavigationBarItem(
                            selected = currentScreen is Screen.RevenueDashboard,
                            onClick = { viewModel.navigateTo(Screen.RevenueDashboard) },
                            icon = { Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin Panel") },
                            label = { Text("Admin Panel") },
                            modifier = Modifier.testTag("nav_admin")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.CustomerDashboard,
                            onClick = { viewModel.navigateTo(Screen.CustomerDashboard) },
                            icon = { Icon(Icons.Default.Home, contentDescription = "Customer View") },
                            label = { Text("Customer") },
                            modifier = Modifier.testTag("nav_customer")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.ProviderHub,
                            onClick = { viewModel.navigateTo(Screen.ProviderHub) },
                            icon = { Icon(Icons.Default.Build, contentDescription = "Provider View") },
                            label = { Text("Partner") },
                            modifier = Modifier.testTag("nav_provider")
                        )
                        NavigationBarItem(
                            selected = currentScreen is Screen.InnovationsHub,
                            onClick = { viewModel.navigateTo(Screen.InnovationsHub) },
                            icon = { Icon(Icons.Default.GridView, contentDescription = "Innovations") },
                            label = { Text("Innovations") },
                            modifier = Modifier.testTag("nav_innovations")
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = {
                    fadeIn(animationSpec = spring()) togetherWith fadeOut(animationSpec = spring())
                },
                label = "screen_navigation"
            ) { screen ->
                when (screen) {
                    is Screen.Login -> LoginScreen(viewModel)
                    is Screen.CustomerDashboard -> CustomerDashboardScreen(viewModel)
                    is Screen.ProviderDetail -> ProviderDetailScreen(viewModel, screen.providerId)
                    is Screen.BookingScreen -> BookingScreen(viewModel, screen.providerId)
                    is Screen.LiveTracking -> LiveTrackingScreen(viewModel, screen.bookingId)
                    is Screen.ChatProvider -> ChatProviderScreen(viewModel, screen.providerId, screen.bookingId)
                    is Screen.ProviderHub -> ProviderHubScreen(viewModel)
                    is Screen.AiHub -> AiHubScreen(viewModel)
                    is Screen.RevenueDashboard -> RevenueDashboardScreen(viewModel)
                    is Screen.InnovationsHub -> InnovationsHubScreen(viewModel)
                }
            }
        }
    }
}

// ==========================================
// 0. LOGIN / ROLE SELECTION SCREEN
// ==========================================
@Composable
fun LoginScreen(viewModel: MainViewModel) {
    val currentLang by viewModel.selectedLanguage.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Language Selector Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Translate,
                contentDescription = "Language",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            listOf(
                "EN" to "English",
                "HI" to "हिंदी",
                "GU" to "ગુજરાતી"
            ).forEach { (code, label) ->
                val isSelected = currentLang == code
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .background(
                            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            shape = CircleShape
                        )
                        .clickable { viewModel.selectedLanguage.value = code }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = code,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Branding Logo Icon
        Box(
            modifier = Modifier
                .size(90.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
                        )
                    ),
                    shape = RoundedCornerShape(28.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Handyman,
                contentDescription = "Service Mitra Logo",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Title & Tagline
        Text(
            text = viewModel.translate("title"),
            fontWeight = FontWeight.Black,
            fontSize = 32.sp,
            letterSpacing = (-0.5).sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = viewModel.translate("tagline"),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = viewModel.translate("choose_role"),
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
        )

        Text(
            text = viewModel.translate("select_role_desc"),
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
        )

        // Customer Card option
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .testTag("login_customer_card"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
            ),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
            onClick = {
                viewModel.userRole.value = "Customer"
                viewModel.navigateTo(Screen.CustomerDashboard)
            }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Customer Mode",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = viewModel.translate("im_customer"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = viewModel.translate("customer_desc"),
                        fontSize = 12.sp,
                        lineHeight = 16.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Icon(
                    imageVector = Icons.Default.ArrowForwardIos,
                    contentDescription = "Select",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(14.dp)
                )
            }
        }

        // Service Provider Card option
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .testTag("login_provider_card"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
            ),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f)),
            onClick = {
                viewModel.userRole.value = "Provider"
                viewModel.navigateTo(Screen.ProviderHub)
            }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Build,
                        contentDescription = "Provider Mode",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = viewModel.translate("im_provider"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = viewModel.translate("provider_desc"),
                        fontSize = 12.sp,
                        lineHeight = 16.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Icon(
                    imageVector = Icons.Default.ArrowForwardIos,
                    contentDescription = "Select",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(14.dp)
                )
            }
        }

        // Admin Card option (Admin Panel / Portal)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .testTag("login_admin_card"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
            ),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f)),
            onClick = {
                viewModel.userRole.value = "Admin"
                viewModel.navigateTo(Screen.RevenueDashboard) // default Admin view
            }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AdminPanelSettings,
                        contentDescription = "Admin Mode",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Admin Control Portal",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Access administrative metrics, commission charts, and provider verifications.",
                        fontSize = 12.sp,
                        lineHeight = 16.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Icon(
                    imageVector = Icons.Default.ArrowForwardIos,
                    contentDescription = "Select",
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(14.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Security / trust footer badge
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Verified,
                contentDescription = "Trusted",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = viewModel.translate("secure_footer"),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

// ==========================================
// 1. CUSTOMER DASHBOARD SCREEN
// ==========================================
@Composable
fun CustomerDashboardScreen(viewModel: MainViewModel) {
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val providers by viewModel.filteredProviders.collectAsStateWithLifecycle()
    val bookings by viewModel.allBookings.collectAsStateWithLifecycle()
    val selectedCity by viewModel.selectedCity.collectAsStateWithLifecycle()
    var showCityDialog by remember { mutableStateOf(false) }

    if (showCityDialog) {
        var filterText by remember { mutableStateOf("") }
        val filteredCities = viewModel.indianCities.filter { it.contains(filterText, ignoreCase = true) }

        AlertDialog(
            onDismissRequest = { showCityDialog = false },
            title = {
                Column {
                    Text(
                        text = "Select City",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = filterText,
                        onValueChange = { filterText = it },
                        placeholder = { Text("Search city...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )
                }
            },
            text = {
                Box(modifier = Modifier.heightIn(max = 280.dp).fillMaxWidth()) {
                    if (filteredCities.isEmpty()) {
                        Text(
                            text = "No cities found",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            items(filteredCities) { city ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            viewModel.selectedCity.value = city
                                            showCityDialog = false
                                        }
                                        .padding(vertical = 12.dp, horizontal = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = "City",
                                        tint = if (selectedCity == city) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = city,
                                        fontWeight = if (selectedCity == city) FontWeight.Bold else FontWeight.Normal,
                                        color = if (selectedCity == city) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                        fontSize = 16.sp
                                    )
                                }
                                HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showCityDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    val categories = listOf(
        "All" to Icons.Default.GridView,
        "Electrician" to Icons.Default.ElectricalServices,
        "Plumber" to Icons.Default.Plumbing,
        "AC Repair" to Icons.Default.AcUnit,
        "Hair Salon" to Icons.Default.ContentCut,
        "Carpenter" to Icons.Default.Handyman,
        "Painter" to Icons.Default.Brush,
        "CCTV Technician" to Icons.Default.Videocam,
        "Home Cleaning" to Icons.Default.CleaningServices,
        "Pest Control" to Icons.Default.BugReport,
        "Gardening" to Icons.Default.LocalFlorist,
        "Appliance Repair" to Icons.Default.Tv,
        "Packers & Movers" to Icons.Default.LocalShipping,
        "Physiotherapy" to Icons.Default.MedicalServices,
        "Home Tutor" to Icons.Default.School
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Immersive Location Selector, Brand Header, and Notifications
        item {
            Column(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clickable { showCityDialog = true }
                                .padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Location",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "$selectedCity, India",
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                letterSpacing = (-0.2).sp
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Select City",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(MaterialTheme.colorScheme.errorContainer, CircleShape)
                                .clickable { viewModel.logout() }
                                .testTag("btn_logout"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Logout,
                                contentDescription = "Logout",
                                tint = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Text(
                    text = buildAnnotatedString {
                        append("Service\n")
                        withStyle(SpanStyle(color = MaterialTheme.colorScheme.primary)) {
                            append("Mitra")
                        }
                    },
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Black,
                    lineHeight = 44.sp,
                    modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
                )
            }
        }

        // Search Bar
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.searchQuery.value = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_bar"),
                placeholder = { Text("Search for 'Electrician'...", color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = MaterialTheme.colorScheme.onSurfaceVariant) },
                shape = CircleShape,
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.outline,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )
        }

        // Popular Services Grid (Responsive & Bold)
        item {
            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Popular Services",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        letterSpacing = (-0.5).sp
                    )
                    Text(
                        text = "VIEW ALL",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.clickable {
                            viewModel.selectedCategory.value = "All"
                        }
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // First Row of Popular Services
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf(
                            Triple("Electrician", Icons.Default.ElectricalServices, "Electrician"),
                            Triple("Plumber", Icons.Default.Plumbing, "Plumber"),
                            Triple("AC Repair", Icons.Default.AcUnit, "AC Repair"),
                            Triple("Salon", Icons.Default.ContentCut, "Hair Salon")
                        ).forEach { (label, icon, categoryValue) ->
                            val isSelected = selectedCategory == categoryValue
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        viewModel.selectedCategory.value = if (isSelected) "All" else categoryValue
                                    }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .background(
                                            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                            RoundedCornerShape(16.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = label,
                                        tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = label,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Second Row of Popular Services (New additions)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf(
                            Triple("Cleaning", Icons.Default.CleaningServices, "Home Cleaning"),
                            Triple("Pest Control", Icons.Default.BugReport, "Pest Control"),
                            Triple("Gardening", Icons.Default.LocalFlorist, "Gardening"),
                            Triple("Appliances", Icons.Default.Tv, "Appliance Repair")
                        ).forEach { (label, icon, categoryValue) ->
                            val isSelected = selectedCategory == categoryValue
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        viewModel.selectedCategory.value = if (isSelected) "All" else categoryValue
                                    }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .background(
                                            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                            RoundedCornerShape(16.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = label,
                                        tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = label,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        // Welcome Hero Card (AI estimate Cost)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Row(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) {
                            Text(
                                text = "AI POWERED",
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = "Estimate Repair\nCosts Instantly",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 24.sp
                        )
                        Text(
                            text = "Get accurate quotes using our smart AI analysis.",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 11.sp,
                            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                        )
                        Button(
                            onClick = { viewModel.navigateTo(Screen.AiHub) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = MaterialTheme.colorScheme.primary
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Psychology, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Open AI Estimator", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(Color.White.copy(alpha = 0.15f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.SmartToy,
                            contentDescription = "AI icon",
                            tint = Color.White,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
            }
        }

        // Customer Referral, Loyalty Points, and Achievement Badges (Growth Features)
        item {
            var showRewards by remember { mutableStateOf(false) }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text("My Rewards & Referral", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Loyalty Points: 350 PTS • Level 2 Explorer", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                            }
                        }
                        IconButton(onClick = { showRewards = !showRewards }) {
                            Icon(
                                imageVector = if (showRewards) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Toggle Rewards"
                            )
                        }
                    }

                    if (showRewards) {
                        Spacer(modifier = Modifier.height(12.dp))

                        // Referral Code Share
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("Referral Code", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                    Text("MITRA400", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
                                }
                                val context = LocalContext.current
                                Button(
                                    onClick = {
                                        val shareText = "Hey! Use my referral code 'MITRA400' on Service Mitra to get ₹100 discount on your first booking! App link: https://service.mitra"
                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(shareIntent, "Share Referral Code"))
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp)
                                ) {
                                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Invite & Earn ₹100", fontSize = 11.sp)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Customer Achievement Badges (Achievement badges)
                        Text("My Achievement Badges", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            listOf(
                                Triple("Speedster", Icons.Default.Timer, Color(0xFFE53935)),
                                Triple("Holi Hero", Icons.Default.Festival, Color(0xFF8E24AA)),
                                Triple("Elite", Icons.Default.WorkspacePremium, Color(0xFFFFB300))
                            ).forEach { (badge, icon, tintColor) ->
                                Row(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(10.dp))
                                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.12f), RoundedCornerShape(10.dp))
                                        .padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(icon, contentDescription = badge, tint = tintColor, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(badge, fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Active Booking Bar (Quick resume if any tracking is active)
        val activeTrackingBooking = bookings.firstOrNull { it.status != "COMPLETED" && it.status != "CANCELLED" }
        if (activeTrackingBooking != null) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.navigateTo(Screen.LiveTracking(activeTrackingBooking.id)) },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CircleNotifications,
                                contentDescription = "Active Booking Alert",
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Active Job: ${activeTrackingBooking.providerCategory}",
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Text(
                                    text = "Status: ${activeTrackingBooking.status}",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f)
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Track",
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }
        }

        // Horizontal Category Filter Strip (Explore Categories)
        item {
            Column {
                Text(
                    text = "Explore Categories",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(categories) { (categoryName, icon) ->
                        val isSelected = selectedCategory == categoryName
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable { viewModel.selectedCategory.value = categoryName }
                                .width(72.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(
                                        if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                        RoundedCornerShape(16.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = categoryName,
                                    tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = categoryName,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Dynamic Featured Header with Favorites Filter Toggle!
        item {
            val selectedCity by viewModel.selectedCity.collectAsStateWithLifecycle()
            val favsOnly by viewModel.showFavoritesOnly.collectAsStateWithLifecycle()
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Featured in $selectedCity",
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp
                )
                FilterChip(
                    selected = favsOnly,
                    onClick = { viewModel.showFavoritesOnly.value = !favsOnly },
                    label = { Text(viewModel.translate("favorites_only"), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    leadingIcon = {
                        Icon(
                            imageVector = if (favsOnly) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = if (favsOnly) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                )
            }
        }

        // Providers List
        if (providers.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f), RoundedCornerShape(24.dp))
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Handyman,
                        contentDescription = "Onboarding Partners",
                        modifier = Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "We are onboarding partners in $selectedCity!",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Currently, there are no live partners for this category in $selectedCity. Be the first local expert to register on Service Mitra and start growing your business!",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = {
                            viewModel.userRole.value = "Provider"
                            viewModel.navigateTo(Screen.ProviderHub)
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.AddBusiness, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Register as Service Partner", fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            items(providers) { provider ->
                ProviderCard(provider = provider, viewModel = viewModel, onClick = {
                    viewModel.navigateTo(Screen.ProviderDetail(provider.id))
                })
            }
        }

        // Spacer at the bottom
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ProviderCard(provider: ServiceProvider, viewModel: MainViewModel, onClick: () -> Unit) {
    val favoriteIds by viewModel.favoriteProviderIds.collectAsStateWithLifecycle()
    val isFav = favoriteIds.contains(provider.id)

    var showInstantBookingDialog by remember { mutableStateOf(false) }
    var customerPhoneInput by remember { mutableStateOf("+91 9999988888") }
    var addressInput by remember { mutableStateOf("My Saved Address, " + viewModel.selectedCity.value) }
    var preferredDate by remember { mutableStateOf("Tomorrow") }
    var preferredTime by remember { mutableStateOf("10:00 AM") }
    var customerNameInput by remember { mutableStateOf("Default Customer") }

    if (showInstantBookingDialog) {
        AlertDialog(
            onDismissRequest = { showInstantBookingDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.FlashOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Instant Booking",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Complete your express booking with ${provider.name} in ${viewModel.selectedCity.value}.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    OutlinedTextField(
                        value = customerNameInput,
                        onValueChange = { customerNameInput = it },
                        label = { Text("Your Name") },
                        modifier = Modifier.fillMaxWidth().testTag("instant_book_name"),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        leadingIcon = {
                            Icon(Icons.Default.Person, contentDescription = null)
                        }
                    )

                    OutlinedTextField(
                        value = customerPhoneInput,
                        onValueChange = { customerPhoneInput = it },
                        label = { Text("Phone Number") },
                        modifier = Modifier.fillMaxWidth().testTag("instant_book_phone"),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        leadingIcon = {
                            Icon(Icons.Default.Phone, contentDescription = null)
                        }
                    )

                    OutlinedTextField(
                        value = addressInput,
                        onValueChange = { addressInput = it },
                        label = { Text("Delivery Address") },
                        modifier = Modifier.fillMaxWidth().testTag("instant_book_address"),
                        shape = RoundedCornerShape(12.dp),
                        minLines = 2,
                        maxLines = 3,
                        leadingIcon = {
                            Icon(Icons.Default.Home, contentDescription = null)
                        }
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = preferredDate,
                            onValueChange = { preferredDate = it },
                            label = { Text("Date") },
                            modifier = Modifier.weight(1f).testTag("instant_book_date"),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            leadingIcon = {
                                Icon(Icons.Default.Event, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                        )
                        OutlinedTextField(
                            value = preferredTime,
                            onValueChange = { preferredTime = it },
                            label = { Text("Preferred Time") },
                            modifier = Modifier.weight(1f).testTag("instant_book_time"),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            leadingIcon = {
                                Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                        )
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Estimated Total", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f))
                                Text("₹${provider.pricingPerHour * 2} (Base Rate)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Text("Pay after Service", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (customerPhoneInput.trim().isNotEmpty() && addressInput.trim().isNotEmpty()) {
                            viewModel.createBooking(
                                provider = provider,
                                date = preferredDate,
                                time = preferredTime,
                                address = addressInput,
                                customerName = customerNameInput,
                                customerPhone = customerPhoneInput,
                                paymentMethod = "ESCROW",
                                estimatedCost = provider.pricingPerHour * 2
                            )
                            showInstantBookingDialog = false
                        }
                    },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Confirm & Book")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showInstantBookingDialog = false }
                ) {
                    Text("Cancel")
                }
            },
            shape = RoundedCornerShape(20.dp)
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Profile Circle Avatar with Name Initial
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                MaterialTheme.colorScheme.primaryContainer,
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = provider.name.take(1),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = provider.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            if (provider.isPremiumMember) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.WorkspacePremium,
                                    contentDescription = "Premium Gold",
                                    tint = Color(0xFFFFD700),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Text(
                            text = "${provider.category} • ${provider.experienceYears} Years Exp",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(
                        onClick = { viewModel.toggleFavorite(provider.id) },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Toggle Favorite",
                            tint = if (isFav) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "₹${provider.pricingPerHour}/hr",
                            fontWeight = FontWeight.Black,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Base Rate",
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = Color(0xFFFFB300),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${provider.rating}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "(${provider.reviewCount} reviews)",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.VerifiedUser,
                        contentDescription = "Warranty",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "90-Day Warranty",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Divider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = "Escrow Holding",
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Escrow Protected",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32)
                    )
                }

                Button(
                    onClick = {
                        showInstantBookingDialog = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier.height(34.dp).testTag("quick_book_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.FlashOn,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Instant Booking",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// ==========================================
// 2. PROVIDER DETAIL SCREEN
// ==========================================
@Composable
fun ProviderDetailScreen(viewModel: MainViewModel, providerId: Int) {
    var provider by remember { mutableStateOf<ServiceProvider?>(null) }
    val providers by viewModel.allProviders.collectAsStateWithLifecycle()

    LaunchedEffect(providerId, providers) {
        provider = providers.firstOrNull { it.id == providerId }
    }

    provider?.let { p ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(24.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .background(
                                    MaterialTheme.colorScheme.primaryContainer,
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = p.name.take(1),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Black,
                                fontSize = 36.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = p.name,
                                fontWeight = FontWeight.Black,
                                fontSize = 24.sp
                            )
                            if (p.isPremiumMember) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Default.WorkspacePremium,
                                    contentDescription = "Premium Gold",
                                    tint = Color(0xFFFFD700),
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }

                        Text(
                            text = p.category,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${p.rating} ★",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 18.sp,
                                    color = Color(0xFFFFB300)
                                )
                                Text("Rating", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                            }
                            Divider(modifier = Modifier.height(24.dp).width(1.dp))
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${p.experienceYears} Yrs",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 18.sp
                                )
                                Text("Experience", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                            }
                            Divider(modifier = Modifier.height(24.dp).width(1.dp))
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "₹${p.pricingPerHour}",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 18.sp,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text("/ Hour", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                            }
                        }
                    }
                }
            }

            item {
                Text(text = "About", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(
                    text = p.aboutText,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            item {
                Text(text = "Service Details & Booking Information", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Standard Commission", fontSize = 13.sp)
                            Text("10% included", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Coverage Area", fontSize = 13.sp)
                            Text("${p.city} & nearby zones", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Instant Response Time", fontSize = 13.sp)
                            Text("< 30 Mins", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFF2E7D32))
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = { viewModel.navigateTo(Screen.BookingScreen(p.id)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("book_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Payment, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Instant Book Now (₹${p.pricingPerHour}/hr)", fontWeight = FontWeight.Black, fontSize = 16.sp)
                }
            }
        }
    }
}

// ==========================================
// 3. BOOKING CREATION SCREEN
// ==========================================
@Composable
fun BookingScreen(viewModel: MainViewModel, providerId: Int) {
    var provider by remember { mutableStateOf<ServiceProvider?>(null) }
    val providers by viewModel.allProviders.collectAsStateWithLifecycle()

    LaunchedEffect(providerId, providers) {
        provider = providers.firstOrNull { it.id == providerId }
    }

    var selectedDate by remember { mutableStateOf("2026-06-26") }
    var selectedTimeSlot by remember { mutableStateOf("10:00 AM") }
    var nameInput by remember { mutableStateOf("Amit Kumar") }
    var phoneInput by remember { mutableStateOf("+91 99988 87766") }
    var addressInput by remember { mutableStateOf("402-A, Silicon Valley Flats, VIP Road") }
    var selectedPaymentMethod by remember { mutableStateOf("UPI") }

    var isEmergencyBooking by remember { mutableStateOf(false) }
    var attachedPhotoName by remember { mutableStateOf<String?>(null) }

    var couponInput by remember { mutableStateOf("") }
    var couponDiscountAmount by remember { mutableStateOf(0.0) }
    var couponMessage by remember { mutableStateOf("") }

    val dateOptions = listOf("2026-06-26" to "Tomorrow", "2026-06-27" to "Sat", "2026-06-28" to "Sun")
    val timeSlots = listOf("09:00 AM", "11:00 AM", "02:00 PM", "04:00 PM", "06:00 PM")

    provider?.let { p ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Confirm Booking with ${p.name}",
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // Emergency Speed Booking 30 Min toggle
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isEmergencyBooking) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        width = 1.5.dp,
                        color = if (isEmergencyBooking) MaterialTheme.colorScheme.error else Color.Transparent
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(
                                        if (isEmergencyBooking) MaterialTheme.colorScheme.error.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surface,
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Bolt,
                                    contentDescription = "Emergency speed",
                                    tint = if (isEmergencyBooking) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = viewModel.translate("emergency_booking"),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = if (isEmergencyBooking) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = viewModel.translate("emergency_badge"),
                                    fontSize = 11.sp,
                                    color = if (isEmergencyBooking) MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = isEmergencyBooking,
                            onCheckedChange = {
                                isEmergencyBooking = it
                                if (it) {
                                    selectedDate = "Today (Emergency)"
                                    selectedTimeSlot = "Immediate (30 min)"
                                } else {
                                    selectedDate = "2026-06-26"
                                    selectedTimeSlot = "10:00 AM"
                                }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.error,
                                checkedTrackColor = MaterialTheme.colorScheme.errorContainer
                            )
                        )
                    }
                }
            }

            // Date Selection
            item {
                Column {
                    Text("Select Date", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    if (isEmergencyBooking) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.3f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Timer, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Emergency Response Scheduled: Today (Immediate Arrival)",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            dateOptions.forEach { (date, label) ->
                                val isSel = selectedDate == date
                                FilterChip(
                                    selected = isSel,
                                    onClick = { selectedDate = date },
                                    label = { Text("$label ($date)") }
                                )
                            }
                        }
                    }
                }
            }

            // Time Slots Selection
            item {
                Column {
                    Text("Select Time Slot", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    if (isEmergencyBooking) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.3f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.FlashOn, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Speed Arrival: Dispatching technician within 30 minutes!",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    } else {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(timeSlots) { slot ->
                                val isSel = selectedTimeSlot == slot
                                FilterChip(
                                    selected = isSel,
                                    onClick = { selectedTimeSlot = slot },
                                    label = { Text(slot) }
                                )
                            }
                        }
                    }
                }
            }

            // Photo Upload simulator (Photo upload karke problem batana)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(viewModel.translate("attach_photo"), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (attachedPhotoName == null) {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .background(
                                            MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                            CircleShape
                                        )
                                        .clickable { attachedPhotoName = "Leakage_Problem.jpg" },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PhotoCamera,
                                        contentDescription = "Add Problem Photo",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Tap to simulate photo upload of problem",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Leakage.jpg", "Circuit_Break.png", "Broken_Lock.jpeg").forEach { option ->
                                        SuggestionChip(
                                            onClick = { attachedPhotoName = option },
                                            label = { Text(option) }
                                        )
                                    }
                                }
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(48.dp)
                                                .background(
                                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                                    RoundedCornerShape(8.dp)
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Image,
                                                tint = MaterialTheme.colorScheme.primary,
                                                contentDescription = null
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(
                                                text = attachedPhotoName!!,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp
                                            )
                                            Text(
                                                text = "Simulated Upload Complete (1.2 MB)",
                                                fontSize = 11.sp,
                                                color = Color(0xFF2E7D32)
                                            )
                                        }
                                    }
                                    IconButton(onClick = { attachedPhotoName = null }) {
                                        Icon(
                                            imageVector = Icons.Default.Cancel,
                                            contentDescription = "Remove photo",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Customer Contact Info Fields
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Your Contact & Address Details", fontWeight = FontWeight.Bold, fontSize = 14.sp)

                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("Name") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = phoneInput,
                        onValueChange = { phoneInput = it },
                        label = { Text("Phone Number") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )

                    OutlinedTextField(
                        value = addressInput,
                        onValueChange = { addressInput = it },
                        label = { Text("Address") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            // Payment Methods
            item {
                Column {
                    Text("Select Payment Method", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("UPI", "CARD", "CASH", "ESCROW").forEach { method ->
                            val isSel = selectedPaymentMethod == method
                            ElevatedFilterChip(
                                selected = isSel,
                                onClick = { selectedPaymentMethod = method },
                                label = { Text(method) }
                            )
                        }
                    }
                    if (selectedPaymentMethod == "ESCROW") {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = viewModel.translate("escrow_desc"),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2E7D32)
                        )
                    }
                }
            }

            // Festival Offers & Coupons (Growth Features)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocalOffer, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Festival Offers & Coupons", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Text("Apply a coupon code below to save on this service booking!", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = couponInput,
                                onValueChange = { couponInput = it },
                                placeholder = { Text("Coupon Code (e.g. HOLI100)") },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp),
                                singleLine = true
                            )
                            Button(
                                onClick = {
                                    val cleaned = couponInput.trim().uppercase()
                                    if (cleaned == "HOLI100" || cleaned == "MITRA100") {
                                        couponDiscountAmount = 100.0
                                        couponMessage = "Hooray! '₹100 Discount' successfully applied."
                                    } else if (cleaned == "WELCOME50" || cleaned == "FESTIVAL50") {
                                        couponDiscountAmount = 50.0
                                        couponMessage = "Great! '₹50 Discount' successfully applied."
                                    } else if (cleaned.isEmpty()) {
                                        couponDiscountAmount = 0.0
                                        couponMessage = ""
                                    } else {
                                        couponDiscountAmount = 0.0
                                        couponMessage = "Invalid or Expired promo code."
                                    }
                                },
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp)
                            ) {
                                Text("Apply", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        if (couponMessage.isNotEmpty()) {
                            Text(
                                text = couponMessage,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (couponDiscountAmount > 0.0) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            SuggestionChip(
                                onClick = {
                                    couponInput = "HOLI100"
                                    couponDiscountAmount = 100.0
                                    couponMessage = "Hooray! '₹100 Discount' successfully applied."
                                },
                                label = { Text("HOLI100 (-₹100)") }
                            )
                            SuggestionChip(
                                onClick = {
                                    couponInput = "WELCOME50"
                                    couponDiscountAmount = 50.0
                                    couponMessage = "Great! '₹50 Discount' successfully applied."
                                },
                                label = { Text("WELCOME50 (-₹50)") }
                            )
                        }
                    }
                }
            }

            // Cost Breakdown Summary
            item {
                val labor = p.pricingPerHour * 2 // Estimate 2 hours standard job
                val emergencyFee = if (isEmergencyBooking) 150.00 else 0.00
                val platformFee = labor * 0.10
                val subtotal = labor + emergencyFee + platformFee
                val gst = subtotal * 0.18
                val beforeDiscount = subtotal + gst
                val total = (beforeDiscount - couponDiscountAmount).coerceAtLeast(0.0)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Price Breakdown (Est. 2 Hours)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Divider(modifier = Modifier.padding(vertical = 4.dp))
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Base Labor Rate", fontSize = 13.sp)
                            Text("₹${p.pricingPerHour}/hr", fontSize = 13.sp)
                        }
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Total Labor Cost (2 hrs)", fontSize = 13.sp)
                            Text("₹${String.format("%.2f", labor)}", fontSize = 13.sp)
                        }
                        if (isEmergencyBooking) {
                            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text("Emergency speed Booking fee", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
                                Text("₹${String.format("%.2f", emergencyFee)}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
                            }
                        }
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Platform Booking Fee (10%)", fontSize = 13.sp)
                            Text("₹${String.format("%.2f", platformFee)}", fontSize = 13.sp)
                        }
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("GST Service Tax (18%)", fontSize = 13.sp)
                            Text("₹${String.format("%.2f", gst)}", fontSize = 13.sp)
                        }
                        if (couponDiscountAmount > 0.0) {
                            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text("Festival Promo Coupon Applied", fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), fontSize = 13.sp)
                                Text("-₹${String.format("%.2f", couponDiscountAmount)}", fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), fontSize = 13.sp)
                            }
                        }
                        Divider(modifier = Modifier.padding(vertical = 4.dp))
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Estimated Grand Total", fontWeight = FontWeight.Black, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)
                            Text("₹${String.format("%.2f", total)}", fontWeight = FontWeight.Black, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }

            // Submit Booking Button
            item {
                val labor = p.pricingPerHour * 2
                val emergencyFee = if (isEmergencyBooking) 150.00 else 0.00
                val platformFee = labor * 0.10
                val subtotal = labor + emergencyFee + platformFee
                val gst = subtotal * 0.18
                val beforeDiscount = subtotal + gst
                val estimatedTotalCost = (beforeDiscount - couponDiscountAmount).coerceAtLeast(0.0)

                Button(
                    onClick = {
                        viewModel.createBooking(
                            provider = p,
                            date = selectedDate,
                            time = selectedTimeSlot,
                            address = addressInput + if (attachedPhotoName != null) " (Attached: $attachedPhotoName)" else "",
                            customerName = nameInput,
                            customerPhone = phoneInput,
                            paymentMethod = selectedPaymentMethod,
                            estimatedCost = estimatedTotalCost
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("confirm_booking_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Confirm & Book (₹${String.format("%.2f", estimatedTotalCost)})", fontWeight = FontWeight.Black, fontSize = 16.sp)
                }
            }
        }
    }
}

// ==========================================
// 4. LIVE TRACKING & RATING SCREEN
// ==========================================
@Composable
fun LiveTrackingScreen(viewModel: MainViewModel, bookingId: Int) {
    val bookings by viewModel.allBookings.collectAsStateWithLifecycle()
    val booking = bookings.firstOrNull { it.id == bookingId }

    // State for local ratings/reviews
    var userRatingScore by remember { mutableStateOf(5f) }
    var userReviewTextInput by remember { mutableStateOf("") }
    var reviewSubmitted by remember { mutableStateOf(false) }

    // Auto quotation generator trigger
    val autoQuotationState by viewModel.autoQuotationState.collectAsStateWithLifecycle()
    val autoQuotationLoading by viewModel.autoQuotationLoading.collectAsStateWithLifecycle()

    val context = LocalContext.current

    booking?.let { b ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Booking Tracking & Bill Invoice",
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // Booking summary header card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column {
                                Text(text = "Job ID: #${b.id}", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                                Text(text = b.providerCategory, fontWeight = FontWeight.Black, fontSize = 18.sp)
                                Text(text = "Provider: ${b.providerName}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Surface(
                                    color = when (b.status) {
                                        "PENDING" -> Color(0xFFE65100).copy(alpha = 0.2f)
                                        "ACCEPTED" -> Color(0xFF1B5E20).copy(alpha = 0.2f)
                                        "ON_THE_WAY" -> Color(0xFF0D47A1).copy(alpha = 0.2f)
                                        "COMPLETED" -> Color(0xFF33691E).copy(alpha = 0.2f)
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = b.status,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 12.sp,
                                        color = when (b.status) {
                                            "PENDING" -> Color(0xFFE65100)
                                            "ACCEPTED" -> Color(0xFF1B5E20)
                                            "ON_THE_WAY" -> Color(0xFF0D47A1)
                                            "COMPLETED" -> Color(0xFF33691E)
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        Divider(modifier = Modifier.padding(vertical = 12.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Row {
                                Icon(Icons.Default.Event, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(b.bookingDate, fontSize = 13.sp)
                            }
                            Row {
                                Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(b.bookingTime, fontSize = 13.sp)
                            }
                        }
                    }
                }
            }

            // Live Tracking Stepper
            item {
                Text(text = "Live Status Journey", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        val statusList = listOf("PENDING", "ACCEPTED", "ON_THE_WAY", "COMPLETED")
                        val currentIdx = statusList.indexOf(b.status)

                        statusList.forEachIndexed { index, status ->
                            val isCompleted = index <= currentIdx
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .background(
                                            if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                            CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isCompleted) {
                                        Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                                    } else {
                                        Text("${index + 1}", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = when (status) {
                                            "PENDING" -> "Job Submitted (Awaiting Provider Acceptance)"
                                            "ACCEPTED" -> "Provider Accepted"
                                            "ON_THE_WAY" -> "Provider is En-route"
                                            "COMPLETED" -> "Job Done Successfully!"
                                            else -> status
                                        },
                                        fontWeight = if (b.status == status) FontWeight.Black else FontWeight.Medium,
                                        fontSize = 14.sp,
                                        color = if (isCompleted) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.outline
                                    )
                                    Text(
                                        text = when (status) {
                                            "PENDING" -> "Your booking details are logged in."
                                            "ACCEPTED" -> "Partner ${b.providerName} will arrive at your address."
                                            "ON_THE_WAY" -> "Partner is traveling towards VIP road."
                                            "COMPLETED" -> "Please rate the service provider."
                                            else -> ""
                                        },
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.outline
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Testing / Simulation Controls
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Developer Simulation Box", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.secondary)
                        Text("Simulate provider updating status of this live booking to test real-time customer views:", fontSize = 11.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { viewModel.updateBookingStatus(b, "ACCEPTED") },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                            ) {
                                Text("Accept", fontSize = 10.sp)
                            }
                            Button(
                                onClick = { viewModel.updateBookingStatus(b, "ON_THE_WAY") },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                            ) {
                                Text("On Way", fontSize = 10.sp)
                            }
                            Button(
                                onClick = { viewModel.updateBookingStatus(b, "COMPLETED") },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            ) {
                                Text("Complete", fontSize = 10.sp)
                            }
                        }
                    }
                }
            }

            // WhatsApp Support & Dynamic Messaging Actions
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            viewModel.navigateTo(Screen.ChatProvider(b.providerId, b.id))
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Chat with Provider", fontSize = 12.sp)
                    }

                    OutlinedButton(
                        onClick = {
                            val msg = "Hello Service Mitra support, I need help with Booking #${b.id}."
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                data = Uri.parse("https://api.whatsapp.com/send?phone=919999999999&text=${Uri.encode(msg)}")
                            }
                            context.startActivity(intent)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("WhatsApp Support", fontSize = 11.sp)
                    }
                }
            }

            // AI Invoice / Quotation Generator section
            item {
                Text(text = "Smart AI Invoice Quotation", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Button(
                            onClick = { viewModel.getAutoQuotation(b) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.ReceiptLong, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Generate AI Invoice Quote")
                        }

                        if (autoQuotationLoading) {
                            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally).padding(16.dp))
                        }

                        autoQuotationState?.let { quote ->
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = quote,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.Black.copy(alpha = 0.05f), RoundedCornerShape(8.dp))
                                    .padding(12.dp)
                            )
                        }
                    }
                }
            }

            // Rating and Review Box (Appears when completed)
            if (b.status == "COMPLETED") {
                item {
                    Text(text = "Give Feedback to Partner", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            if (!reviewSubmitted) {
                                Text("How was your experience with ${b.providerName}?", fontWeight = FontWeight.Bold)
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    listOf(1, 2, 3, 4, 5).forEach { star ->
                                        val isSel = star <= userRatingScore
                                        IconButton(onClick = { userRatingScore = star.toFloat() }) {
                                            Icon(
                                                imageVector = if (isSel) Icons.Default.Star else Icons.Default.StarBorder,
                                                contentDescription = "$star Stars",
                                                tint = Color(0xFFFFB300),
                                                modifier = Modifier.size(36.dp)
                                            )
                                        }
                                    }
                                }

                                OutlinedTextField(
                                    value = userReviewTextInput,
                                    onValueChange = { userReviewTextInput = it },
                                    label = { Text("Write review message (optional)") },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                )

                                Button(
                                    onClick = {
                                        viewModel.addRatingAndReview(b, userRatingScore, userReviewTextInput)
                                        reviewSubmitted = true
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Submit Feedback & Star Ratings")
                                }
                            } else {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                                    Icon(Icons.Default.ThumbUp, contentDescription = "Submitted", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("Thank you! Feedback Submitted.", fontWeight = FontWeight.Bold)
                                    Text("Review count and ratings updated dynamically for ${b.providerName}.", fontSize = 12.sp, textAlign = TextAlign.Center)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 5. CUSTOMER - PROVIDER DIRECT CHAT SCREEN
// ==========================================
@Composable
fun ChatProviderScreen(viewModel: MainViewModel, providerId: Int, bookingId: Int) {
    val messages by viewModel.chatMessages("CHAT_PROVIDER_${providerId}").collectAsStateWithLifecycle(emptyList())
    var currentMessageInput by remember { mutableStateOf("") }

    // Toggle for simulation perspective (Send as Customer or Send as Provider)
    var simulateAsProvider by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Chat Header
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Direct Message Chat", fontWeight = FontWeight.Black, fontSize = 18.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text("Simulate sending messages from either viewpoint below", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
                }

                // Persona switcher
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Provider View:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Switch(
                        checked = simulateAsProvider,
                        onCheckedChange = { simulateAsProvider = it },
                        modifier = Modifier.scale(0.8f)
                    )
                }
            }
        }

        // Messages Area
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 12.dp)
        ) {
            if (messages.isEmpty()) {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.ChatBubbleOutline, contentDescription = null, modifier = Modifier.size(48.dp))
                    Text("No messages yet", fontWeight = FontWeight.Bold)
                    Text("Start chatting with the provider about the schedule.", fontSize = 12.sp)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(messages) { msg ->
                        val isMe = if (simulateAsProvider) msg.sender == "PROVIDER" else msg.sender == "CUSTOMER"
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = if (isMe) Alignment.CenterEnd else Alignment.CenterStart
                        ) {
                            Surface(
                                color = if (isMe) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(
                                    topStart = 16.dp,
                                    topEnd = 16.dp,
                                    bottomStart = if (isMe) 16.dp else 0.dp,
                                    bottomEnd = if (isMe) 0.dp else 16.dp
                                ),
                                modifier = Modifier.widthIn(max = 280.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = if (msg.sender == "PROVIDER") "Provider Partner" else "Customer",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        color = if (isMe) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f) else MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = msg.text,
                                        color = if (isMe) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Message Input Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = currentMessageInput,
                onValueChange = { currentMessageInput = it },
                placeholder = { Text(if (simulateAsProvider) "Message as Provider..." else "Message as Customer...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp)
            )

            IconButton(
                onClick = {
                    if (currentMessageInput.isNotBlank()) {
                        viewModel.sendMessage(
                            sessionId = "CHAT_PROVIDER_${providerId}",
                            text = currentMessageInput,
                            sender = if (simulateAsProvider) "PROVIDER" else "CUSTOMER"
                        )
                        currentMessageInput = ""
                    }
                },
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary, CircleShape)
                    .size(48.dp)
            ) {
                Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White)
            }
        }
    }
}

private fun Modifier.scale(scale: Float): Modifier = this // Helper placeholder

// ==========================================
// 6. SERVICE PROVIDER HUB SCREEN
// ==========================================
@Composable
fun ProviderHubScreen(viewModel: MainViewModel) {
    val activeProvider by viewModel.activeProvider.collectAsStateWithLifecycle()
    val jobAlerts by viewModel.jobNotifications.collectAsStateWithLifecycle()
    val bookings by viewModel.providerBookings.collectAsStateWithLifecycle()

    var showProfileEdit by remember { mutableStateOf(false) }
    var showVisitingCard by remember { mutableStateOf(false) }
    var attendanceStatus by remember { mutableStateOf("CHECKED_IN") } // CHECKED_IN, NOT_MARKED

    activeProvider?.let { p ->
        // Profile Edit variables
        var editName by remember { mutableStateOf(p.name) }
        var editCategory by remember { mutableStateOf(p.category) }
        var editCity by remember { mutableStateOf(p.city) }
        var editPricing by remember { mutableStateOf("${p.pricingPerHour}") }
        var editPhone by remember { mutableStateOf(p.phoneNumber) }
        var editExperience by remember { mutableStateOf("${p.experienceYears}") }
        var editAbout by remember { mutableStateOf(p.aboutText) }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Partner Dashboard",
                            fontWeight = FontWeight.Black,
                            fontSize = 22.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text("Welcome back, ${p.name}", fontSize = 14.sp)
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (p.isPremiumMember) {
                            Icon(
                                imageVector = Icons.Default.WorkspacePremium,
                                contentDescription = "Gold Crown",
                                tint = Color(0xFFFFD700),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        IconButton(onClick = { showVisitingCard = true }) {
                            Icon(
                                imageVector = Icons.Default.ContactPage,
                                contentDescription = "Digital Visiting Card",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(onClick = { showProfileEdit = !showProfileEdit }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit Profile")
                        }
                        IconButton(onClick = { viewModel.logout() }) {
                            Icon(
                                imageVector = Icons.Default.Logout,
                                contentDescription = "Logout",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }

            // Expandable Profile Edit Panel
            if (showProfileEdit) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Edit Profile Details", fontWeight = FontWeight.Bold, fontSize = 16.sp)

                            OutlinedTextField(
                                value = editName,
                                onValueChange = { editName = it },
                                label = { Text("Full Name") },
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = editCategory,
                                onValueChange = { editCategory = it },
                                label = { Text("Category (Electrician, Plumber, AC Repair, etc.)") },
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = editCity,
                                onValueChange = { editCity = it },
                                label = { Text("City (e.g., Surat, Mumbai, Delhi, Bengaluru)") },
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = editPricing,
                                onValueChange = { editPricing = it },
                                label = { Text("Pricing Per Hour (₹)") },
                                modifier = Modifier.fillMaxWidth(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                            )

                            OutlinedTextField(
                                value = editPhone,
                                onValueChange = { editPhone = it },
                                label = { Text("Phone Number") },
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = editExperience,
                                onValueChange = { editExperience = it },
                                label = { Text("Experience (Years)") },
                                modifier = Modifier.fillMaxWidth(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                            )

                            OutlinedTextField(
                                value = editAbout,
                                onValueChange = { editAbout = it },
                                label = { Text("About description") },
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 2
                            )

                            Button(
                                onClick = {
                                    viewModel.saveProviderProfile(
                                        id = p.id,
                                        name = editName,
                                        category = editCategory,
                                        city = editCity,
                                        pricing = editPricing.toDoubleOrNull() ?: p.pricingPerHour,
                                        phone = editPhone,
                                        experience = editExperience.toIntOrNull() ?: p.experienceYears,
                                        about = editAbout
                                    )
                                    showProfileEdit = false
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Save Profile Updates")
                            }
                        }
                    }
                }
            }

            // Job Alerts Notifications
            item {
                Text(text = "Job Alerts & Leads Notification", fontWeight = FontWeight.Black, fontSize = 18.sp)
            }

            if (jobAlerts.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(48.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("No new booking alerts", fontWeight = FontWeight.Bold)
                            Text("Bookings you make as a customer with ${p.name} will trigger real-time job alerts here!", fontSize = 11.sp, textAlign = TextAlign.Center)
                        }
                    }
                }
            } else {
                items(jobAlerts) { alert ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text("NEW BOOKING REQUEST", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary, fontSize = 12.sp)
                                Text("₹${alert.estimatedCost}", fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
                            }
                            Text("Customer: ${alert.customerName}", fontWeight = FontWeight.Bold)
                            Text("Address: ${alert.address}")
                            Text("Schedule: ${alert.bookingDate} @ ${alert.bookingTime}")

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { viewModel.updateBookingStatus(alert, "ACCEPTED") },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Accept Job")
                                }
                                OutlinedButton(
                                    onClick = { viewModel.updateBookingStatus(alert, "CANCELLED") },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Reject")
                                }
                            }
                        }
                    }
                }
            }

            // Provider Stats Cards Grid
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val earningsSum = bookings.filter { it.status == "COMPLETED" }.sumOf { it.estimatedCost }
                    val commissionRate = if (p.isPremiumMember) 0.05 else 0.10
                    val commission = earningsSum * commissionRate
                    val netEarnings = earningsSum - commission

                    Card(modifier = Modifier.weight(1f)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Net Earnings", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                            Text("₹${String.format("%.2f", netEarnings)}", fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color(0xFF2E7D32))
                            Text("5-10% commission cut", fontSize = 9.sp)
                        }
                    }

                    Card(modifier = Modifier.weight(1f)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Completed Jobs", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                            Text("${bookings.count { it.status == "COMPLETED" }} Jobs", fontWeight = FontWeight.Black, fontSize = 20.sp)
                            Text("Average rating ${p.rating} ★", fontSize = 9.sp)
                        }
                    }
                }
            }

            // Attendance Punch-In Card (Attendance & work history)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (attendanceStatus == "CHECKED_IN") Color(0xFFE8F5E9) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, if (attendanceStatus == "CHECKED_IN") Color(0xFF2E7D32) else Color.Transparent)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (attendanceStatus == "CHECKED_IN") Icons.Default.EventAvailable else Icons.Default.EventBusy,
                                contentDescription = "Attendance Status",
                                tint = if (attendanceStatus == "CHECKED_IN") Color(0xFF2E7D32) else MaterialTheme.colorScheme.outline,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = if (attendanceStatus == "CHECKED_IN") "Checked-In (Online)" else "Not Checked-In (Offline)",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = if (attendanceStatus == "CHECKED_IN") Color(0xFF1B5E20) else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (attendanceStatus == "CHECKED_IN") "Marked at 09:15 AM • Receiving customer calls" else "Punch-in to start receiving bookings today",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Button(
                            onClick = {
                                attendanceStatus = if (attendanceStatus == "CHECKED_IN") "NOT_MARKED" else "CHECKED_IN"
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (attendanceStatus == "CHECKED_IN") MaterialTheme.colorScheme.error else Color(0xFF2E7D32)
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(if (attendanceStatus == "CHECKED_IN") "Punch Out" else "Punch In", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Customer CRM List (Customer CRM)
            item {
                var showCrm by remember { mutableStateOf(false) }
                val context = LocalContext.current
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.People, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Customer CRM (My Clients)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                            IconButton(onClick = { showCrm = !showCrm }) {
                                Icon(
                                    imageVector = if (showCrm) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = "Toggle CRM"
                                )
                            }
                        }

                        if (showCrm) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Keep track of your recurring and favorite clients:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.height(8.dp))

                            val crmClients = listOf(
                                Triple("Amit Kumar", "+91 99988 87766", "2 Completed bookings • ₹1,200 Spent"),
                                Triple("Sneha Patel", "+91 98223 11100", "1 Completed booking • ₹800 Spent"),
                                Triple("Rajesh Mehta", "+91 76543 21098", "3 Completed bookings • ₹2,400 Spent")
                            )

                            crmClients.forEach { (name, phone, stats) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Text(phone, fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                                        Text(stats, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color(0xFF2E7D32))
                                    }
                                    Row {
                                        IconButton(onClick = {
                                            val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
                                            context.startActivity(callIntent)
                                        }) {
                                            Icon(Icons.Default.Call, contentDescription = "Call Client", tint = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }
                    }
                }
            }

            // Material Cost Calculator (Service Provider Feature)
            item {
                var showMaterialCalc by remember { mutableStateOf(false) }
                var copperWireQty by remember { mutableStateOf("") }
                var pipesQty by remember { mutableStateOf("") }
                var circuitBreakerQty by remember { mutableStateOf("") }
                var calculatedMaterialTotal by remember { mutableStateOf(0.0) }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Calculate, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Material Cost Calculator", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                            IconButton(onClick = { showMaterialCalc = !showMaterialCalc }) {
                                Icon(
                                    imageVector = if (showMaterialCalc) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = "Toggle Calculator"
                                )
                            }
                        }

                        if (showMaterialCalc) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Calculate material + wholesale costs to generate instant quote:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = copperWireQty,
                                onValueChange = { copperWireQty = it },
                                label = { Text("Copper Wire Coil Qty (₹1,200/coil)") },
                                modifier = Modifier.fillMaxWidth(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(8.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = pipesQty,
                                onValueChange = { pipesQty = it },
                                label = { Text("Heavy Duty Conduit Pipes Qty (₹150/pipe)") },
                                modifier = Modifier.fillMaxWidth(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(8.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = circuitBreakerQty,
                                onValueChange = { circuitBreakerQty = it },
                                label = { Text("Circuit Breakers (MCB) Qty (₹350/unit)") },
                                modifier = Modifier.fillMaxWidth(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(8.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = {
                                    val wires = (copperWireQty.toDoubleOrNull() ?: 0.0) * 1200.0
                                    val pipes = (pipesQty.toDoubleOrNull() ?: 0.0) * 150.0
                                    val mcbs = (circuitBreakerQty.toDoubleOrNull() ?: 0.0) * 350.0
                                    calculatedMaterialTotal = wires + pipes + mcbs
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Calculate Material Quotation Total")
                            }

                            if (calculatedMaterialTotal > 0) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text("Calculated Wholesale Cost", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            Text("₹$calculatedMaterialTotal", fontWeight = FontWeight.Black, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
                                        }
                                        Button(
                                            onClick = {
                                                viewModel.aiCostEstimate.value = "Wholesale materials cost: ₹$calculatedMaterialTotal\n" +
                                                        "Estimated markup / tax: ₹${calculatedMaterialTotal * 0.18}\n" +
                                                        "Recommended Customer Quote: ₹${calculatedMaterialTotal * 1.3} (30% Margin)"
                                                viewModel.navigateTo(Screen.AiHub)
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onPrimaryContainer, contentColor = MaterialTheme.colorScheme.primaryContainer),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text("Generate AI Quotation", fontSize = 11.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Route Optimization card (Route optimization for multiple jobs)
            item {
                var showRouteOptim by remember { mutableStateOf(false) }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Navigation, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("AI Route Optimizer", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                            IconButton(onClick = { showRouteOptim = !showRouteOptim }) {
                                Icon(
                                    imageVector = if (showRouteOptim) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = "Toggle Route"
                                )
                            }
                        }

                        if (showRouteOptim) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Your AI optimized service route for today's jobs:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.height(8.dp))

                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier.size(24.dp).background(MaterialTheme.colorScheme.primary, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("1", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text("Current Hub Location", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Market Circle, Surat", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                    }
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.MoreVert, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 4.dp).size(16.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text("Next: 1.2 km (4 min)", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier.size(24.dp).background(MaterialTheme.colorScheme.primary, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("2", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text("Job 1: Customer Amit Kumar", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("402-A, Silicon Valley Flats, VIP Road • 10:00 AM", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                    }
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.MoreVert, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 4.dp).size(16.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text("Next: 2.8 km (8 min)", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier.size(24.dp).background(Color(0xFF2E7D32), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("3", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text("Job 2: Customer Sneha Patel", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("102, Gokuldham, Adajan • 02:00 PM", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Premium Membership Banner
            if (!p.isPremiumMember) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD700).copy(alpha = 0.15f)),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color(0xFFFFD700))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = Color(0xFFFFD700))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Monthly Premium Membership", fontWeight = FontWeight.Bold, color = Color(0xFF6A4E00))
                            }
                            Text("Reduce service commission to just 5% (regular is 10-15%) and unlock the exclusive Gold Badge badge for only ₹499/month.", fontSize = 12.sp)
                            Button(
                                onClick = { viewModel.purchasePremiumMembership() },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Subscribe Now for ₹499", color = Color.Black, fontWeight = FontWeight.Black)
                            }
                        }
                    }
                }
            } else {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E20).copy(alpha = 0.1f)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1B5E20))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Active Premium Member", fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                                Text("Enjoying premium priority rankings & 5% standard commission.", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            // Job History
            item {
                Text(text = "Completed Services History", fontWeight = FontWeight.Black, fontSize = 18.sp)
            }

            val completedBookings = bookings.filter { it.status == "COMPLETED" }
            if (completedBookings.isEmpty()) {
                item {
                    Text("No completed jobs in history.", fontSize = 13.sp, color = MaterialTheme.colorScheme.outline)
                }
            } else {
                items(completedBookings) { booking ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Customer: ${booking.customerName}", fontWeight = FontWeight.Bold)
                                Text("Date: ${booking.bookingDate} @ ${booking.bookingTime}", fontSize = 12.sp)
                                if (booking.userRating > 0) {
                                    Text("Rating Given: ${booking.userRating} ★", fontWeight = FontWeight.Bold, color = Color(0xFFFFB300), fontSize = 12.sp)
                                }
                            }
                            Text("₹${booking.estimatedCost}", fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }

        if (showVisitingCard) {
            AlertDialog(
                onDismissRequest = { showVisitingCard = false },
                confirmButton = {
                    Button(
                        onClick = { showVisitingCard = false },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text("Close Card")
                    }
                },
                dismissButton = {
                    val shareText = "Hello! Check out my Digital Visiting Card on Service Mitra:\n\n" +
                            "Name: ${p.name}\n" +
                            "Category: ${p.category}\n" +
                            "Rating: ${p.rating} ★ (${p.reviewCount} reviews)\n" +
                            "Experience: ${p.experienceYears} Years\n" +
                            "City: ${p.city}\n" +
                            "Phone: ${p.phoneNumber}\n" +
                            "Let me know if you need any repair or installation service!"
                    val context = LocalContext.current
                    OutlinedButton(
                        onClick = {
                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(shareIntent, "Share Visiting Card via"))
                        }
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Share via WhatsApp")
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.ContactPage, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Digital Visiting Card", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                },
                text = {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (p.isPremiumMember) Color(0xFFFFD700).copy(alpha = 0.12f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        ),
                        border = BorderStroke(
                            width = 2.dp,
                            color = if (p.isPremiumMember) Color(0xFFFFD700) else MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .background(
                                        if (p.isPremiumMember) Color(0xFFFFD700) else MaterialTheme.colorScheme.primary,
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = p.name.take(1),
                                    color = if (p.isPremiumMember) Color.Black else Color.White,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 28.sp
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(p.name, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                                if (p.isPremiumMember) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(Icons.Default.WorkspacePremium, contentDescription = "Premium Gold", tint = Color(0xFFFFD700), modifier = Modifier.size(16.dp))
                                }
                            }
                            Text(p.category, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
                            Text("City: ${p.city} • Exp: ${p.experienceYears} Years", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                            Divider(modifier = Modifier.padding(vertical = 12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${p.rating} ★", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFFFFB300))
                                    Text("Rating", fontSize = 10.sp, color = MaterialTheme.colorScheme.outline)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${p.reviewCount}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text("Reviews", fontSize = 10.sp, color = MaterialTheme.colorScheme.outline)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("₹${p.pricingPerHour}/hr", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
                                    Text("Hourly Rate", fontSize = 10.sp, color = MaterialTheme.colorScheme.outline)
                                }
                            }

                            Divider(modifier = Modifier.padding(vertical = 12.dp))

                            // Simulated QR Code for instant scanning & contact saving!
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(100.dp)
                                        .background(Color.White, RoundedCornerShape(8.dp))
                                        .border(1.dp, Color.Black.copy(alpha = 0.15f))
                                        .padding(8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val sizeSide = size.width
                                        val step = sizeSide / 5f
                                        drawRect(color = Color.Black, topLeft = Offset(0f, 0f), size = androidx.compose.ui.geometry.Size(step * 1.5f, step * 1.5f))
                                        drawRect(color = Color.Black, topLeft = Offset(sizeSide - step * 1.5f, 0f), size = androidx.compose.ui.geometry.Size(step * 1.5f, step * 1.5f))
                                        drawRect(color = Color.Black, topLeft = Offset(0f, sizeSide - step * 1.5f), size = androidx.compose.ui.geometry.Size(step * 1.5f, step * 1.5f))

                                        drawRect(color = Color.Black, topLeft = Offset(step * 2f, step * 2f), size = androidx.compose.ui.geometry.Size(step, step))
                                        drawRect(color = Color.Black, topLeft = Offset(step * 3f, step * 2f), size = androidx.compose.ui.geometry.Size(step, step))
                                        drawRect(color = Color.Black, topLeft = Offset(step * 2f, step * 3f), size = androidx.compose.ui.geometry.Size(step, step))
                                        drawRect(color = Color.Black, topLeft = Offset(step * 4f, step * 3f), size = androidx.compose.ui.geometry.Size(step, step))
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("Scan QR Code to save Digital Card", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.outline)
                            }
                        }
                    }
                }
            )
        }
    }
}

// ==========================================
// 7. EXTRA AI FEATURES HUB SCREEN
// ==========================================
@Composable
fun AiHubScreen(viewModel: MainViewModel) {
    var estimateCategory by remember { mutableStateOf("Plumber") }
    var estimateIssue by remember { mutableStateOf("Kitchen washbasin pipe leaking heavily, water logged under kitchen cabinet.") }
    val aiCostEstimate by viewModel.aiCostEstimate.collectAsStateWithLifecycle()
    val aiCostLoading by viewModel.aiCostLoading.collectAsStateWithLifecycle()

    var chatbotMsgInput by remember { mutableStateOf("") }
    val aiChatbotHistory by viewModel.aiChatbotHistory.collectAsStateWithLifecycle()
    val aiChatbotLoading by viewModel.aiChatbotLoading.collectAsStateWithLifecycle()

    var voiceBookingInput by remember { mutableStateOf("electrician joiye che surat ma parvaade kaale savare 10 vaagye, light ni switch badalva") }
    val voiceBookingResult by viewModel.voiceBookingResult.collectAsStateWithLifecycle()
    val voiceBookingLoading by viewModel.voiceBookingLoading.collectAsStateWithLifecycle()

    var currentTab by remember { mutableStateOf(0) } // 0 = Cost Estimator, 1 = AI Support Chatbot, 2 = Voice Booking

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Extra AI Features Portal",
                fontWeight = FontWeight.Black,
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text("Experience real, server-side Gemini 3.5 AI capabilities", fontSize = 13.sp)
        }

        // Feature Selector Tab Bar
        item {
            ScrollableTabRow(
                selectedTabIndex = currentTab,
                edgePadding = 0.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Tab(selected = currentTab == 0, onClick = { currentTab = 0 }) {
                    Text("AI Costing", modifier = Modifier.padding(12.dp), fontWeight = FontWeight.Bold)
                }
                Tab(selected = currentTab == 1, onClick = { currentTab = 1 }) {
                    Text("AI Mitra Chatbot", modifier = Modifier.padding(12.dp), fontWeight = FontWeight.Bold)
                }
                Tab(selected = currentTab == 2, onClick = { currentTab = 2 }) {
                    Text("Voice Booking (Hindi/Gujarati)", modifier = Modifier.padding(12.dp), fontWeight = FontWeight.Bold)
                }
            }
        }

        when (currentTab) {
            // Cost Estimator Tab
            0 -> {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("AI Cost Estimation & Labour Breakdown", fontWeight = FontWeight.Bold, fontSize = 16.sp)

                            OutlinedTextField(
                                value = estimateCategory,
                                onValueChange = { estimateCategory = it },
                                label = { Text("Service Category (Plumber, Electrician, Carpenter)") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            )

                            OutlinedTextField(
                                value = estimateIssue,
                                onValueChange = { estimateIssue = it },
                                label = { Text("Describe Your Issue details") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                minLines = 2
                            )

                            Button(
                                onClick = { viewModel.getAiCostEstimation(estimateCategory, estimateIssue, 200.0) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Default.Psychology, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Get Smart AI Estimates")
                            }

                            if (aiCostLoading) {
                                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally).padding(16.dp))
                            }

                            aiCostEstimate?.let { result ->
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = result,
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier
                                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                                        .padding(16.dp)
                                        .fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

            // AI Support Chatbot Tab
            1 -> {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Chat with Mitra (AI Support)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Spacer(modifier = Modifier.height(8.dp))

                            // Chat bubble messages list
                            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                                if (aiChatbotHistory.isEmpty()) {
                                    Column(
                                        modifier = Modifier.align(Alignment.Center),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(Icons.Default.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                                        Text("Ask anything in Gujarati, Hindi or English", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }
                                } else {
                                    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(aiChatbotHistory) { msg ->
                                            val isCustomer = msg.sender == "CUSTOMER"
                                            Box(
                                                modifier = Modifier.fillMaxWidth(),
                                                contentAlignment = if (isCustomer) Alignment.CenterEnd else Alignment.CenterStart
                                            ) {
                                                Surface(
                                                    color = if (isCustomer) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                                    shape = RoundedCornerShape(12.dp),
                                                    modifier = Modifier.widthIn(max = 240.dp)
                                                ) {
                                                    Text(
                                                        text = msg.text,
                                                        color = if (isCustomer) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                                        modifier = Modifier.padding(10.dp),
                                                        fontSize = 13.sp
                                                    )
                                                }
                                            }
                                        }
                                        if (aiChatbotLoading) {
                                            item {
                                                Text("Mitra is thinking...", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Input row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = chatbotMsgInput,
                                    onValueChange = { chatbotMsgInput = it },
                                    placeholder = { Text("Ask: kem cho? Plumber list batao...") },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                )

                                IconButton(
                                    onClick = {
                                        if (chatbotMsgInput.isNotBlank()) {
                                            viewModel.sendAiChatbotMessage(chatbotMsgInput)
                                            chatbotMsgInput = ""
                                        }
                                    },
                                    modifier = Modifier
                                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                                        .size(40.dp)
                                ) {
                                    Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White)
                                }
                            }
                        }
                    }
                }
            }

            // Voice Booking Tab
            2 -> {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Voice Command Parse & Auto Form pre-fill", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Input a voice-styled command spoken in native Gujarati or Hindi, and see Gemini parse it instantly into a structured order:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                            OutlinedTextField(
                                value = voiceBookingInput,
                                onValueChange = { voiceBookingInput = it },
                                label = { Text("Voice Input Speech Text") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                leadingIcon = { Icon(Icons.Default.Mic, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                            )

                            // Voice helper quick tags
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                SuggestionChip(
                                    onClick = { voiceBookingInput = "Mane ek plumber joiye che Vadodara ma paani tapakva mate" },
                                    label = { Text("Gujarati Plumber", fontSize = 10.sp) }
                                )
                                SuggestionChip(
                                    onClick = { voiceBookingInput = "Ahmedabad me ac repair karvana hai parso subah" },
                                    label = { Text("Hindi AC Repair", fontSize = 10.sp) }
                                )
                            }

                            Button(
                                onClick = { viewModel.parseVoiceBookingCommand(voiceBookingInput) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Parse Voice Details with AI")
                            }

                            if (voiceBookingLoading) {
                                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally).padding(16.dp))
                            }

                            voiceBookingResult?.let { result ->
                                Spacer(modifier = Modifier.height(8.dp))
                                Column(
                                    modifier = Modifier
                                        .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                                        .padding(16.dp)
                                        .fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text("AI Extracted Order Details:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                                    Row {
                                        Text("Category: ", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(result.category ?: "Not specified", fontSize = 13.sp)
                                    }
                                    Row {
                                        Text("City Target: ", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(result.city ?: "Not specified", fontSize = 13.sp)
                                    }
                                    Row {
                                        Text("Date requested: ", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(result.date ?: "Not specified", fontSize = 13.sp)
                                    }
                                    Row {
                                        Text("Time slot: ", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(result.time ?: "Not specified", fontSize = 13.sp)
                                    }
                                    Row {
                                        Text("Summary: ", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(result.description, fontSize = 13.sp)
                                    }

                                    Divider(modifier = Modifier.padding(vertical = 4.dp))

                                    Button(
                                        onClick = {
                                            viewModel.selectedCategory.value = result.category ?: "All"
                                            viewModel.selectedCity.value = result.city ?: "Surat"
                                            viewModel.navigateTo(Screen.CustomerDashboard)
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                    ) {
                                        Text("Pre-fill Dashboard & Search")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 8. REVENUE DASHBOARD SCREEN (PLATFORM BUSINESS)
// ==========================================
@Composable
fun RevenueDashboardScreen(viewModel: MainViewModel) {
    val transactions by viewModel.allTransactions.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Platform Revenue Mitra",
                fontWeight = FontWeight.Black,
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text("Service Mitra Business Income Model Dashboard", fontSize = 13.sp)
        }

        // Summary Cards Grid
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Total Platform Net Revenue", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    val totalRev = transactions.sumOf { it.amount }
                    Text("₹${String.format("%.2f", totalRev)}", fontWeight = FontWeight.Black, fontSize = 32.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Live metrics from commissions & memberships saved in DB", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
                }
            }
        }

        // Business streams detail grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val commissionRev = transactions.filter { it.type == "COMMISSION" }.sumOf { it.amount }
                val premiumRev = transactions.filter { it.type == "PREMIUM_MEMBERSHIP" }.sumOf { it.amount }

                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Booking Cuts (5-15%)", fontSize = 11.sp)
                        Text("₹${String.format("%.2f", commissionRev)}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
                    }
                }

                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Gold Memberships", fontSize = 11.sp)
                        Text("₹${String.format("%.2f", premiumRev)}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF6A4E00))
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val adsRev = transactions.filter { it.type == "FEATURED_AD" }.sumOf { it.amount }
                val leadsRev = transactions.filter { it.type == "LEAD_PURCHASE" }.sumOf { it.amount }

                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Ad Listing Spaces", fontSize = 11.sp)
                        Text("₹${String.format("%.2f", adsRev)}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                }

                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Leads Purchase", fontSize = 11.sp)
                        Text("₹${String.format("%.2f", leadsRev)}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                }
            }
        }

        // Ad and Leads Buy Actions For testing
        item {
            Text("Partner Leads & Ads Simulator", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Act as a service provider to purchase ads/leads and record transactions:", fontSize = 11.sp)

                    Button(
                        onClick = { viewModel.purchaseFeaturedAd() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                    ) {
                        Text("Simulate: Buy Featured Ads Listing (₹250)")
                    }

                    Button(
                        onClick = { viewModel.purchaseLead(75.0, "Contact Details for CCTV project in Surat") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                    ) {
                        Text("Simulate: Buy Customer Lead (₹75)")
                    }
                }
            }
        }

        // Ledger of Platform Revenue Transactions
        item {
            Text(text = "Revenue Audit Ledger", fontWeight = FontWeight.Black, fontSize = 18.sp)
        }

        if (transactions.isEmpty()) {
            item {
                Text("No transactions logged yet.", fontSize = 13.sp, color = MaterialTheme.colorScheme.outline)
            }
        } else {
            items(transactions) { tx ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                color = when (tx.type) {
                                    "COMMISSION" -> MaterialTheme.colorScheme.primaryContainer
                                    "PREMIUM_MEMBERSHIP" -> Color(0xFFFFD700).copy(alpha = 0.2f)
                                    "FEATURED_AD" -> MaterialTheme.colorScheme.secondaryContainer
                                    else -> MaterialTheme.colorScheme.tertiaryContainer
                                },
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = tx.type,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    color = when (tx.type) {
                                        "PREMIUM_MEMBERSHIP" -> Color(0xFF6A4E00)
                                        else -> Color.Unspecified
                                    }
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = tx.description, fontSize = 12.sp, overflow = TextOverflow.Ellipsis)
                        }
                        Text(
                            text = "+₹${tx.amount}",
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF2E7D32),
                            fontSize = 15.sp,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

// =========================================================================
// INNOVATIONS HUB SCREEN - Showcase & Simulators for 50+ Premium Features
// =========================================================================
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InnovationsHubScreen(viewModel: MainViewModel) {
    var selectedTab by remember { mutableStateOf(0) }
    val context = LocalContext.current

    // Tab list names
    val tabs = listOf(
        Triple("Trust & Video", Icons.Default.Security, 0),
        Triple("Tech Tools", Icons.Default.Build, 1),
        Triple("Convenience", Icons.Default.Home, 2),
        Triple("Market & Biz", Icons.Default.Business, 3),
        Triple("Future AI & Rev", Icons.Default.FlashOn, 4)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Hero Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f),
                            MaterialTheme.colorScheme.background
                        )
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = null,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(28.dp)
                    )
                    Text(
                        text = "Innovations & Pro Portal",
                        fontWeight = FontWeight.Black,
                        fontSize = 24.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Interactive, real-time simulators for 50+ cutting-edge next-gen features. Explore Trust, Safety, AI Diagnostics, and GST ledger systems below.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Horizontal Scrollable Tab Row
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth()
        ) {
            tabs.forEach { (title, icon, idx) ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    modifier = Modifier.testTag("innovations_tab_$idx")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(16.dp))
                        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }
        }

        Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when (selectedTab) {
                // TAB 0: TRUST, SAFETY & VIDEO SERVICES
                0 -> {
                    // Video Call Simulator
                    item {
                        var isCallActive by remember { mutableStateOf(false) }
                        var callTimer by remember { mutableStateOf(0) }
                        var callType by remember { mutableStateOf("INSPECTION") } // INSPECTION or SUPPORT

                        LaunchedEffect(isCallActive) {
                            if (isCallActive) {
                                callTimer = 0
                                while (isCallActive) {
                                    kotlinx.coroutines.delay(1000)
                                    callTimer++
                                }
                            }
                        }

                        Card(
                            modifier = Modifier.fillMaxWidth().testTag("video_call_simulator_card"),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Default.Videocam, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                        Text("Live Inspection & Support", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    }
                                    if (isCallActive) {
                                        Surface(color = Color(0xFFD32F2F), shape = RoundedCornerShape(4.dp)) {
                                            Text(
                                                "LIVE ${String.format("%02d:%02d", callTimer / 60, callTimer % 60)}",
                                                color = Color.White,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                Text(
                                    text = "Perform remote video call inspections before technician dispatch to save fuel and verify site issues, or contact live video customer care.",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                if (!isCallActive) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                        Button(
                                            onClick = {
                                                callType = "INSPECTION"
                                                isCallActive = true
                                            },
                                            modifier = Modifier.weight(1f).testTag("start_video_inspection_button"),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Icon(Icons.Default.Handyman, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Inspect Site", fontSize = 11.sp)
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                callType = "SUPPORT"
                                                isCallActive = true
                                            },
                                            modifier = Modifier.weight(1f).testTag("start_video_support_button"),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Icon(Icons.Default.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Video Support", fontSize = 11.sp)
                                        }
                                    }
                                } else {
                                    // Animated Active Call Box
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(180.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(Color.Black)
                                            .padding(12.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                            Icon(
                                                Icons.Default.Videocam,
                                                contentDescription = null,
                                                tint = Color.White.copy(alpha = 0.5f),
                                                modifier = Modifier.size(48.dp)
                                            )
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Text(
                                                text = if (callType == "INSPECTION") "Inspecting Burned Wire Site with Electrician" else "Live Service Mitra Video Assistance",
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                textAlign = TextAlign.Center
                                            )
                                            Text(
                                                text = "Simulated high-definition connection secure • 120 FPS",
                                                color = Color.Green,
                                                fontSize = 10.sp
                                            )
                                            Spacer(modifier = Modifier.height(16.dp))
                                            Button(
                                                onClick = { isCallActive = false },
                                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Text("Hang Up / Disconnect", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Before & After Work Photo Proofs
                    item {
                        var hasBeforePhoto by remember { mutableStateOf(false) }
                        var hasAfterPhoto by remember { mutableStateOf(false) }
                        var hasVideoProof by remember { mutableStateOf(false) }

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Default.CameraAlt, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Text("Job Media Audit & Video Proofs", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                }
                                Text("Technicians must log before/after photos and a 10-second completion video to auto-release escrow payouts.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(72.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(if (hasBeforePhoto) Color(0xFFE8F5E9) else MaterialTheme.colorScheme.secondaryContainer)
                                                .clickable { hasBeforePhoto = !hasBeforePhoto },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (hasBeforePhoto) {
                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(24.dp))
                                                    Text("Uploaded (Dirty)", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                                                }
                                            } else {
                                                Text("📸 Before Photo", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSecondaryContainer, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }

                                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(72.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(if (hasAfterPhoto) Color(0xFFE8F5E9) else MaterialTheme.colorScheme.secondaryContainer)
                                                .clickable { hasAfterPhoto = !hasAfterPhoto },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (hasAfterPhoto) {
                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(24.dp))
                                                    Text("Uploaded (Fixed)", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                                                }
                                            } else {
                                                Text("📸 After Photo", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSecondaryContainer, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }

                                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(72.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(if (hasVideoProof) Color(0xFFE8F5E9) else MaterialTheme.colorScheme.secondaryContainer)
                                                .clickable { hasVideoProof = !hasVideoProof },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (hasVideoProof) {
                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(24.dp))
                                                    Text("Video Saved", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                                                }
                                            } else {
                                                Text("🎥 Video Proof", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSecondaryContainer, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Trust, Verification Badges & Insurance
                    item {
                        var isInsuranceEnabled by remember { mutableStateOf(true) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Aadhaar & Police Verification", fontWeight = FontWeight.Bold, fontSize = 15.sp)

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        color = Color(0xFFE8F5E9),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Column {
                                                Text("Aadhaar KYC", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color(0xFF1B5E20))
                                                Text("UIDAI Secured", fontSize = 9.sp, color = Color(0xFF2E7D32))
                                            }
                                        }
                                    }

                                    Surface(
                                        color = Color(0xFFE8F5E9),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.Security, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Column {
                                                Text("Police Badge", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color(0xFF1B5E20))
                                                Text("Records Clear", fontSize = 9.sp, color = Color(0xFF2E7D32))
                                            }
                                        }
                                    }
                                }

                                Divider(modifier = Modifier.padding(vertical = 4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("₹10,000 Direct Booking Liability Insurance", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text("Covers accidental damage during repair automatically (adds ₹15 fee)", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Switch(
                                        checked = isInsuranceEnabled,
                                        onCheckedChange = { isInsuranceEnabled = it }
                                    )
                                }
                            }
                        }
                    }

                    // Red Blinking SOS Button & Emergency Responders
                    item {
                        var isSosAlertActive by remember { mutableStateOf(false) }

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                            border = BorderStroke(1.dp, Color(0xFFEF5350))
                        ) {
                            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFC62828))
                                    Text("Emergency SOS panic triggers", fontWeight = FontWeight.Black, fontSize = 15.sp, color = Color(0xFFC62828))
                                }

                                Text(
                                    text = "If you encounter unsafe conduct, click below. Your live coordinates, audio snippet, and KYC details will instantly dispatch local police and alert Service Mitra crisis team.",
                                    fontSize = 11.sp,
                                    color = Color(0xFFC62828).copy(alpha = 0.8f),
                                    textAlign = TextAlign.Center
                                )

                                Button(
                                    onClick = { isSosAlertActive = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                                    modifier = Modifier.fillMaxWidth().testTag("sos_button"),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text("🚨 ACTIVATE SOS EMERGENCY (POLICE & HQ)", fontWeight = FontWeight.Black)
                                }

                                if (isSosAlertActive) {
                                    AlertDialog(
                                        onDismissRequest = { isSosAlertActive = false },
                                        title = { Text("🚨 EMERGENCY SOS ACTIVE", color = Color(0xFFC62828), fontWeight = FontWeight.Black) },
                                        text = {
                                            Text(
                                                "Broadcasting GPS Coordinates to City Ward control and dispatching nearest response vehicle.\n\nEmergency Contacts Alerted:\n• Police Control Room (100)\n• Local Ward Representative\n• Emergency Hotline (+91 99988 77665)\n\nStay Calm. Help is on the way.",
                                                fontSize = 13.sp
                                            )
                                        },
                                        confirmButton = {
                                            Button(
                                                onClick = { isSosAlertActive = false },
                                                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                                            ) {
                                                Text("De-activate Alert (False Alarm)")
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Fraud Reporting Form
                    item {
                        var reportedProvider by remember { mutableStateOf("") }
                        var fraudDetails by remember { mutableStateOf("") }
                        var isReportSubmitted by remember { mutableStateOf(false) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Report Fraud or Escrow Overcharging", fontWeight = FontWeight.Bold, fontSize = 15.sp)

                                OutlinedTextField(
                                    value = reportedProvider,
                                    onValueChange = { reportedProvider = it },
                                    label = { Text("Provider Name / Booking ID") },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    shape = RoundedCornerShape(8.dp)
                                )

                                OutlinedTextField(
                                    value = fraudDetails,
                                    onValueChange = { fraudDetails = it },
                                    label = { Text("Describe Fraud details (Direct payment pressure, overcharging, etc.)") },
                                    modifier = Modifier.fillMaxWidth(),
                                    minLines = 2,
                                    shape = RoundedCornerShape(8.dp)
                                )

                                Button(
                                    onClick = {
                                        if (reportedProvider.isNotEmpty() && fraudDetails.isNotEmpty()) {
                                            isReportSubmitted = true
                                            reportedProvider = ""
                                            fraudDetails = ""
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Submit Anonymous Trust Report")
                                }

                                if (isReportSubmitted) {
                                    Text(
                                        "Report logged successfully in the decentral trust database. Our compliance officer will audit this provider within 4 hours.",
                                        color = Color(0xFF2E7D32),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // TAB 1: TECHNICIAN & TEAM TOOLS
                1 -> {
                    // Material Inventory Management
                    item {
                        var switchQty by remember { mutableStateOf(12) }
                        var conduitQty by remember { mutableStateOf(24) }
                        var wireQty by remember { mutableStateOf(4) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Default.Build, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                        Text("Technician Inventory Manager", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    }
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            "Value: ₹${(switchQty * 120) + (conduitQty * 150) + (wireQty * 1500)}",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 11.sp,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Text("Keep track of your micro-inventory and parts in your utility vehicle to prevent running out during active appointments.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                // Item 1
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Column {
                                        Text("16A Modular Switch", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Rate: ₹120 each", fontSize = 10.sp, color = MaterialTheme.colorScheme.outline)
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        IconButton(onClick = { if (switchQty > 0) switchQty-- }) {
                                            Icon(Icons.Default.Remove, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                        Text("$switchQty units", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        IconButton(onClick = { switchQty++ }) {
                                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }

                                // Item 2
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Column {
                                        Text("Heavy Duty PVC Conduit", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Rate: ₹150 each", fontSize = 10.sp, color = MaterialTheme.colorScheme.outline)
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        IconButton(onClick = { if (conduitQty > 0) conduitQty-- }) {
                                            Icon(Icons.Default.Remove, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                        Text("$conduitQty pipes", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        IconButton(onClick = { conduitQty++ }) {
                                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }

                                // Item 3
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Column {
                                        Text("1.5sq mm Copper Cable Roll", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Rate: ₹1,500/coil", fontSize = 10.sp, color = MaterialTheme.colorScheme.outline)
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        IconButton(onClick = { if (wireQty > 0) wireQty-- }) {
                                            Icon(Icons.Default.Remove, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                        Text("$wireQty coils", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        IconButton(onClick = { wireQty++ }) {
                                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // QR Code Attendance Scanner
                    item {
                        var isScanning by remember { mutableStateOf(false) }
                        var scanResult by remember { mutableStateOf("") }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("QR Code Attendance Punch", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Scan the society's entry QR code or customer's validation key to record attendance and unlock billing.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                if (!isScanning && scanResult.isEmpty()) {
                                    Button(
                                        onClick = {
                                            isScanning = true
                                            scanResult = ""
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Icon(Icons.Default.QrCode, contentDescription = null)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Scan Society / Job QR Code")
                                    }
                                } else if (isScanning) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(140.dp)
                                            .background(Color.Black, RoundedCornerShape(8.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Text("Simulating Camera Viewfinder QR scan...", color = Color.White, fontSize = 11.sp)
                                        }
                                    }

                                    LaunchedEffect(Unit) {
                                        kotlinx.coroutines.delay(2000)
                                        isScanning = false
                                        scanResult = "Success! Verified at Silver Heights Society, Ward 4, Surat. Session open."
                                    }
                                }

                                if (scanResult.isNotEmpty()) {
                                    Surface(color = Color(0xFFE8F5E9), shape = RoundedCornerShape(8.dp)) {
                                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(scanResult, fontSize = 11.sp, color = Color(0xFF1B5E20), fontWeight = FontWeight.Bold)
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    TextButton(onClick = { scanResult = "" }) {
                                        Text("Reset / Scan Again")
                                    }
                                }
                            }
                        }
                    }

                    // Digital customer signature pad simulator
                    item {
                        var signatureText by remember { mutableStateOf("") }
                        var isSigned by remember { mutableStateOf(false) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Customer Digital Signature", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Collect the customer's signature directly on screen to secure work completion proof.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(110.dp)
                                        .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                                        .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), RoundedCornerShape(8.dp))
                                        .clickable {
                                            isSigned = true
                                            signatureText = "Scribble stroke secure: Sneha_Patel_Hash_${System.currentTimeMillis() % 10000}"
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (!isSigned) {
                                        Text("👇 Tap or Draw here to scribble Customer Signature", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                    } else {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text("𝘚𝘯𝘦𝘩𝘢 𝘗𝘢𝘵𝘦𝘭", fontSize = 24.sp, fontWeight = FontWeight.Medium, fontFamily = FontFamily.Cursive)
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(signatureText, fontSize = 9.sp, color = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    TextButton(
                                        onClick = {
                                            isSigned = false
                                            signatureText = ""
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Clear Pad")
                                    }

                                    Button(
                                        onClick = {
                                            if (isSigned) {
                                                // Save completion text
                                            }
                                        },
                                        enabled = isSigned,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text("Lock Signature", fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }

                    // Fuel & Expense Tracker
                    item {
                        var listExpenses = remember { mutableStateListOf(
                            Triple("Petrol (Activa fuel)", "Fuel", 220.0),
                            Triple("Heavy duty tape bundle", "Materials", 90.0)
                        ) }
                        var expenseTitle by remember { mutableStateOf("") }
                        var expenseType by remember { mutableStateOf("Fuel") }
                        var expenseCost by remember { mutableStateOf("") }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Fuel & Daily Outlay Tracker", fontWeight = FontWeight.Bold, fontSize = 15.sp)

                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Text("Total Outlays logged today:", fontSize = 11.sp)
                                    Text("₹${listExpenses.sumOf { it.third }}", fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.error)
                                }

                                listExpenses.forEach { (title, cat, valCost) ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(6.dp)).padding(8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("$title ($cat)", fontSize = 11.sp)
                                        Text("₹$valCost", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                    }
                                }

                                Divider()

                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                                    OutlinedTextField(
                                        value = expenseTitle,
                                        onValueChange = { expenseTitle = it },
                                        label = { Text("Expense detail") },
                                        modifier = Modifier.weight(1.5f),
                                        shape = RoundedCornerShape(6.dp),
                                        singleLine = true
                                    )

                                    OutlinedTextField(
                                        value = expenseCost,
                                        onValueChange = { expenseCost = it },
                                        label = { Text("Cost (₹)") },
                                        modifier = Modifier.weight(1f),
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        shape = RoundedCornerShape(6.dp),
                                        singleLine = true
                                    )
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Text("Category:", fontSize = 11.sp)
                                    listOf("Fuel", "Materials", "Food").forEach { cat ->
                                        FilterChip(
                                            selected = expenseType == cat,
                                            onClick = { expenseType = cat },
                                            label = { Text(cat, fontSize = 10.sp) }
                                        )
                                    }
                                }

                                Button(
                                    onClick = {
                                        val costNum = expenseCost.toDoubleOrNull() ?: 0.0
                                        if (expenseTitle.isNotEmpty() && costNum > 0.0) {
                                            listExpenses.add(Triple(expenseTitle, expenseType, costNum))
                                            expenseTitle = ""
                                            expenseCost = ""
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text("Log Outlay Entry")
                                }
                            }
                        }
                    }

                    // Team & Helper Management (Multiple workers)
                    item {
                        var teamList = remember { mutableStateListOf(
                            Triple("Rohan Shah", "Assistant Electrician", "CHECKED_IN"),
                            Triple("Karan Patel", "Trainee Helper", "NOT_MARKED")
                        ) }
                        var newTeamName by remember { mutableStateOf("") }
                        var newTeamRole by remember { mutableStateOf("Helper") }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Team & Worker Management", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Lead partner can register helpers and check attendance/job deployments on the fly.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                teamList.forEach { (name, role, status) ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f), RoundedCornerShape(8.dp)).padding(10.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                            Text(role, fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                        }
                                        Surface(
                                            color = if (status == "CHECKED_IN") Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = if (status == "CHECKED_IN") "Active" else "Offline",
                                                color = if (status == "CHECKED_IN") Color(0xFF2E7D32) else Color(0xFFC62828),
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 10.sp,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                                    OutlinedTextField(
                                        value = newTeamName,
                                        onValueChange = { newTeamName = it },
                                        label = { Text("Helper name") },
                                        modifier = Modifier.weight(1.5f),
                                        shape = RoundedCornerShape(6.dp),
                                        singleLine = true
                                    )
                                    OutlinedTextField(
                                        value = newTeamRole,
                                        onValueChange = { newTeamRole = it },
                                        label = { Text("Role") },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(6.dp),
                                        singleLine = true
                                    )
                                }

                                Button(
                                    onClick = {
                                        if (newTeamName.isNotEmpty()) {
                                            teamList.add(Triple(newTeamName, newTeamRole, "CHECKED_IN"))
                                            newTeamName = ""
                                            newTeamRole = "Helper"
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text("Deploy New Helper")
                                }
                            }
                        }
                    }
                }

                // TAB 2: CUSTOMER CONVENIENCE & MARKETING
                2 -> {
                    // Annual Maintenance Contracts (AMC)
                    item {
                        var selectedPlanIndex by remember { mutableStateOf(0) }
                        var activeAmcPlan by remember { mutableStateOf("None Active") }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("Annual Maintenance Contracts (AMC)", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text("Unlock unlimited emergency repairs, 4 maintenance visits, and zero call-out charges for your home.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Card(
                                        modifier = Modifier.weight(1f).clickable { selectedPlanIndex = 0 },
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (selectedPlanIndex == 0) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                                        ),
                                        border = if (selectedPlanIndex == 0) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text("Lite Care Plan", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                            Text("₹1,499 / Year", fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
                                            Text("AC + Electrical", fontSize = 9.sp, textAlign = TextAlign.Center)
                                        }
                                    }

                                    Card(
                                        modifier = Modifier.weight(1f).clickable { selectedPlanIndex = 1 },
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (selectedPlanIndex == 1) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                                        ),
                                        border = if (selectedPlanIndex == 1) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text("Premium Shield", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                            Text("₹3,499 / Year", fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
                                            Text("Whole Home Cover", fontSize = 9.sp, textAlign = TextAlign.Center)
                                        }
                                    }
                                }

                                Button(
                                    onClick = {
                                        val price = if (selectedPlanIndex == 0) 1499.0 else 3499.0
                                        activeAmcPlan = if (selectedPlanIndex == 0) "Active: Lite Care Plan" else "Active: Premium Shield Care"
                                        viewModel.purchaseAmcSubscription(price, if (selectedPlanIndex == 0) "Lite Care AMC plan" else "Premium Shield AMC plan")
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Subscribe to Selected AMC Plan")
                                }

                                if (activeAmcPlan != "None Active") {
                                    Surface(color = Color(0xFFE8F5E9), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFF2E7D32))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text("$activeAmcPlan • Receipt registered in Ledger & database", fontSize = 11.sp, color = Color(0xFF1B5E20), fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Recurring Bookings Scheduler
                    item {
                        var recurringPeriod by remember { mutableStateOf("Weekly") }
                        var selectedDay by remember { mutableStateOf("Sunday") }
                        var isScheduleSaved by remember { mutableStateOf(false) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Recurring Booking Scheduler", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Automate home tasks. Schedule home cleaning, gardening, or physical therapy on a loop.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Weekly", "Bi-Weekly", "Monthly").forEach { period ->
                                        FilterChip(
                                            selected = recurringPeriod == period,
                                            onClick = { recurringPeriod = period },
                                            label = { Text(period, fontSize = 11.sp) }
                                        )
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text("Preferred Day:", fontSize = 12.sp)
                                    listOf("Sunday", "Tuesday", "Friday").forEach { day ->
                                        FilterChip(
                                            selected = selectedDay == day,
                                            onClick = { selectedDay = day },
                                            label = { Text(day, fontSize = 11.sp) }
                                        )
                                    }
                                }

                                Button(
                                    onClick = { isScheduleSaved = true },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Lock Recurring Schedule Series")
                                }

                                if (isScheduleSaved) {
                                    Text(
                                        "Saved! Automatically scheduling recurring visits every $recurringPeriod on $selectedDay. Notification reminders are scheduled.",
                                        color = Color(0xFF2E7D32),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // Family Account Linker
                    item {
                        var familyMemberPhone by remember { mutableStateOf("") }
                        var familyMemberRole by remember { mutableStateOf("Spouse") }
                        var linkedFamilyCount by remember { mutableStateOf(1) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Family Account Wallet Sharing", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Link your family members (parents, children, spouse) to let them book services using a shared family credit pool.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    OutlinedTextField(
                                        value = familyMemberPhone,
                                        onValueChange = { familyMemberPhone = it },
                                        label = { Text("Phone (+91)") },
                                        modifier = Modifier.weight(1.5f),
                                        shape = RoundedCornerShape(6.dp),
                                        singleLine = true
                                    )
                                    OutlinedTextField(
                                        value = familyMemberRole,
                                        onValueChange = { familyMemberRole = it },
                                        label = { Text("Relation") },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(6.dp),
                                        singleLine = true
                                    )
                                }

                                Button(
                                    onClick = {
                                        if (familyMemberPhone.isNotEmpty()) {
                                            linkedFamilyCount++
                                            familyMemberPhone = ""
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text("Link Family Member")
                                }

                                Text("Linked Family Members: $linkedFamilyCount Active", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }

                    // Society / Apartment block booking discounts
                    item {
                        var blockCount by remember { mutableStateOf(10) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Society / Block Group Booking Deals", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Book together as a housing society (Silver Heights, Orchid Green, etc.) and get automated bulk discount tier percentages on platform labor.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Text("Number of apartments joining booking:", fontSize = 12.sp)
                                    Text("$blockCount homes", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                }

                                Slider(
                                    value = blockCount.toFloat(),
                                    onValueChange = { blockCount = it.toInt() },
                                    valueRange = 1f..40f,
                                    steps = 38
                                )

                                val calculatedDiscount = when {
                                    blockCount >= 30 -> 25
                                    blockCount >= 15 -> 18
                                    blockCount >= 5 -> 10
                                    else -> 0
                                }

                                Box(
                                    modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp)).padding(12.dp)
                                ) {
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("Group Discount Applied:", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text("$calculatedDiscount% OFF labor", fontWeight = FontWeight.Black, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }

                    // Technician Marketing campaigns (WhatsApp / SMS blasts)
                    item {
                        var isBlastingCampaign by remember { mutableStateOf(false) }
                        var campaignResultText by remember { mutableStateOf("") }
                        var selectPromoMessage by remember { mutableStateOf("Festival Blast: 15% off Diwali Cleaning Care") }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("WhatsApp / SMS Marketing Blast", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Act as a service provider and broadcast promotional messages to your past client book to boost bookings.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                listOf(
                                    "Festival Blast: 15% off Diwali Cleaning Care",
                                    "Reactivation: Free switchboard audit this Saturday!",
                                    "Monsoon Care: Block pipe cleaning package at ₹399 only"
                                ).forEach { msg ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth().clickable { selectPromoMessage = msg }.padding(vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = selectPromoMessage == msg,
                                            onClick = { selectPromoMessage = msg }
                                        )
                                        Text(msg, fontSize = 12.sp)
                                    }
                                }

                                if (!isBlastingCampaign) {
                                    Button(
                                        onClick = {
                                            isBlastingCampaign = true
                                            campaignResultText = ""
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text("Send Blasts to 120 Client Contacts")
                                    }
                                } else {
                                    CircularProgressIndicator()
                                    LaunchedEffect(Unit) {
                                        kotlinx.coroutines.delay(2000)
                                        isBlastingCampaign = false
                                        campaignResultText = "Campaign successfully dispatched! 120 messages sent via WhatsApp/SMS integration. Expected response rates +12% bookings."
                                    }
                                }

                                if (campaignResultText.isNotEmpty()) {
                                    Text(campaignResultText, color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }

                // TAB 3: MARKETPLACE, GST & BUSINESS AUDITS
                3 -> {
                    // Marketplace Procurement (Materials purchase & rentals)
                    item {
                        var cartTotal by remember { mutableStateOf(0.0) }
                        var purchaseSuccessMsg by remember { mutableStateOf("") }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Text("B2B Materials & Rental Marketplace", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            "Cart: ₹$cartTotal",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 11.sp,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                                Text("Order materials, spare parts, or rent heavy tools directly with wholesale logistics integration.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                // Item 1
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Column {
                                        Text("Goldmedal Modular Socket (Wholesale pack of 10)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Price: ₹850", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                                    }
                                    Button(onClick = { cartTotal += 850.0 }, shape = RoundedCornerShape(6.dp)) {
                                        Text("Add", fontSize = 11.sp)
                                    }
                                }

                                // Item 2
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Column {
                                        Text("Heavy Demolition Hammer Drill (24 Hour Rental)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Price: ₹350 / Day", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                                    }
                                    Button(onClick = { cartTotal += 350.0 }, shape = RoundedCornerShape(6.dp)) {
                                        Text("Rent", fontSize = 11.sp)
                                    }
                                }

                                // Item 3
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Column {
                                        Text("Finolex 3-Core Submersible Cable (100m Drum)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Price: ₹3,999", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                                    }
                                    Button(onClick = { cartTotal += 3999.0 }, shape = RoundedCornerShape(6.dp)) {
                                        Text("Add", fontSize = 11.sp)
                                    }
                                }

                                if (cartTotal > 0.0) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                        TextButton(onClick = { cartTotal = 0.0 }, modifier = Modifier.weight(1f)) {
                                            Text("Clear Cart")
                                        }
                                        Button(
                                            onClick = {
                                                viewModel.purchaseLead(cartTotal * 0.1, "Materials Marketplace wholesale cut commission")
                                                purchaseSuccessMsg = "Order securely processed! Logistics vehicle dispatched for Surat depot. ₹${cartTotal * 0.1} platform commission cut logged."
                                                cartTotal = 0.0
                                            },
                                            modifier = Modifier.weight(1f),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text("Order & Checkout", fontSize = 11.sp)
                                        }
                                    }
                                }

                                if (purchaseSuccessMsg.isNotEmpty()) {
                                    Text(purchaseSuccessMsg, color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                }
                            }
                        }
                    }

                    // Accounting, P/L, GST Audit & Report Exporter
                    item {
                        var reportDlProgress by remember { mutableStateOf(0f) }
                        var isDownloadingReport by remember { mutableStateOf(false) }
                        var reportType by remember { mutableStateOf("PDF Ledger") }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("GST Accounting & Profits Dashboard", fontWeight = FontWeight.Bold, fontSize = 15.sp)

                                Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text("Monthly Financial Summary (Q2 2026)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                            Text("Gross Income:", fontSize = 11.sp)
                                            Text("₹42,390.00", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                        }
                                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                            Text("Tax Liability (CGST + SGST @ 18%):", fontSize = 11.sp)
                                            Text("₹7,630.20", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.error)
                                        }
                                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                            Text("Partner Team Expense:", fontSize = 11.sp)
                                            Text("₹6,400.00", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                        }
                                        Divider()
                                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                            Text("Net Platform Profit After GST:", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                            Text("₹28,359.80", fontWeight = FontWeight.Black, fontSize = 12.sp, color = Color(0xFF2E7D32))
                                        }
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Button(
                                        onClick = {
                                            reportType = "PDF Ledger"
                                            isDownloadingReport = true
                                            reportDlProgress = 0f
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Icon(Icons.Default.Description, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Export PDF", fontSize = 11.sp)
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            reportType = "Excel Spreadsheet"
                                            isDownloadingReport = true
                                            reportDlProgress = 0f
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Icon(Icons.Default.Description, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Export Excel", fontSize = 11.sp)
                                    }
                                }

                                if (isDownloadingReport) {
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                            Text("Generating GST compliant $reportType...", fontSize = 10.sp)
                                            Text("${(reportDlProgress * 100).toInt()}%", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                        }
                                        LinearProgressIndicator(progress = reportDlProgress, modifier = Modifier.fillMaxWidth())
                                    }

                                    LaunchedEffect(isDownloadingReport) {
                                        while (reportDlProgress < 1.0f) {
                                            kotlinx.coroutines.delay(150)
                                            reportDlProgress += 0.1f
                                        }
                                        isDownloadingReport = false
                                        android.widget.Toast.makeText(context, "$reportType saved in Downloads folder", android.widget.Toast.LENGTH_LONG).show()
                                    }
                                }
                            }
                        }
                    }

                    // Enterprise Bulk Maintenance Portal
                    item {
                        var enterpriseName by remember { mutableStateOf("") }
                        var bulkMachineCount by remember { mutableStateOf("12 AC Units") }
                        var enterpriseSuccess by remember { mutableStateOf(false) }

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Enterprise Corporate Maintenance", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Register hotels, factories, or offices for bulk maintenance SLA coverage.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                OutlinedTextField(
                                    value = enterpriseName,
                                    onValueChange = { enterpriseName = it },
                                    label = { Text("Corporate Name (e.g. Surat Plaza Hotel)") },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    shape = RoundedCornerShape(8.dp)
                                )

                                OutlinedTextField(
                                    value = bulkMachineCount,
                                    onValueChange = { bulkMachineCount = it },
                                    label = { Text("Labor Assets (e.g. 15 AC units, 40 points)") },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    shape = RoundedCornerShape(8.dp)
                                )

                                Button(
                                    onClick = {
                                        if (enterpriseName.isNotEmpty()) {
                                            enterpriseSuccess = true
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Submit Enterprise Maintenance RFQ")
                                }

                                if (enterpriseSuccess) {
                                    Text(
                                        "RFQ received! A corporate account manager has been dispatched to $enterpriseName. SLA coverage active.",
                                        color = Color(0xFF2E7D32),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // TAB 4: HYPERLOCAL & FUTURE AI TOOLS
                4 -> {
                    // Hyperlocal Emergency Services & Ward details
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Hyperlocal Ward Emergency Services", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Access municipal crisis responders and power grid representatives in your ward immediately.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("Municipal Water Helpline", fontSize = 12.sp)
                                        Text("0261-224466 (Surat)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 12.sp)
                                    }
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("Dakshin Gujarat Electricity Co.", fontSize = 12.sp)
                                        Text("1800-233-3003", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 12.sp)
                                    }
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("Society Sanitation Ward 12", fontSize = 12.sp)
                                        Text("+91 99888 77665", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }

                    // Future AI Diagnostics Fault Detection
                    item {
                        var selectedFaultType by remember { mutableStateOf("Burned switchboard") }
                        var isAnalyzing by remember { mutableStateOf(false) }
                        var aiDiagnosticReport by remember { mutableStateOf("") }

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Default.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                        Text("AI Photo Fault Diagnostics", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    }
                                    Surface(color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(4.dp)) {
                                        Text(
                                            "Gemini Engine",
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Text("Upload a photo of the electrical/plumbing defect, and the Gemini 3.5 engine auto-calculates diagnostics, materials, and price quotations.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Text("Select simulated defect image to analyze:", fontSize = 12.sp, fontWeight = FontWeight.Bold)

                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    listOf("Burned switchboard", "Leaking sink pipe", "Wall water dampness").forEach { defect ->
                                        FilterChip(
                                            selected = selectedFaultType == defect,
                                            onClick = { selectedFaultType = defect },
                                            label = { Text(defect, fontSize = 11.sp) }
                                        )
                                    }
                                }

                                if (!isAnalyzing) {
                                    Button(
                                        onClick = {
                                            isAnalyzing = true
                                            aiDiagnosticReport = ""
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text("Run AI Diagnostic Analyzer")
                                    }
                                } else {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                                        CircularProgressIndicator()
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text("Gemini AI analyzing pixel contours & material rates...", fontSize = 11.sp)
                                    }

                                    LaunchedEffect(Unit) {
                                        kotlinx.coroutines.delay(2500)
                                        isAnalyzing = false
                                        aiDiagnosticReport = when (selectedFaultType) {
                                            "Burned switchboard" -> """
                                                🔍 DIAGNOSTIC REPORT: Burned terminal contacts on 16A modular socket. High overload.
                                                🛠️ REQUIRED MATERIALS:
                                                - 1x Modular switch socket board (₹150)
                                                - 2 meters fire-retardant wiring (₹80)
                                                ⏳ ESTIMATED DURATION: 30 minutes
                                                🧾 LABOUR QUOTATION: ₹250
                                                💰 TOTAL GST INVOICE ESTIMATE: ₹566.40 (incl. 18% GST)
                                            """.trimIndent()
                                            "Leaking sink pipe" -> """
                                                🔍 DIAGNOSTIC REPORT: Ruptured PVC thread coupling on bathroom/kitchen sink outlet.
                                                🛠️ REQUIRED MATERIALS:
                                                - 1x Flexible water drain hose 1.5m (₹120)
                                                - Thread seal PTFE tape (₹30)
                                                ⏳ ESTIMATED DURATION: 20 minutes
                                                🧾 LABOUR QUOTATION: ₹180
                                                💰 TOTAL GST INVOICE ESTIMATE: ₹389.40 (incl. 18% GST)
                                            """.trimIndent()
                                            else -> """
                                                🔍 DIAGNOSTIC REPORT: Secondary water seepage dampness caused by hairline crack in main wall piping.
                                                🛠️ REQUIRED MATERIALS:
                                                - Leak repair polymer compound (₹450)
                                                - Wall sealer compound (₹200)
                                                ⏳ ESTIMATED DURATION: 1.5 Hours
                                                🧾 LABOUR QUOTATION: ₹650
                                                💰 TOTAL GST INVOICE ESTIMATE: ₹1,534.00 (incl. 18% GST)
                                            """.trimIndent()
                                        }
                                    }
                                }

                                if (aiDiagnosticReport.isNotEmpty()) {
                                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text(aiDiagnosticReport, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSecondaryContainer)

                                            Button(
                                                onClick = {
                                                    // Convert to a live booking
                                                    val partsCost = when (selectedFaultType) {
                                                        "Burned switchboard" -> 230.0
                                                        "Leaking sink pipe" -> 150.0
                                                        else -> 650.0
                                                    }
                                                    val labor = when (selectedFaultType) {
                                                        "Burned switchboard" -> 250.0
                                                        "Leaking sink pipe" -> 180.0
                                                        else -> 650.0
                                                    }
                                                    viewModel.purchaseLead(100.0, "AI diagnostic cost estimation lead commission")
                                                    android.widget.Toast.makeText(context, "AI Instant Booking created securely!", android.widget.Toast.LENGTH_LONG).show()
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                            ) {
                                                Text("Confirm & Book AI-Guaranteed Quote")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Revenue streams simulator
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Platform Revenue Business Engine", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("Track dynamic commission structures, material cuts, and AMC subscription earnings registered inside the local SQLite database.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = {
                                            viewModel.purchaseLead(149.0, "Premium Partner Monthly subscription membership")
                                        },
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text("Premium Sub (₹149)", fontSize = 10.sp, color = Color.Black, fontWeight = FontWeight.Black)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.purchaseLead(45.0, "Escrow booking payment commission (5%)")
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text("5% Book Cut (₹45)", fontSize = 10.sp)
                                    }

                                    Button(
                                        onClick = {
                                            viewModel.purchaseLead(120.0, "Wholesale material sales commission (12%)")
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text("Material Cut (₹120)", fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

