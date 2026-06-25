package com.example.data

import kotlinx.coroutines.flow.Flow

class Repository(
    private val serviceProviderDao: ServiceProviderDao,
    private val bookingDao: BookingDao,
    private val chatDao: ChatDao,
    private val revenueTransactionDao: RevenueTransactionDao
) {
    // Service Provider Flow/Functions
    fun getAllProviders(): Flow<List<ServiceProvider>> = serviceProviderDao.getAllProviders()
    fun getProvidersByCity(city: String): Flow<List<ServiceProvider>> = serviceProviderDao.getProvidersByCity(city)
    fun getProvidersByCategoryAndCity(category: String, city: String): Flow<List<ServiceProvider>> =
        serviceProviderDao.getProvidersByCategoryAndCity(category, city)
    suspend fun getProviderById(id: Int): ServiceProvider? = serviceProviderDao.getProviderById(id)
    suspend fun insertProvider(provider: ServiceProvider) = serviceProviderDao.insertProvider(provider)
    suspend fun updateProvider(provider: ServiceProvider) = serviceProviderDao.updateProvider(provider)

    // Booking Flow/Functions
    val allBookings: Flow<List<Booking>> = bookingDao.getAllBookings()
    fun getBookingById(id: Int): Flow<Booking?> = bookingDao.getBookingById(id)
    fun getBookingsByProvider(providerId: Int): Flow<List<Booking>> = bookingDao.getBookingsByProvider(providerId)
    suspend fun insertBooking(booking: Booking): Long = bookingDao.insertBooking(booking)
    suspend fun updateBooking(booking: Booking) = bookingDao.updateBooking(booking)

    // Chat Message Flow/Functions
    fun getChatMessages(chatSessionId: String): Flow<List<ChatMessage>> = chatDao.getChatMessages(chatSessionId)
    suspend fun insertMessage(message: ChatMessage) = chatDao.insertMessage(message)
    suspend fun clearChat(chatSessionId: String) = chatDao.clearChat(chatSessionId)

    // Revenue Transaction Flow/Functions
    val allTransactions: Flow<List<RevenueTransaction>> = revenueTransactionDao.getAllTransactions()
    suspend fun insertTransaction(transaction: RevenueTransaction) = revenueTransactionDao.insertTransaction(transaction)
}
