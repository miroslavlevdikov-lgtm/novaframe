package gbcorp.c999.novaframe.pro.data.repository

import gbcorp.c999.novaframe.pro.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class NOFRServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Signature Portrait Session",
            description = "A dedicated studio or on-location portrait experience crafted around your vision. We collaborate closely with you to capture mood, expression, and personality in a way that feels genuinely yours — not simply posed.",
            price = 280.0,
            category = "Portraits",
            durationMinutes = 90,
            features = listOf(
                "Pre-session style consultation",
                "Studio or outdoor setting of your choice",
                "30 fully retouched digital images",
                "Private online gallery for 60 days",
                "One printed A3 fine-art print included",
            ),
            imageUrl = "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=800",
        ),
        ServiceModel(
            id = 2,
            name = "Wedding Day Coverage",
            description = "Full-day documentary coverage from preparation through reception. We work discreetly to preserve genuine moments rather than staged ones, delivering a visual story you will return to for decades.",
            price = 1800.0,
            category = "Events",
            durationMinutes = 480,
            features = listOf(
                "Up to 10 hours of coverage",
                "Two photographers on the day",
                "600+ curated and retouched images",
                "Luxury USB drive and online gallery",
                "Optional highlight album design",
            ),
            imageUrl = "https://images.unsplash.com/photo-1606216794074-735e91aa2c92?w=800",
        ),
        ServiceModel(
            id = 3,
            name = "Commercial Brand Shoot",
            description = "Strategic visual content that communicates your brand identity with precision. We handle concept, art direction, and execution, delivering images purpose-built for campaigns, websites, and social channels.",
            price = 950.0,
            category = "Commercial",
            durationMinutes = 240,
            features = listOf(
                "Creative brief and mood-board development",
                "Full art direction and set styling",
                "50 final retouched images in multiple crops",
                "Commercial usage licence included",
                "Expedited 5-day delivery option",
            ),
            imageUrl = "https://images.unsplash.com/photo-1542744173-8e7e53415bb0?w=800",
        ),
        ServiceModel(
            id = 4,
            name = "Architecture & Interior Photography",
            description = "Precision documentation of built spaces that highlights design intent, spatial quality, and material detail. Whether for architects, developers, or interior designers, each frame is composed to serve your audience.",
            price = 750.0,
            category = "Commercial",
            durationMinutes = 300,
            features = listOf(
                "Twilight and daylight exposure sets",
                "Advanced perspective correction in post",
                "Virtual staging consultation available",
                "40 high-resolution finished images",
                "Licensing for publications and pitches",
            ),
            imageUrl = "https://images.unsplash.com/photo-1560185007-cde436f6a4d0?w=800",
        ),
        ServiceModel(
            id = 5,
            name = "Product & E-Commerce Photography",
            description = "Clean, conversion-focused product imagery built for digital retail. We photograph on white, lifestyle, or textured backdrops with lighting that makes every detail sell.",
            price = 420.0,
            category = "Commercial",
            durationMinutes = 180,
            features = listOf(
                "Up to 20 products per session",
                "White-background and lifestyle variants",
                "Amazon and Shopify spec delivery",
                "Shadow and reflection retouching",
                "Flat-lay and close-up detail sets",
            ),
            imageUrl = "https://images.unsplash.com/photo-1607082348824-0a96f2a4b9da?w=800",
        ),
        ServiceModel(
            id = 6,
            name = "Cinematic Event Film",
            description = "Short-form cinematic documentation of corporate events, product launches, and live performances. Sound design, colour grading, and motion graphics are included in a polished final cut.",
            price = 1200.0,
            category = "Events",
            durationMinutes = 360,
            features = listOf(
                "4K capture with prime cinema lenses",
                "Professional location audio recording",
                "Full colour grade and grade LUT pack",
                "3–5 minute highlight film plus raw cut",
                "Social-ready vertical reels included",
            ),
            imageUrl = "https://images.unsplash.com/photo-1576671081837-49000212a370?w=800",
        ),
        ServiceModel(
            id = 7,
            name = "Advanced Retouching & Restoration",
            description = "High-end digital retouching and archival restoration for images that demand perfection. Skin retouching, object removal, composite work, and damaged-photo restoration handled at studio standard.",
            price = 190.0,
            category = "Post-Production",
            durationMinutes = 120,
            features = listOf(
                "Frequency-separation skin retouching",
                "Object removal and background replacement",
                "Damage repair on archival scans",
                "Colour matching across image sequences",
                "Up to 10 images per session booking",
            ),
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800",
        ),
        ServiceModel(
            id = 8,
            name = "Family & Lifestyle Session",
            description = "Relaxed, unscripted sessions that capture how your family actually looks and feels together. We work in familiar environments — your home, a favourite park — letting genuine connection lead each shot.",
            price = 320.0,
            category = "Portraits",
            durationMinutes = 90,
            features = listOf(
                "Up to 6 people or one household",
                "Indoor or outdoor — you choose",
                "35 retouched images in your gallery",
                "Printed photo-book design included",
                "Canvas print credit worth £60",
            ),
            imageUrl = "https://images.unsplash.com/photo-1511895426328-dc8714191011?w=800",
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> = flowOf(services)
    fun observeById(id: Int): Flow<ServiceModel?> = flowOf(services.firstOrNull { it.id == id })
    fun getById(id: Int): ServiceModel? = services.firstOrNull { it.id == id }
}
