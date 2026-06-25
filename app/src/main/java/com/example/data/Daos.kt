package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ServiceProviderDao {
    @Query("SELECT * FROM service_providers")
    fun getAllProviders(): Flow<List<ServiceProvider>>

    @Query("SELECT * FROM service_providers WHERE city = :city")
    fun getProvidersByCity(city: String): Flow<List<ServiceProvider>>

    @Query("SELECT * FROM service_providers WHERE category = :category AND city = :city")
    fun getProvidersByCategoryAndCity(category: String, city: String): Flow<List<ServiceProvider>>

    @Query("SELECT * FROM service_providers WHERE id = :id")
    suspend fun getProviderById(id: Int): ServiceProvider?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProvider(provider: ServiceProvider)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProviders(providers: List<ServiceProvider>)

    @Update
    suspend fun updateProvider(provider: ServiceProvider)
}

@Dao
interface BookingDao {
    @Query("SELECT * FROM bookings ORDER BY id DESC")
    fun getAllBookings(): Flow<List<Booking>>

    @Query("SELECT * FROM bookings WHERE id = :id")
    fun getBookingById(id: Int): Flow<Booking?>

    @Query("SELECT * FROM bookings WHERE providerId = :providerId ORDER BY id DESC")
    fun getBookingsByProvider(providerId: Int): Flow<List<Booking>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: Booking): Long

    @Update
    suspend fun updateBooking(booking: Booking)
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_messages WHERE chatSessionId = :chatSessionId ORDER BY timestamp ASC")
    fun getChatMessages(chatSessionId: String): Flow<List<ChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessage)

    @Query("DELETE FROM chat_messages WHERE chatSessionId = :chatSessionId")
    suspend fun clearChat(chatSessionId: String)
}

@Dao
interface RevenueTransactionDao {
    @Query("SELECT * FROM revenue_transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<RevenueTransaction>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: RevenueTransaction)
}
