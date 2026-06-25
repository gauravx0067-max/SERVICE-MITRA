package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

// Custom navigation/screen state representation
sealed class Screen {
    object Login : Screen()
    object CustomerDashboard : Screen()
    data class ProviderDetail(val providerId: Int) : Screen()
    data class BookingScreen(val providerId: Int) : Screen()
    data class LiveTracking(val bookingId: Int) : Screen()
    data class ChatProvider(val providerId: Int, val bookingId: Int) : Screen()
    object ProviderHub : Screen()
    object AiHub : Screen()
    object RevenueDashboard : Screen()
    object InnovationsHub : Screen()
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application, viewModelScope)
    private val repository = Repository(
        database.serviceProviderDao(),
        database.bookingDao(),
        database.chatDao(),
        database.revenueTransactionDao()
    )

    // User Role Selection ("None", "Customer", "Provider")
    val userRole = MutableStateFlow("None")

    // Current screen navigation stack
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Login)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _screenHistory = mutableListOf<Screen>()

    fun navigateTo(screen: Screen) {
        _screenHistory.add(_currentScreen.value)
        _currentScreen.value = screen
    }

    fun navigateBack() {
        if (_screenHistory.isNotEmpty()) {
            val prev = _screenHistory.removeAt(_screenHistory.size - 1)
            // If going back takes us back to Login when we are already in dashboard, ignore
            if (prev is Screen.Login && (currentScreen.value is Screen.CustomerDashboard || currentScreen.value is Screen.ProviderHub)) {
                return
            }
            _currentScreen.value = prev
        } else {
            if (userRole.value == "Customer") {
                _currentScreen.value = Screen.CustomerDashboard
            } else if (userRole.value == "Provider") {
                _currentScreen.value = Screen.ProviderHub
            } else {
                _currentScreen.value = Screen.Login
            }
        }
    }

    fun logout() {
        _screenHistory.clear()
        userRole.value = "None"
        _currentScreen.value = Screen.Login
    }

    // Customer Mode States
    val indianCities = listOf(
        "Surat", "Ahmedabad", "Vadodara", "Mumbai", "Delhi", "Bengaluru", 
        "Hyderabad", "Chennai", "Kolkata", "Pune", "Jaipur", "Lucknow", 
        "Kanpur", "Nagpur", "Indore", "Thane", "Bhopal", "Visakhapatnam", 
        "Patna", "Ghaziabad", "Ludhiana", "Agra", "Nashik", "Faridabad", 
        "Meerut", "Rajkot", "Varanasi", "Srinagar", "Amritsar", "Navi Mumbai", 
        "Prayagraj", "Ranchi", "Jabalpur", "Gwalior", "Coimbatore", "Vijayawada", 
        "Jodhpur", "Madurai", "Raipur", "Kota", "Guwahati", "Chandigarh", 
        "Dehradun", "Mysuru", "Jammu", "Udaipur", "Kochi", "Thiruvananthapuram", 
        "Panaji", "Noida", "Gurugram"
    ).sorted()

    val selectedLanguage = MutableStateFlow("EN")
    val favoriteProviderIds = MutableStateFlow<Set<Int>>(emptySet())
    val showFavoritesOnly = MutableStateFlow(false)

    val selectedCity = MutableStateFlow("Surat")
    val selectedCategory = MutableStateFlow("All")
    val searchQuery = MutableStateFlow("")

    val allProviders: StateFlow<List<ServiceProvider>> = repository.getAllProviders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredProviders = combine(
        allProviders,
        selectedCity,
        selectedCategory,
        searchQuery
    ) { providers, city, category, query ->
        providers.filter { provider ->
            provider.city.equals(city, ignoreCase = true) &&
            (category == "All" || provider.category.equals(category, ignoreCase = true)) &&
            (query.isEmpty() || provider.name.contains(query, ignoreCase = true) || provider.category.contains(query, ignoreCase = true))
        }
    }.combine(combine(favoriteProviderIds, showFavoritesOnly) { favs, only -> favs to only }) { filtered, (favs, only) ->
        if (only) {
            filtered.filter { favs.contains(it.id) }
        } else {
            filtered
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleFavorite(providerId: Int) {
        val current = favoriteProviderIds.value
        if (current.contains(providerId)) {
            favoriteProviderIds.value = current - providerId
        } else {
            favoriteProviderIds.value = current + providerId
        }
    }

    val allBookings: StateFlow<List<Booking>> = repository.allBookings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allTransactions: StateFlow<List<RevenueTransaction>> = repository.allTransactions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Chat States
    fun chatMessages(sessionId: String): Flow<List<ChatMessage>> = repository.getChatMessages(sessionId)

    // AI Feature States
    val aiCostEstimate = MutableStateFlow<String?>(null)
    val aiCostLoading = MutableStateFlow(false)

    val aiChatbotHistory = repository.getChatMessages("AI_CHAT_ASSISTANT")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val aiChatbotLoading = MutableStateFlow(false)

    val voiceBookingResult = MutableStateFlow<VoiceBookingParseResult?>(null)
    val voiceBookingLoading = MutableStateFlow(false)

    val autoQuotationState = MutableStateFlow<String?>(null)
    val autoQuotationLoading = MutableStateFlow(false)

    // Provider States
    val activeProviderId = MutableStateFlow(1) // Simulate logged-in provider (Rahul Sharma)
    val activeProvider = activeProviderId.flatMapLatest { id ->
        flow {
            emit(repository.getProviderById(id))
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val providerBookings = activeProviderId.flatMapLatest { id ->
        repository.getBookingsByProvider(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Simulated Provider Notifications
    private val _jobNotifications = MutableStateFlow<List<Booking>>(emptyList())
    val jobNotifications = _jobNotifications.asStateFlow()

    // Key warning trigger if custom API key is present
    val isApiKeyPresent = com.example.BuildConfig.GEMINI_API_KEY.isNotEmpty() && com.example.BuildConfig.GEMINI_API_KEY != "MY_GEMINI_API_KEY"

    // Booking Creation
    fun createBooking(
        provider: ServiceProvider,
        date: String,
        time: String,
        address: String,
        customerName: String,
        customerPhone: String,
        paymentMethod: String,
        estimatedCost: Double
    ) {
        viewModelScope.launch {
            val booking = Booking(
                providerId = provider.id,
                providerName = provider.name,
                providerCategory = provider.category,
                customerName = customerName,
                customerPhone = customerPhone,
                bookingDate = date,
                bookingTime = time,
                address = address,
                city = selectedCity.value,
                estimatedCost = estimatedCost,
                status = "PENDING",
                paymentStatus = if (paymentMethod == "CASH") "PENDING" else "PAID",
                paymentMethod = paymentMethod
            )
            val bookingId = repository.insertBooking(booking)
            
            // Also notify the active provider if they are the one booked
            if (provider.id == activeProviderId.value) {
                val createdBooking = booking.copy(id = bookingId.toInt())
                _jobNotifications.value = _jobNotifications.value + createdBooking
            }

            // Record transaction commission (10% standard platform commission of the estimated cost)
            val commissionAmount = estimatedCost * 0.10
            repository.insertTransaction(
                RevenueTransaction(
                    type = "COMMISSION",
                    amount = commissionAmount,
                    description = "10% Platform Commission from booking #${bookingId} (${provider.category})"
                )
            )

            // Auto navigate to the live tracking of this booking
            navigateTo(Screen.LiveTracking(bookingId.toInt()))
        }
    }

    fun updateBookingStatus(booking: Booking, newStatus: String) {
        viewModelScope.launch {
            val updated = booking.copy(status = newStatus)
            repository.updateBooking(updated)
            
            // Also update job notifications on status change
            _jobNotifications.value = _jobNotifications.value.map {
                if (it.id == booking.id) updated else it
            }
        }
    }

    fun addRatingAndReview(booking: Booking, rating: Float, review: String) {
        viewModelScope.launch {
            val updated = booking.copy(userRating = rating, userReviewText = review)
            repository.updateBooking(updated)

            // Update service provider's overall rating
            repository.getProviderById(booking.providerId)?.let { provider ->
                val newReviewCount = provider.reviewCount + 1
                val newRating = ((provider.rating * provider.reviewCount) + rating) / newReviewCount
                repository.updateProvider(
                    provider.copy(
                        rating = String.format("%.1f", newRating).toFloat(),
                        reviewCount = newReviewCount
                    )
                )
            }
        }
    }

    // Service Provider Profile Creation/Edit
    fun saveProviderProfile(
        id: Int,
        name: String,
        category: String,
        city: String,
        pricing: Double,
        phone: String,
        experience: Int,
        about: String
    ) {
        viewModelScope.launch {
            val existing = repository.getProviderById(id)
            if (existing != null) {
                repository.updateProvider(
                    existing.copy(
                        name = name,
                        category = category,
                        city = city,
                        pricingPerHour = pricing,
                        phoneNumber = phone,
                        experienceYears = experience,
                        aboutText = about
                    )
                )
            } else {
                repository.insertProvider(
                    ServiceProvider(
                        name = name,
                        category = category,
                        city = city,
                        rating = 5.0f,
                        reviewCount = 0,
                        pricingPerHour = pricing,
                        phoneNumber = phone,
                        experienceYears = experience,
                        aboutText = about
                    )
                )
            }
        }
    }

    // Purchase Premium Membership
    fun purchasePremiumMembership() {
        viewModelScope.launch {
            val id = activeProviderId.value
            repository.getProviderById(id)?.let { provider ->
                repository.updateProvider(provider.copy(isPremiumMember = true))
                repository.insertTransaction(
                    RevenueTransaction(
                        type = "PREMIUM_MEMBERSHIP",
                        amount = 499.0,
                        description = "Monthly Gold Premium purchased by ${provider.name}"
                    )
                )
            }
        }
    }

    // Purchase Featured Listing Ad
    fun purchaseFeaturedAd() {
        viewModelScope.launch {
            val id = activeProviderId.value
            repository.getProviderById(id)?.let { provider ->
                repository.updateProvider(provider.copy(isFeatured = true))
                repository.insertTransaction(
                    RevenueTransaction(
                        type = "FEATURED_AD",
                        amount = 250.0,
                        description = "3-Day Featured Listing Ad purchased by ${provider.name}"
                    )
                )
            }
        }
    }

    // Purchase Lead
    fun purchaseLead(leadCost: Double, leadDescription: String) {
        viewModelScope.launch {
            repository.insertTransaction(
                RevenueTransaction(
                    type = "LEAD_PURCHASE",
                    amount = leadCost,
                    description = "Lead Purchased: $leadDescription"
                )
            )
        }
    }

    // Chat Actions
    fun sendMessage(sessionId: String, text: String, sender: String) {
        viewModelScope.launch {
            repository.insertMessage(
                ChatMessage(
                    chatSessionId = sessionId,
                    sender = sender,
                    text = text
                )
            )
        }
    }

    // AI Cost Estimation Flow
    fun getAiCostEstimation(category: String, issue: String, rate: Double) {
        viewModelScope.launch {
            aiCostLoading.value = true
            aiCostEstimate.value = null

            val apiKey = com.example.BuildConfig.GEMINI_API_KEY
            if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
                // Heuristic Fallback
                withContext(Dispatchers.IO) {
                    kotlinx.coroutines.delay(1000)
                    val baseHours = if (issue.length > 20) 3 else 1
                    val estimateLabour = rate * baseHours
                    val estimateMaterial = if (category == "AC Repair" || category == "Plumber") 450.0 else 150.0
                    val total = estimateLabour + estimateMaterial
                    aiCostEstimate.value = """
                        ### Heuristic Estimate (No Live API Key)
                        - **Estimated Time:** $baseHours Hours
                        - **Labor Charge (₹$rate/hr):** ₹$estimateLabour
                        - **Standard Material Estimate:** ₹$estimateMaterial
                        - **Estimated Total Range:** ₹${total - 50} - ₹${total + 150}
                        
                        *Note: Add a GEMINI_API_KEY in the Secrets panel for live, dynamic AI calculations!*
                    """.trimIndent()
                }
                aiCostLoading.value = false
                return@launch
            }

            try {
                val prompt = "Estimate the home service repair cost in Rupees (INR). Service Category: $category. User Issue Description: \"$issue\". Service Provider Base hourly rate: ₹$rate/hr. Break down the hours needed, standard materials cost, and total range. Keep it concise."
                val request = GeminiRequest(
                    contents = listOf(GeminiContent(parts = listOf(GeminiPart(text = prompt)))),
                    generationConfig = GeminiGenerationConfig(temperature = 0.5f)
                )
                val response = GeminiClient.api.generateContent(apiKey, request)
                aiCostEstimate.value = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    ?: "Unable to calculate cost estimate. Please try again."
            } catch (e: Exception) {
                aiCostEstimate.value = "Error calling Gemini API: ${e.message}\nShowing dynamic backup: Estimated repair range ₹${rate * 2} - ₹${rate * 4}."
            } finally {
                aiCostLoading.value = false
            }
        }
    }

    // AI Chatbot Support Flow
    fun sendAiChatbotMessage(text: String) {
        viewModelScope.launch {
            if (text.isBlank()) return@launch
            
            // 1. Add Customer Message to DB
            sendMessage("AI_CHAT_ASSISTANT", text, "CUSTOMER")
            aiChatbotLoading.value = true

            val apiKey = com.example.BuildConfig.GEMINI_API_KEY
            if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
                // Simulation/Heuristic chatbot
                withContext(Dispatchers.IO) {
                    kotlinx.coroutines.delay(1200)
                    val matchedCity = indianCities.firstOrNull { text.contains(it, ignoreCase = true) }
                    val reply = when {
                        text.contains("hello", true) || text.contains("hi", true) || text.contains("kem cho", true) -> 
                            "Namaste! I am Mitra, your Service Mitra support assistant. How can I assist you with plumber, electrician, AC repair, or carpentry services today?"
                        text.contains("price", true) || text.contains("rate", true) || text.contains("commission", true) -> 
                            "Service Mitra charges a simple 5-15% commission per booking from providers. For customers, booking is completely free! We also offer monthly Premium Gold listings for providers at ₹499."
                        text.contains("city", true) || matchedCity != null ->
                            "We connect customers and expert providers across all major cities of India, including ${matchedCity ?: "Surat, Mumbai, Delhi, Ahmedabad, Vadodara, Bengaluru, Pune"}. Which city are you looking for services in?"
                        text.contains("leak", true) || text.contains("water", true) || text.contains("plumber", true) ->
                            "For leaks and clogging, you can hire one of our expert plumbers. Just browse our Plumber section, compare ratings, and book instantly with live status tracking!"
                        else -> "Thanks for reaching out! You can hire expert technicians, book AC servicing, salons, and carpenters in Surat, Mumbai, Delhi, Ahmedabad, Vadodara, and all major cities of India. To experience live AI dialogs, configure a real GEMINI_API_KEY in the Secrets panel."
                    }
                    sendMessage("AI_CHAT_ASSISTANT", reply, "AI")
                }
                aiChatbotLoading.value = false
                return@launch
            }

            try {
                // Fetch recent chat history to maintain context
                val history = aiChatbotHistory.value.takeLast(10)
                val contentsList = history.map {
                    GeminiContent(parts = listOf(GeminiPart(text = "${it.sender}: ${it.text}")))
                } + GeminiContent(parts = listOf(GeminiPart(text = "CUSTOMER: $text")))

                val sysInstruction = GeminiContent(parts = listOf(GeminiPart(text = """
                    You are Mitra, the polite, supportive, and clever AI Assistant for Service Mitra, a home services app operating across all major cities of India (including Surat, Mumbai, Delhi, Ahmedabad, Vadodara, Bengaluru, Chennai, Pune, and more).
                    You connect customers with Electricians, Plumbers, AC Repair, Hair Salon, Carpenter, Painter, CCTV, Home Cleaning, Pest Control, Gardening, Appliance Repair, Packers & Movers, Physiotherapy, and Home Tutors.
                    Answer questions simply and elegantly, using Hindi, English, or local phrases where natural to make users feel at home.
                    Keep responses under 3 paragraphs.
                """.trimIndent())))

                val request = GeminiRequest(
                    contents = contentsList,
                    systemInstruction = sysInstruction,
                    generationConfig = GeminiGenerationConfig(temperature = 0.7f)
                )

                val response = GeminiClient.api.generateContent(apiKey, request)
                val replyText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    ?: "Sorry, I couldn't understand that. How else can I help you today?"
                
                sendMessage("AI_CHAT_ASSISTANT", replyText, "AI")
            } catch (e: Exception) {
                sendMessage("AI_CHAT_ASSISTANT", "Error connecting to AI assistant: ${e.message}", "AI")
            } finally {
                aiChatbotLoading.value = false
            }
        }
    }

    // AI Voice Booking Flow (Gujarat / Hindi localized)
    fun parseVoiceBookingCommand(voiceCommand: String) {
        viewModelScope.launch {
            voiceBookingLoading.value = true
            voiceBookingResult.value = null

            val apiKey = com.example.BuildConfig.GEMINI_API_KEY
            if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
                // Local intelligent parse simulation
                withContext(Dispatchers.IO) {
                    kotlinx.coroutines.delay(1000)
                    val cmd = voiceCommand.lowercase()
                    val category = when {
                        cmd.contains("pest") || cmd.contains("insect") || cmd.contains("bugs") || cmd.contains("cockroach") -> "Pest Control"
                        cmd.contains("garden") || cmd.contains("plant") || cmd.contains("mali") || cmd.contains("grass") -> "Gardening"
                        cmd.contains("fridge") || cmd.contains("washing") || cmd.contains("microwave") || cmd.contains("appliance") || cmd.contains("machine") -> "Appliance Repair"
                        cmd.contains("packers") || cmd.contains("movers") || cmd.contains("shifting") || cmd.contains("luggage") -> "Packers & Movers"
                        cmd.contains("physio") || cmd.contains("therapy") || cmd.contains("massage") || cmd.contains("exercise") -> "Physiotherapy"
                        cmd.contains("tutor") || cmd.contains("teacher") || cmd.contains("class") || cmd.contains("padhana") -> "Home Tutor"
                        cmd.contains("electrician") || cmd.contains("light") || cmd.contains("bijli") || cmd.contains("fan") -> "Electrician"
                        cmd.contains("plumber") || cmd.contains("nal") || cmd.contains("tap") || cmd.contains("pipe") -> "Plumber"
                        cmd.contains("ac") || cmd.contains("cooling") -> "AC Repair"
                        cmd.contains("salon") || cmd.contains("hair") || cmd.contains("cutting") || cmd.contains("makeup") -> "Hair Salon"
                        cmd.contains("carpenter") || cmd.contains("wood") || cmd.contains("furniture") -> "Carpenter"
                        cmd.contains("painter") || cmd.contains("color") -> "Painter"
                        cmd.contains("cctv") || cmd.contains("camera") -> "CCTV Technician"
                        cmd.contains("cleaning") || cmd.contains("safai") || cmd.contains("kachra") -> "Home Cleaning"
                        else -> "Electrician"
                    }
                    val city = indianCities.firstOrNull { cmd.contains(it.lowercase()) } ?: selectedCity.value
                    voiceBookingResult.value = VoiceBookingParseResult(
                        category = category,
                        city = city,
                        date = "2026-06-26",
                        time = "10:00 AM",
                        description = "Simulated booking: $voiceCommand",
                        rawResult = "Heuristics match successfully!"
                    )
                }
                voiceBookingLoading.value = false
                return@launch
            }

            try {
                val systemPrompt = """
                    You are a voice commands parser for Service Mitra home services app.
                    The user speaks in Gujarati, Hindi, or English. Your job is to extract:
                    1. category (Must be exactly one of: 'Electrician', 'Plumber', 'AC Repair', 'Hair Salon', 'Carpenter', 'Painter', 'CCTV Technician', 'Home Cleaning', 'Pest Control', 'Gardening', 'Appliance Repair', 'Packers & Movers', 'Physiotherapy', 'Home Tutor'. If not specified, default to null).
                    2. city (Can be any major Indian city, such as Surat, Mumbai, Delhi, Ahmedabad, Vadodara, Bengaluru, Chennai, Pune, etc. If not specified, default to null).
                    3. date (Extracted date format YYYY-MM-DD or null).
                    4. time (Extracted time e.g., '10:00 AM' or null).
                    5. description (A concise single-sentence summary of what's needed).

                    Respond ONLY with a valid, clean JSON object with keys: category, city, date, time, description. No markdown code block syntax.
                """.trimIndent()

                val request = GeminiRequest(
                    contents = listOf(GeminiContent(parts = listOf(GeminiPart(text = "Parse this voice command: \"$voiceCommand\"")))),
                    systemInstruction = GeminiContent(parts = listOf(GeminiPart(text = systemPrompt))),
                    generationConfig = GeminiGenerationConfig(temperature = 0.1f, responseMimeType = "application/json")
                )

                val response = GeminiClient.api.generateContent(apiKey, request)
                val jsonString = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: "{}"
                
                // Parse response JSON safely
                val json = JSONObject(jsonString)
                voiceBookingResult.value = VoiceBookingParseResult(
                    category = if (json.isNull("category")) null else json.getString("category"),
                    city = if (json.isNull("city")) null else json.getString("city"),
                    date = if (json.isNull("date")) null else json.getString("date"),
                    time = if (json.isNull("time")) null else json.getString("time"),
                    description = if (json.isNull("description")) "Voice Command booking request" else json.getString("description"),
                    rawResult = jsonString
                )
            } catch (e: Exception) {
                voiceBookingResult.value = VoiceBookingParseResult(
                    category = "Electrician",
                    city = selectedCity.value,
                    date = "2026-06-26",
                    time = "11:00 AM",
                    description = "Error parsing voice: ${e.message}. Manual correction available.",
                    rawResult = "Fallback execution due to error"
                )
            } finally {
                voiceBookingLoading.value = false
            }
        }
    }

    // AI Auto Quotation Flow
    fun getAutoQuotation(booking: Booking) {
        viewModelScope.launch {
            autoQuotationLoading.value = true
            autoQuotationState.value = null

            val apiKey = com.example.BuildConfig.GEMINI_API_KEY
            if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
                withContext(Dispatchers.IO) {
                    kotlinx.coroutines.delay(1000)
                    val baseCost = booking.estimatedCost
                    val labourCost = baseCost * 0.70
                    val materialCost = baseCost * 0.20
                    val gst = baseCost * 0.18
                    val platformFee = baseCost * 0.10
                    val grandTotal = baseCost + gst + platformFee

                    autoQuotationState.value = """
                        ======================================
                                  SERVICE MITRA INVOICE
                        ======================================
                        Booking ID: #${booking.id}
                        Service: ${booking.providerCategory}
                        Provider: ${booking.providerName}
                        Customer: ${booking.customerName}
                        Date & Time: ${booking.bookingDate} @ ${booking.bookingTime}
                        --------------------------------------
                        ITEM DESCRIPTION               PRICE
                        --------------------------------------
                        Labor Charge (Estimated)      ₹${String.format("%.2f", labourCost)}
                        Basic Material/Consumables     ₹${String.format("%.2f", materialCost)}
                        Service Mitra Platform Fee (10%) ₹${String.format("%.2f", platformFee)}
                        CGST + SGST (18%)              ₹${String.format("%.2f", gst)}
                        --------------------------------------
                        GRAND TOTAL                   ₹${String.format("%.2f", grandTotal)}
                        ======================================
                        Thank you for using Service Mitra!
                        *Configure GEMINI_API_KEY for customizable AI quotation templates.*
                    """.trimIndent()
                }
                autoQuotationLoading.value = false
                return@launch
            }

            try {
                val prompt = """
                    Generate a beautiful text-based receipt/invoice quote for the following booking:
                    Booking ID: #${booking.id}
                    Category: ${booking.providerCategory}
                    Provider: ${booking.providerName}
                    Customer: ${booking.customerName}
                    City: ${booking.city}
                    Estimated Base Cost: ₹${booking.estimatedCost}

                    Break it down beautifully using text dividers and line items. Include:
                    1. Base Labor Cost (70% of base)
                    2. Supplies/Consumables (20% of base)
                    3. Service Mitra Booking Fee (10% of base)
                    4. GST (18% on sum)
                    5. Final Total

                    Keep it structured and professional.
                """.trimIndent()

                val request = GeminiRequest(
                    contents = listOf(GeminiContent(parts = listOf(GeminiPart(text = prompt)))),
                    generationConfig = GeminiGenerationConfig(temperature = 0.2f)
                )

                val response = GeminiClient.api.generateContent(apiKey, request)
                autoQuotationState.value = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    ?: "Failed to generate invoice."
            } catch (e: Exception) {
                autoQuotationState.value = "Error generating invoice quotation: ${e.message}"
            } finally {
                autoQuotationLoading.value = false
            }
        }
    }

    fun translate(key: String): String {
        val lang = selectedLanguage.value
        val dict = mapOf(
            "en" to mapOf(
                "title" to "Service Mitra",
                "tagline" to "India's Smart Local Services",
                "choose_role" to "Choose Your Role",
                "select_role_desc" to "Please select how you would like to use the app",
                "im_customer" to "I am a Customer",
                "customer_desc" to "Book plumbers, electricians, salons, and carpenters across all major cities of India.",
                "im_provider" to "I am a Service Provider",
                "provider_desc" to "Accept customer requests, manage local bookings, track commission, and increase your earnings.",
                "secure_footer" to "100% Safe, Secure & Swadeshi Local App",
                "popular_services" to "Popular Services",
                "view_all" to "VIEW ALL",
                "estimate_title" to "Estimate Repair Costs Instantly",
                "estimate_desc" to "Get accurate quotes using our smart AI analysis.",
                "open_estimator" to "Open AI Estimator",
                "explore_categories" to "Explore Categories",
                "favorites_only" to "Favorites Only",
                "no_cities" to "No cities found",
                "search_placeholder" to "Search for services...",
                "emergency_booking" to "EMERGENCY BOOKING (30 Min)",
                "emergency_active" to "Emergency Speed Booking Active!",
                "emergency_badge" to "30-min Immediate Arrival Guaranteed (+₹150)",
                "attach_photo" to "Attach Photo of Problem",
                "warranty_active" to "90-Day Free Warranty Active",
                "view_card" to "Digital Visiting Card",
                "share_card" to "Share Business Card",
                "escrow_title" to "Escrow Payment Active",
                "escrow_desc" to "Funds held securely in Service Mitra Escrow. Payment will release only after job completion approval.",
                "emi_option" to "EMI Option Available: ₹150/mo for 12 months",
                "gst_invoice" to "Download GST Invoice",
                "nearby_map" to "Nearby Service Partners Map",
                "rewards_title" to "Referrals & Loyalty Rewards",
                "referral_code" to "Share Code: MITRA100 (Get ₹100)",
                "loyalty_points" to "Your loyalty points: 250 pts",
                "partner_achievements" to "Partner Achievements & Badges",
                "admin_dashboard" to "Admin Command Center",
                "user_registration" to "Register as Service Partner",
                "dispute_resolution" to "Disputes & Support"
            ),
            "hi" to mapOf(
                "title" to "सर्विस मित्रा",
                "tagline" to "भारत की स्मार्ट स्थानीय सेवाएं",
                "choose_role" to "अपनी भूमिका चुनें",
                "select_role_desc" to "कृपया चुनें कि आप ऐप का उपयोग कैसे करना चाहते हैं",
                "im_customer" to "मैं एक ग्राहक हूँ",
                "customer_desc" to "भारत के सभी प्रमुख शहरों में प्लंबर, इलेक्ट्रीशियन, सैलून और बढ़ई बुक करें।",
                "im_provider" to "मैं एक सेवा प्रदाता हूँ",
                "provider_desc" to "ग्राहक अनुरोध स्वीकार करें, बुकिंग प्रबंधित करें, कमीशन ट्रैक करें और कमाई बढ़ाएं।",
                "secure_footer" to "100% सुरक्षित और स्वदेशी लोकल ऐप",
                "popular_services" to "लोकप्रिय सेवाएं",
                "view_all" to "सभी देखें",
                "estimate_title" to "मरम्मत लागत का तुरंत अनुमान लगाएं",
                "estimate_desc" to "स्मार्ट एआई विश्लेषण का उपयोग करके सटीक उद्धरण प्राप्त करें।",
                "open_estimator" to "एआई अनुमानक खोलें",
                "explore_categories" to "श्रेणियां खोजें",
                "favorites_only" to "केवल पसंदीदा",
                "no_cities" to "कोई शहर नहीं मिला",
                "search_placeholder" to "सेवाओं के लिए खोजें...",
                "emergency_booking" to "आपातकालीन बुकिंग (30 मिनट)",
                "emergency_active" to "आपातकालीन त्वरित बुकिंग सक्रिय!",
                "emergency_badge" to "30 मिनट के भीतर तुरंत आगमन की गारंटी (+₹150)",
                "attach_photo" to "समस्या का फोटो संलग्न करें",
                "warranty_active" to "90 दिनों की मुफ्त वारंटी सक्रिय",
                "view_card" to "डिजिटल विज़िटिंग कार्ड",
                "share_card" to "विज़िटिंग कार्ड साझा करें",
                "escrow_title" to "एस्क्रो भुगतान सक्रिय",
                "escrow_desc" to "पैसे सर्विस मित्रा एस्क्रो में सुरक्षित रखे गए हैं। कार्य पूरा होने पर ही जारी किए जाएंगे।",
                "emi_option" to "ईएमआई विकल्प उपलब्ध: ₹150/महीना (12 महीने)",
                "gst_invoice" to "जीएसटी चालान डाउनलोड करें",
                "nearby_map" to "आस-पास के सेवा भागीदार का नक्शा",
                "rewards_title" to "रेफरल और वफादारी पुरस्कार",
                "referral_code" to "कोड साझा करें: MITRA100 (₹100 प्राप्त करें)",
                "loyalty_points" to "आपके वफादारी अंक: 250 अंक",
                "partner_achievements" to "भागीदार उपलब्धियां और बैज",
                "admin_dashboard" to "प्रशासक कमांड सेंटर",
                "user_registration" to "सेवा भागीदार के रूप में पंजीकरण करें",
                "dispute_resolution" to "विवाद और सहायता"
            ),
            "gu" to mapOf(
                "title" to "સર્વિસ મિત્ર",
                "tagline" to "ભારતની સ્માર્ટ સ્થાનિક સેવાઓ",
                "choose_role" to "તમારી ભૂમિકા પસંદ કરો",
                "select_role_desc" to "કૃપા કરીને પસંદ કરો કે તમે એપ્લિકેશનનો ઉપયોગ કેવી રીતે કરવા માંગો છો",
                "im_customer" to "હું ગ્રાહક છું",
                "customer_desc" to "ભારતના તમામ મુખ્ય શહેરોમાં પ્લ plumbersમ્બર્સ, ઇલેક્ટ્રિશિયન, સલૂન અને સુથાર બુક કરો.",
                "im_provider" to "હું સેવા પ્રદાતા છું",
                "provider_desc" to "ગ્રાહકની વિનંતીઓ સ્વીકારો, બુકિંગ મેનેજ કરો, કમિશન ટ્ર trackક કરો અને કમાણી વધારો.",
                "secure_footer" to "100% સુરક્ષિત અને સ્વદેશી લોકલ એપ",
                "popular_services" to "લોકપ્રિય સેવાઓ",
                "view_all" to "બધું જુઓ",
                "estimate_title" to "સમારકામ ખર્ચનો તુરંત અંદાજ મેળવો",
                "estimate_desc" to "અમારા સ્માર્ટ એઆઈ વિશ્લેષણનો ઉપયોગ કરીને સચોટ અંદાજ મેળવો.",
                "open_estimator" to "એઆઈ અંદાજક ખોલો",
                "explore_categories" to "શ્રેણીઓ શોધો",
                "favorites_only" to "ફક્ત મનપસંદ",
                "no_cities" to "કોઈ શહેર મળ્યું નથી",
                "search_placeholder" to "સેવાઓ શોધો...",
                "emergency_booking" to "ઇમરજન્સી બુકિંગ (30 મિનિટ)",
                "emergency_active" to "ઇમરજન્સી ક્વિક બુકિંગ સક્રિય!",
                "emergency_badge" to "30 મિનિટમાં તુરંત આગમન ગેરંટી (+₹150)",
                "attach_photo" to "સમસ્યાનો ફોટો અપલોડ કરો",
                "warranty_active" to "90 દિવસની મફત વોરંટી સક્રિય",
                "view_card" to "ડિજિટલ વિઝિટિંગ કાર્ડ",
                "share_card" to "બિઝનેસ કાર્ડ શેર કરો",
                "escrow_title" to "એસ્ક્રો ચુકવણી સક્રિય",
                "escrow_desc" to "પૈસા સર્વિસ મિત્ર એસ્ક્રોમાં સુરક્ષિત રાખવામાં આવ્યા છે. કામ પૂર્ણ થયા પછી જ મુક્ત કરવામાં આવશે.",
                "emi_option" to "EMI વિકલ્પ ઉપલબ્ધ: ₹150/મહિનો (12 મહિના)",
                "gst_invoice" to "GST ઇન્વોઇસ ડાઉનલોડ કરો",
                "nearby_map" to "નજીકના સેવા ભાગીદારોનો નકશો",
                "rewards_title" to "રેફરલ અને લોયલ્ટી પુરસ્કારો",
                "referral_code" to "કોડ શેર કરો: MITRA100 (₹100 મેળવો)",
                "loyalty_points" to "તમારા લોયલ્ટી પોઇન્ટ્સ: 250 પોઇન્ટ",
                "partner_achievements" to "ભાગીદારની સિદ્ધિઓ અને બેજ",
                "admin_dashboard" to "એડમિન કમાન્ડ સેન્ટર",
                "user_registration" to "સેવા ભાગીદાર તરીકે નોંધણી કરો",
                "dispute_resolution" to "વિવાદો અને સપોર્ટ"
            )
        )
        return dict[lang.lowercase()]?.get(key) ?: dict["en"]?.get(key) ?: key
    }
}

data class VoiceBookingParseResult(
    val category: String?,
    val city: String?,
    val date: String?,
    val time: String?,
    val description: String,
    val rawResult: String
)
