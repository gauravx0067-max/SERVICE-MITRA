package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        ServiceProvider::class,
        Booking::class,
        ChatMessage::class,
        RevenueTransaction::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun serviceProviderDao(): ServiceProviderDao
    abstract fun bookingDao(): BookingDao
    abstract fun chatDao(): ChatDao
    abstract fun revenueTransactionDao(): RevenueTransactionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "service_mitra_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(AppDatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateInitialData(database)
                }
            }
        }

        suspend fun populateInitialData(database: AppDatabase) {
            val providerDao = database.serviceProviderDao()
            val transactionDao = database.revenueTransactionDao()

            val initialProviders = listOf(
                ServiceProvider(
                    name = "Rahul Sharma",
                    category = "Electrician",
                    city = "Surat",
                    rating = 4.8f,
                    reviewCount = 124,
                    pricingPerHour = 250.0,
                    phoneNumber = "+919876543210",
                    experienceYears = 8,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Expert in residential wiring, short-circuits, appliance installation, and home lighting. Prompt and professional service in Surat."
                ),
                ServiceProvider(
                    name = "Amit Patel",
                    category = "Plumber",
                    city = "Ahmedabad",
                    rating = 4.6f,
                    reviewCount = 82,
                    pricingPerHour = 200.0,
                    phoneNumber = "+919876543211",
                    experienceYears = 5,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "Specialist in leakage detection, pipe fitting, drainage cleanup, and bathroom fittings. Available 24/7 in Ahmedabad."
                ),
                ServiceProvider(
                    name = "Sanjay Vyas",
                    category = "AC Repair",
                    city = "Vadodara",
                    rating = 4.9f,
                    reviewCount = 156,
                    pricingPerHour = 350.0,
                    phoneNumber = "+919876543212",
                    experienceYears = 10,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Certified HVAC specialist. AC servicing, gas refilling, compressor repair, and fresh installation. Guaranteed high-quality cooling repair."
                ),
                ServiceProvider(
                    name = "Priya Mehta",
                    category = "Hair Salon",
                    city = "Surat",
                    rating = 4.7f,
                    reviewCount = 95,
                    pricingPerHour = 400.0,
                    phoneNumber = "+919876543213",
                    experienceYears = 6,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Professional hair styling, makeup, facials, and grooming services. Modern treatments with hygiene-first approach at your home."
                ),
                ServiceProvider(
                    name = "Ramesh Suthar",
                    category = "Carpenter",
                    city = "Ahmedabad",
                    rating = 4.5f,
                    reviewCount = 64,
                    pricingPerHour = 280.0,
                    phoneNumber = "+919876543214",
                    experienceYears = 12,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Custom furniture making, door/window repair, modular kitchen setup, and lock installations. Precision work with premium finish."
                ),
                ServiceProvider(
                    name = "Rajesh Painter",
                    category = "Painter",
                    city = "Vadodara",
                    rating = 4.4f,
                    reviewCount = 42,
                    pricingPerHour = 180.0,
                    phoneNumber = "+919876543215",
                    experienceYears = 4,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Interior/exterior wall painting, wall putty, textures, and waterproof coating. Neat and clean painting with post-job cleanup."
                ),
                ServiceProvider(
                    name = "Jignesh Shah",
                    category = "CCTV Technician",
                    city = "Surat",
                    rating = 4.8f,
                    reviewCount = 78,
                    pricingPerHour = 300.0,
                    phoneNumber = "+919876543216",
                    experienceYears = 7,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Secure your home and business with CCTV installation, camera configuration, DVR setup, and network integration. Expert tech support."
                ),
                ServiceProvider(
                    name = "Swati Joshi",
                    category = "Home Cleaning",
                    city = "Ahmedabad",
                    rating = 4.9f,
                    reviewCount = 210,
                    pricingPerHour = 150.0,
                    phoneNumber = "+919876543217",
                    experienceYears = 9,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Deep home cleaning, kitchen scrubbing, bathroom sanitization, and sofa vacuuming. Eco-friendly cleaning products and high hygiene standard."
                ),
                ServiceProvider(
                    name = "Vikram Gohil",
                    category = "Electrician",
                    city = "Vadodara",
                    rating = 4.5f,
                    reviewCount = 50,
                    pricingPerHour = 220.0,
                    phoneNumber = "+919876543218",
                    experienceYears = 6,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "General electric repairs, switchboards, fan installations, and troubleshooting. Certified and safe electrician in Vadodara."
                ),
                ServiceProvider(
                    name = "Hardik Prajapati",
                    category = "Plumber",
                    city = "Surat",
                    rating = 4.7f,
                    reviewCount = 112,
                    pricingPerHour = 210.0,
                    phoneNumber = "+919876543219",
                    experienceYears = 8,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Pipes, taps, water tanks cleaning, motor installations, and all residential plumbing problems solved within hours. Surat local."
                ),
                ServiceProvider(
                    name = "Sneha Patel",
                    category = "Hair Salon",
                    city = "Ahmedabad",
                    rating = 4.8f,
                    reviewCount = 132,
                    pricingPerHour = 450.0,
                    phoneNumber = "+919876543220",
                    experienceYears = 7,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Bridal makeovers, spa therapies, modern haircuts, and beauty consulting. Experience premium salon services from comfort of your home."
                ),
                ServiceProvider(
                    name = "Vijay Vishwakarma",
                    category = "Carpenter",
                    city = "Surat",
                    rating = 4.8f,
                    reviewCount = 55,
                    pricingPerHour = 260.0,
                    phoneNumber = "+919876543221",
                    experienceYears = 9,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Experienced home furniture carpenter. Specialty in modular kitchens, wardrobes, and custom wood carving. Reliable and prompt service in Surat."
                ),
                ServiceProvider(
                    name = "Nilesh Mistri",
                    category = "Carpenter",
                    city = "Vadodara",
                    rating = 4.7f,
                    reviewCount = 44,
                    pricingPerHour = 270.0,
                    phoneNumber = "+919876543222",
                    experienceYears = 8,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "All kinds of furniture repairs, door lock installations, sofa repair, and drawer channel replacements. Highly accurate alignment and finishes."
                ),
                ServiceProvider(
                    name = "Bharat Chawda",
                    category = "Painter",
                    city = "Surat",
                    rating = 4.6f,
                    reviewCount = 38,
                    pricingPerHour = 190.0,
                    phoneNumber = "+919876543223",
                    experienceYears = 5,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Professional wall painters in Surat. Wall putty, primer, plastic paint, texture finishes, and waterproofing for homes and offices."
                ),
                ServiceProvider(
                    name = "Dinesh Rathod",
                    category = "Painter",
                    city = "Ahmedabad",
                    rating = 4.7f,
                    reviewCount = 49,
                    pricingPerHour = 200.0,
                    phoneNumber = "+919876543224",
                    experienceYears = 6,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "High-quality luxury home painting, stencil work, custom textures, and wooden polish services. Spotless execution with complete plastic masking."
                ),
                ServiceProvider(
                    name = "Mehul Desai",
                    category = "CCTV Technician",
                    city = "Ahmedabad",
                    rating = 4.8f,
                    reviewCount = 61,
                    pricingPerHour = 310.0,
                    phoneNumber = "+919876543225",
                    experienceYears = 7,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "CCTV camera setup, IP camera configuration, Wi-Fi smart camera installation, and smartphone remote view setup. Expert home security provider."
                ),
                ServiceProvider(
                    name = "Tushar Solanki",
                    category = "CCTV Technician",
                    city = "Vadodara",
                    rating = 4.9f,
                    reviewCount = 89,
                    pricingPerHour = 320.0,
                    phoneNumber = "+919876543226",
                    experienceYears = 8,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Top-tier surveillance setups. Smart home security integrations, DVR/NVR hard drive recovery, video intercoms, and biometric locks."
                ),
                ServiceProvider(
                    name = "Kiran Shah",
                    category = "Home Cleaning",
                    city = "Surat",
                    rating = 4.8f,
                    reviewCount = 118,
                    pricingPerHour = 160.0,
                    phoneNumber = "+919876543227",
                    experienceYears = 6,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Complete deep cleaning of flats, villas, and shops. High-pressure vacuum cleaners, sanitization services, glass cleaning, and eco-friendly liquids."
                ),
                ServiceProvider(
                    name = "Nisha Vaghela",
                    category = "Home Cleaning",
                    city = "Vadodara",
                    rating = 4.7f,
                    reviewCount = 92,
                    pricingPerHour = 150.0,
                    phoneNumber = "+919876543228",
                    experienceYears = 5,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Kitchen deep scrub, bathroom scale removal, balcony cleaning, and mattress vacuuming. Gentle on fabrics and surfaces, tough on grease."
                ),
                ServiceProvider(
                    name = "Ganesh Vyas",
                    category = "Pest Control",
                    city = "Surat",
                    rating = 4.8f,
                    reviewCount = 73,
                    pricingPerHour = 350.0,
                    phoneNumber = "+919876543229",
                    experienceYears = 7,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Safe and odorless herbal pest control for cockroaches, ants, bed bugs, and termites. Authorized operator using government-approved bio-chemicals."
                ),
                ServiceProvider(
                    name = "Deepak Patel",
                    category = "Pest Control",
                    city = "Ahmedabad",
                    rating = 4.9f,
                    reviewCount = 104,
                    pricingPerHour = 380.0,
                    phoneNumber = "+919876543230",
                    experienceYears = 9,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "Complete termite drilling treatment with 5-year warranty. Fogging, rodent catching, and general sanitization. Safe for pets and children."
                ),
                ServiceProvider(
                    name = "Vijay Shinde",
                    category = "Pest Control",
                    city = "Vadodara",
                    rating = 4.7f,
                    reviewCount = 52,
                    pricingPerHour = 340.0,
                    phoneNumber = "+919876543231",
                    experienceYears = 5,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Residential cockroach gel treatment, mosquito breeding prevention, and wood borer treatment. Super fast and odorless service."
                ),
                ServiceProvider(
                    name = "Hari Prasad",
                    category = "Gardening",
                    city = "Surat",
                    rating = 4.9f,
                    reviewCount = 142,
                    pricingPerHour = 180.0,
                    phoneNumber = "+919876543232",
                    experienceYears = 12,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Creative garden designing, lawn laying, vertical garden setup, fruit tree pruning, and plant pest treatments. Bring nature right to your balcony."
                ),
                ServiceProvider(
                    name = "Karan Patel",
                    category = "Gardening",
                    city = "Ahmedabad",
                    rating = 4.6f,
                    reviewCount = 67,
                    pricingPerHour = 170.0,
                    phoneNumber = "+919876543233",
                    experienceYears = 6,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Balcony plant arrangement, soil replenishment, automatic drip irrigation setups, and routine plant trimming. Expert local advice."
                ),
                ServiceProvider(
                    name = "Bipin Mali",
                    category = "Gardening",
                    city = "Vadodara",
                    rating = 4.8f,
                    reviewCount = 88,
                    pricingPerHour = 190.0,
                    phoneNumber = "+919876543234",
                    experienceYears = 10,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "Lawn mowing, flower bed landscaping, organic vegetable farming tips, and seasonal planting. Neat and punctual gardening support."
                ),
                ServiceProvider(
                    name = "SmartFix Repairs",
                    category = "Appliance Repair",
                    city = "Surat",
                    rating = 4.7f,
                    reviewCount = 129,
                    pricingPerHour = 300.0,
                    phoneNumber = "+919876543235",
                    experienceYears = 8,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Fixing all major home appliances: automatic washing machines, double-door refrigerators, microwave ovens, and chimneys. Genuine spare parts."
                ),
                ServiceProvider(
                    name = "Rapid Appliance Care",
                    category = "Appliance Repair",
                    city = "Ahmedabad",
                    rating = 4.8f,
                    reviewCount = 163,
                    pricingPerHour = 320.0,
                    phoneNumber = "+919876543236",
                    experienceYears = 9,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "Same-day doorstep repair. LG, Samsung, Whirlpool, IFB, Bosch experts. Fast troubleshooting of water leakage, heating issues, and PCB failures."
                ),
                ServiceProvider(
                    name = "Apex Appliance Service",
                    category = "Appliance Repair",
                    city = "Vadodara",
                    rating = 4.9f,
                    reviewCount = 95,
                    pricingPerHour = 330.0,
                    phoneNumber = "+919876543237",
                    experienceYears = 11,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Microwave magnetron replacements, refrigerator gas charging, front load washer drum repair, and induction cooktop repair with warranty."
                ),
                ServiceProvider(
                    name = "ShiftEasy Packers",
                    category = "Packers & Movers",
                    city = "Surat",
                    rating = 4.9f,
                    reviewCount = 188,
                    pricingPerHour = 600.0,
                    phoneNumber = "+919876543238",
                    experienceYears = 7,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "Stress-free local and domestic relocation. Bubble wrapping of glassware, corrugated boxes for electronics, dismantle/assemble services, and safe transport."
                ),
                ServiceProvider(
                    name = "Reliable Movers",
                    category = "Packers & Movers",
                    city = "Ahmedabad",
                    rating = 4.8f,
                    reviewCount = 202,
                    pricingPerHour = 650.0,
                    phoneNumber = "+919876543239",
                    experienceYears = 10,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "Professional packing crews, bubble sheet layers, secure mini-truck transport, loading and unloading. Complete transit insurance guidance."
                ),
                ServiceProvider(
                    name = "Speedy Shifting",
                    category = "Packers & Movers",
                    city = "Vadodara",
                    rating = 4.7f,
                    reviewCount = 114,
                    pricingPerHour = 580.0,
                    phoneNumber = "+919876543240",
                    experienceYears = 6,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Fast local luggage shifters, office relocation specialists. Foam pads, carton boxes, rope wrapping, and safe door-to-door delivery."
                ),
                ServiceProvider(
                    name = "Dr. Aarav Shah",
                    category = "Physiotherapy",
                    city = "Surat",
                    rating = 4.9f,
                    reviewCount = 156,
                    pricingPerHour = 500.0,
                    phoneNumber = "+919876543241",
                    experienceYears = 10,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "BPT, MPT Ortho. Home visit physiotherapy for back pain, frozen shoulder, knee replacement rehab, stroke recovery, and paralysis. Personal care."
                ),
                ServiceProvider(
                    name = "Dr. Riya Patel",
                    category = "Physiotherapy",
                    city = "Ahmedabad",
                    rating = 4.8f,
                    reviewCount = 119,
                    pricingPerHour = 550.0,
                    phoneNumber = "+919876543242",
                    experienceYears = 8,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "Post-surgical orthopedic rehabilitation, athletic injury recovery, chiropractic manipulation, nerve stimulation (TENS), and laser treatment at home."
                ),
                ServiceProvider(
                    name = "Dr. Kunal Mehta",
                    category = "Physiotherapy",
                    city = "Vadodara",
                    rating = 4.7f,
                    reviewCount = 83,
                    pricingPerHour = 500.0,
                    phoneNumber = "+919876543243",
                    experienceYears = 7,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Senior citizen geriatric care, posture correction, cervical pain treatment, muscular dystrophy exercise plans, and therapeutic yoga instructions."
                ),
                ServiceProvider(
                    name = "Sunita Verma",
                    category = "Home Tutor",
                    city = "Surat",
                    rating = 4.9f,
                    reviewCount = 98,
                    pricingPerHour = 300.0,
                    phoneNumber = "+919876543244",
                    experienceYears = 8,
                    isPremiumMember = true,
                    isFeatured = true,
                    aboutText = "M.Sc. B.Ed. Home tuition for CBSE/GSEB Class 1 to 10. Core expertise in Mathematics, Science, and English. Guaranteed performance booster."
                ),
                ServiceProvider(
                    name = "Rajesh Nair",
                    category = "Home Tutor",
                    city = "Ahmedabad",
                    rating = 4.8f,
                    reviewCount = 110,
                    pricingPerHour = 350.0,
                    phoneNumber = "+919876543245",
                    experienceYears = 11,
                    isPremiumMember = true,
                    isFeatured = false,
                    aboutText = "Tutor for High School (Class 11, 12) Physics and Chemistry. Expert in preparing students for JEE, NEET foundations, and Board exams."
                ),
                ServiceProvider(
                    name = "Pooja Trivedi",
                    category = "Home Tutor",
                    city = "Vadodara",
                    rating = 4.7f,
                    reviewCount = 76,
                    pricingPerHour = 280.0,
                    phoneNumber = "+919876543246",
                    experienceYears = 6,
                    isPremiumMember = false,
                    isFeatured = false,
                    aboutText = "Patient home tutor for pre-school and primary grade kids. Fun interactive learning, phonics, basic arithmetic, and overall homework support."
                )
            )

            providerDao.insertProviders(initialProviders)

            // Populate some initial revenue transactions to make the earnings dashboard look active
            val initialTransactions = listOf(
                RevenueTransaction(
                    type = "COMMISSION",
                    amount = 45.0,
                    description = "10% Booking Commission - AC Repair Job #101"
                ),
                RevenueTransaction(
                    type = "PREMIUM_MEMBERSHIP",
                    amount = 499.0,
                    description = "Monthly Gold Membership - Amit Patel"
                ),
                RevenueTransaction(
                    type = "FEATURED_AD",
                    amount = 250.0,
                    description = "3-Day Home Page Feature Spot - Sanjay Vyas"
                ),
                RevenueTransaction(
                    type = "LEAD_PURCHASE",
                    amount = 75.0,
                    description = "Direct Lead Contact Buy - Rahul Sharma"
                )
            )

            initialTransactions.forEach {
                transactionDao.insertTransaction(it)
            }
        }
    }
}
