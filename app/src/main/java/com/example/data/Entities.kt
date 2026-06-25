package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "service_providers")
data class ServiceProvider(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String, // Electrician, Plumber, AC Repair, Hair Salon, Carpenter, Painter, CCTV Technician, Home Cleaning
    val city: String, // Surat, Ahmedabad, Vadodara
    val rating: Float,
    val reviewCount: Int,
    val pricingPerHour: Double,
    val phoneNumber: String,
    val experienceYears: Int,
    val isPremiumMember: Boolean = false,
    val isFeatured: Boolean = false,
    val aboutText: String,
    val avatarUrl: String = ""
) : Serializable

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val providerId: Int,
    val providerName: String,
    val providerCategory: String,
    val customerName: String,
    val customerPhone: String,
    val bookingDate: String,
    val bookingTime: String,
    val address: String,
    val city: String,
    val estimatedCost: Double,
    val status: String, // "PENDING", "ACCEPTED", "ON_THE_WAY", "COMPLETED", "CANCELLED"
    val paymentStatus: String, // "PENDING", "PAID"
    val paymentMethod: String, // "UPI", "CARD", "CASH"
    val userRating: Float = 0f,
    val userReviewText: String = "",
    val quoteDetails: String = "" // Generated auto-quotation details
) : Serializable

@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val chatSessionId: String, // "AI_CHAT_ASSISTANT" or "CHAT_PROVIDER_${providerId}"
    val sender: String, // "CUSTOMER", "PROVIDER", "AI"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable

@Entity(tableName = "revenue_transactions")
data class RevenueTransaction(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val type: String, // "COMMISSION", "PREMIUM_MEMBERSHIP", "FEATURED_AD", "LEAD_PURCHASE"
    val amount: Double,
    val description: String,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable
