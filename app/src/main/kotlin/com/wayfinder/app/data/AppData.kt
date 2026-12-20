package com.wayfinder.app.data

enum class AppRoute {
    Home,
    Media,
    Schedule,
    Booking,
    Settings,
    TrailDetail,
    Search,
    Notifications,
    SyntaxGuide
}

enum class SceneStyle {
    AlpineLake,
    CedarRidge,
    GoldenCanyon,
    CoastalCliffs,
    LanternCamp,
    MistyPines
}

enum class Difficulty(val label: String) {
    Easy("Easy"),
    Moderate("Moderate"),
    Challenging("Challenging")
}

data class Trail(
    val id: String,
    val name: String,
    val region: String,
    val trailhead: String,
    val distanceMiles: Double,
    val elevationFt: Int,
    val durationLabel: String,
    val difficulty: Difficulty,
    val rating: Double,
    val reviewCount: Int,
    val nextDate: String,
    val spotsLeft: Int,
    val priceUsd: Int,
    val scene: SceneStyle,
    val imageDescription: String,
    val summary: String,
    val highlights: List<String>,
    val packingList: List<String>,
    val weatherNote: String,
    val reviews: List<TrailReview>
)

data class TrailReview(
    val author: String,
    val date: String,
    val rating: Int,
    val comment: String
)

data class VideoClip(
    val id: String,
    val title: String,
    val creator: String,
    val durationSec: Int,
    val scene: SceneStyle,
    val summary: String,
    val captions: List<Pair<Int, String>>
)

data class AudioEpisode(
    val id: String,
    val title: String,
    val host: String,
    val durationSec: Int,
    val baseFreqHz: Double,
    val scene: SceneStyle,
    val description: String,
    val transcript: List<Pair<Int, String>>
)

data class MembershipTier(
    val feature: String,
    val explorer: String,
    val trailblazer: String,
    val summit: String
)

data class NotificationItem(
    val id: String,
    val title: String,
    val body: String,
    val timeLabel: String,
    val category: String,
    val isUnread: Boolean,
    val isPinned: Boolean = false
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)

object WayfinderData {
    val trails = listOf(
        Trail(
            id = "emerald-basin",
            name = "Emerald Basin Loop",
            region = "North Cascades",
            trailhead = "Pinecrest Gate",
            distanceMiles = 4.8,
            elevationFt = 640,
            durationLabel = "2 hr 30 min",
            difficulty = Difficulty.Easy,
            rating = 4.9,
            reviewCount = 142,
            nextDate = "Sat, Oct 18",
            spotsLeft = 6,
            priceUsd = 28,
            scene = SceneStyle.AlpineLake,
            imageDescription = "Calm turquoise mountain lake reflecting snow-dusted evergreen peaks at sunrise",
            summary = "A gentle shoreline loop circling two glacial tarns with broad boardwalk crossings, cedar benches, and open viewpoints toward the eastern ridge.",
            highlights = listOf(
                "Morning mirror reflections across Lower Basin Lake",
                "Old-growth western red cedar grove at mile 1.4",
                "Midpoint timber overlook with picnic shelter",
                "Seasonal golden larches along the return bench"
            ),
            packingList = listOf(
                "1.5 liters of drinking water",
                "Light fleece or windbreaker for lake breezes",
                "Sturdy closed-toe walking shoes",
                "Trail snacks and reusable cup"
            ),
            weatherNote = "Clear skies expected through noon, 58°F at trailhead with light 6 mph breeze from the west.",
            reviews = listOf(
                TrailReview("Maya Patel", "Oct 2", 5, "Smooth path and gorgeous morning light across the water. Our guide shared great local plant notes."),
                TrailReview("Daniel Brooks", "Sep 26", 5, "Well-paced walk with plenty of breaks. The wooden bridge viewpoint is unforgettable.")
            )
        ),
        Trail(
            id = "cedar-overlook",
            name = "Cedar Overlook Trail",
            region = "Redwood Valley",
            trailhead = "Riverbend Lot",
            distanceMiles = 6.2,
            elevationFt = 1180,
            durationLabel = "3 hr 45 min",
            difficulty = Difficulty.Moderate,
            rating = 4.7,
            reviewCount = 98,
            nextDate = "Sun, Oct 19",
            spotsLeft = 4,
            priceUsd = 35,
            scene = SceneStyle.CedarRidge,
            imageDescription = "Sunbeams filtering through tall layered cedar ridges with a winding dirt footpath",
            summary = "Steady switchbacks rise through shaded forest into a breezy sandstone ridge offering sweeping valley views and quiet lunch clearings.",
            highlights = listOf(
                "Shaded fern canyon throughout the opening mile",
                "Panoramic lookout over the winding valley river",
                "Wildflower meadow bench at mile 3.1",
                "Optional loop extension past mossy rock springs"
            ),
            packingList = listOf(
                "2 liters of water",
                "Trekking poles recommended for descent",
                "Sun hat and SPF 30 sunscreen",
                "Packed lunch and extra socks"
            ),
            weatherNote = "Partly cloudy, 63°F valley high, cooler along the upper ridge.",
            reviews = listOf(
                TrailReview("Samira Khan", "Oct 5", 5, "Steady climb that feels rewarding without being rushed. Fantastic views from the top."),
                TrailReview("Owen Carter", "Sep 29", 4, "Bring extra water on sunny days. The canopy trail on the way down was super peaceful.")
            )
        ),
        Trail(
            id = "sunlit-canyon",
            name = "Sunlit Canyon Passage",
            region = "High Desert",
            trailhead = "Mesa South",
            distanceMiles = 7.5,
            elevationFt = 1420,
            durationLabel = "4 hr 20 min",
            difficulty = Difficulty.Challenging,
            rating = 4.8,
            reviewCount = 76,
            nextDate = "Wed, Oct 22",
            spotsLeft = 2,
            priceUsd = 48,
            scene = SceneStyle.GoldenCanyon,
            imageDescription = "Warm amber sandstone canyon walls illuminated by afternoon sunlight beneath a clear sky",
            summary = "An expansive desert trek winding beneath sculpted sandstone arches, ancient riverbeds, and dramatic afternoon shadow corridors.",
            highlights = listOf(
                "Twin sandstone arches near the canyon bend",
                "Layered ochre cliffs at golden hour",
                "Elevated mesa rim panorama",
                "Quiet desert wash lined with sagebrush"
            ),
            packingList = listOf(
                "3 liters of water plus electrolyte mix",
                "Breathable long-sleeve sun shirt",
                "High-grip trail shoes",
                "Headlamp for late return"
            ),
            weatherNote = "Dry desert air, 74°F peak afternoon warmth dropping quickly after 5:00 PM.",
            reviews = listOf(
                TrailReview("Elena Gomez", "Sep 30", 5, "Truly memorable rock formations. Starting early made the climb very comfortable.")
            )
        ),
        Trail(
            id = "harbor-bluffs",
            name = "Harbor Bluffs Walk",
            region = "Pacific Coast",
            trailhead = "Beacon Point",
            distanceMiles = 3.4,
            elevationFt = 290,
            durationLabel = "1 hr 45 min",
            difficulty = Difficulty.Easy,
            rating = 4.6,
            reviewCount = 211,
            nextDate = "Fri, Oct 24",
            spotsLeft = 11,
            priceUsd = 22,
            scene = SceneStyle.CoastalCliffs,
            imageDescription = "Rolling green coastal cliffs dropping into deep blue ocean waves with white sea foam",
            summary = "An airy cliffside promenade linking Beacon Point lighthouse to crescent tidepools with salt breeze, seabirds, and benches every half mile.",
            highlights = listOf(
                "Historic white lighthouse grounds",
                "Low-tide sea stack observation deck",
                "Migrating shorebird viewing rail",
                "Coffee kiosk at the return trailhead"
            ),
            packingList = listOf(
                "Wind-resistant jacket",
                "Reusable water bottle",
                "Binoculars if you enjoy birdwatching",
                "Sunglasses"
            ),
            weatherNote = "Coastal mist clearing by 9:30 AM, high 57°F with steady ocean breeze.",
            reviews = listOf(
                TrailReview("Hannah Lee", "Oct 4", 5, "Ideal morning walk with great ocean sounds and plenty of resting spots.")
            )
        ),
        Trail(
            id = "lantern-meadow",
            name = "Lantern Meadow Dusk Hike",
            region = "Sierra Foothills",
            trailhead = "Oak Hollow",
            distanceMiles = 3.9,
            elevationFt = 410,
            durationLabel = "2 hr 15 min",
            difficulty = Difficulty.Easy,
            rating = 4.9,
            reviewCount = 84,
            nextDate = "Sat, Oct 25",
            spotsLeft = 5,
            priceUsd = 39,
            scene = SceneStyle.LanternCamp,
            imageDescription = "Warm glowing camp lanterns beside canvas tents beneath a twilight indigo sky filled with stars",
            summary = "A twilight meadow outing ending at a lantern-lit clearing for warm herbal tea, star charts, and guided night-sky storytelling.",
            highlights = listOf(
                "Golden sunset crossing of Oak Meadow",
                "Warm spiced tea stop under string lanterns",
                "Guided constellation viewing with red lights",
                "Calm return walk along wide gravel lane"
            ),
            packingList = listOf(
                "Warm insulated jacket and beanie",
                "Small flashlight or headlamp",
                "Insulated mug for tea",
                "Comfortable walking boots"
            ),
            weatherNote = "Crisp clear evening, dropping from 61°F at dusk to 46°F by 8:30 PM.",
            reviews = listOf(
                TrailReview("Noah Kim", "Oct 1", 5, "Cozy, calm, and thoughtfully organized from start to finish.")
            )
        ),
        Trail(
            id = "misty-pines",
            name = "Misty Pines Summit",
            region = "North Cascades",
            trailhead = "Timberline North",
            distanceMiles = 8.4,
            elevationFt = 2150,
            durationLabel = "5 hr 15 min",
            difficulty = Difficulty.Challenging,
            rating = 4.9,
            reviewCount = 63,
            nextDate = "Sun, Oct 26",
            spotsLeft = 3,
            priceUsd = 54,
            scene = SceneStyle.MistyPines,
            imageDescription = "Layered dark pine mountain ridges emerging through soft silver morning fog",
            summary = "Our signature full-day climb through cloud forest and granite talus to an open fire-lookout ridge above the morning fog bank.",
            highlights = listOf(
                "Cloud-forest switchbacks wrapped in silver mist",
                "Granite staircase section above tree line",
                "360-degree summit horizon views",
                "Restored historic lookout porch"
            ),
            packingList = listOf(
                "3 liters of water and salty trail snacks",
                "Waterproof rain shell and warm midlayer",
                "Trekking poles strongly advised",
                "Emergency whistle and first-aid pouch"
            ),
            weatherNote = "Valley fog lifting late morning; summit breeze 14 mph at 49°F.",
            reviews = listOf(
                TrailReview("Liam O'Connor", "Sep 28", 5, "Big climb, bigger views. Guide pacing kept the whole group energized.")
            )
        )
    )

    val videos = listOf(
        VideoClip(
            id = "vid-dawn-basin",
            title = "First Light at Emerald Basin",
            creator = "Wayfinder Field Crew",
            durationSec = 120,
            scene = SceneStyle.AlpineLake,
            summary = "Follow our autumn dawn patrol as mist lifts from the alpine tarns and golden larches catch the opening rays.",
            captions = listOf(
                0 to "Early morning mist rests quietly across Lower Basin Lake.",
                18 to "Temperatures start near 44 degrees before sunrise.",
                36 to "Golden larches glow along the eastern shoreline bend.",
                58 to "Our trail crew pauses at the timber bridge overlook.",
                82 to "By mid-morning the wind settles into a mirror reflection.",
                104 to "Remember to pack a warm layer for shaded basin trails."
            )
        ),
        VideoClip(
            id = "vid-canyon-light",
            title = "Carving Shadows in Sunlit Canyon",
            creator = "Arjun Rao",
            durationSec = 96,
            scene = SceneStyle.GoldenCanyon,
            summary = "A short field film capturing shifting sandstone textures from noon glare to rich twilight amber.",
            captions = listOf(
                0 to "Sandstone arches frame the southern canyon entrance.",
                24 to "Afternoon light softens the steep red rock ledges.",
                50 to "Desert sage lines the quiet sandy wash below.",
                76 to "Dusk arrives fast once the sun slips beneath the rim."
            )
        ),
        VideoClip(
            id = "vid-coastal-morning",
            title = "Tidepools Along Harbor Bluffs",
            creator = "Claire Nguyen",
            durationSec = 84,
            scene = SceneStyle.CoastalCliffs,
            summary = "Steady waves, gull calls, and a walk from Beacon Point lighthouse to the crescent cove below.",
            captions = listOf(
                0 to "Low tide opens rocky tidepools along Beacon Cove.",
                28 to "White foam sweeps around dark basalt sea stacks.",
                56 to "Benches along the bluff invite slow scenic stops."
            )
        )
    )

    val episodes = listOf(
        AudioEpisode(
            id = "ep-01",
            title = "Morning Brew & Trail Prep",
            host = "Hosted by Maya Patel",
            durationSec = 150,
            baseFreqHz = 261.63, // C4 warm chord
            scene = SceneStyle.CedarRidge,
            description = "Simple morning packing habits, layering for shifting ridges, and pacing your first uphill mile comfortably.",
            transcript = listOf(
                0 to "Welcome back to Field Notes by Wayfinder. I am Maya Patel.",
                25 to "Today we walk through a calm five-minute checklist before every morning departure.",
                60 to "Start cool, carry a light shell within reach, and drink before you feel thirsty.",
                95 to "Pacing the opening fifteen minutes gently saves energy for the final ridge.",
                125 to "Thanks for listening—see you out on the weekend loop."
            )
        ),
        AudioEpisode(
            id = "ep-02",
            title = "Listening to the Forest Canopy",
            host = "Hosted by David Brooks",
            durationSec = 135,
            baseFreqHz = 293.66, // D4 serene chord
            scene = SceneStyle.MistyPines,
            description = "How wind moves differently through cedar, pine, and aspen groves, plus tips for quiet wildlife spotting.",
            transcript = listOf(
                0 to "Step off the main road and the forest starts speaking immediately.",
                30 to "Tall pines create a soft whisper while dry autumn leaves rustle sharply.",
                70 to "Pausing quietly for two full minutes often reveals nearby songbirds.",
                105 to "Bring patience on your next misty morning hike."
            )
        ),
        AudioEpisode(
            id = "ep-03",
            title = "Desert Twilight & Lantern Safety",
            host = "Hosted by Elena Gomez",
            durationSec = 120,
            baseFreqHz = 220.00, // A3 mellow chord
            scene = SceneStyle.LanternCamp,
            description = "Planning golden-hour canyon exits, choosing warm lantern light, and reading desert temperature swings.",
            transcript = listOf(
                0 to "Desert light changes faster than anywhere else on the map.",
                30 to "As soon as sunlight leaves the canyon wall, temperatures tumble.",
                65 to "Keep a headlamp clipped inside your top pocket before heading out.",
                95 to "Clear twilight skies reward every well-prepared hiker."
            )
        ),
        AudioEpisode(
            id = "ep-04",
            title = "Sea Fog and Lighthouse Trails",
            host = "Hosted by Claire Nguyen",
            durationSec = 140,
            baseFreqHz = 329.63, // E4 breezy chord
            scene = SceneStyle.CoastalCliffs,
            description = "Stories from historic coastal bluffs and how ocean swells shape the winding cliffside trails.",
            transcript = listOf(
                0 to "Out on Beacon Point, fog arrives silently from the horizon.",
                35 to "Salt air turns morning trails cool even in late summer.",
                75 to "Respect wet cliff edges and enjoy the rhythm of rolling surf.",
                110 to "Join our Harbor Bluffs Walk every Friday morning."
            )
        )
    )

    val membershipMatrix = listOf(
        MembershipTier("Guided day walks", "2 / month", "Unlimited", "Unlimited"),
        MembershipTier("Trail map downloads", "Included", "Included", "Included"),
        MembershipTier("Gear loan locker", "Not included", "Included", "Included"),
        MembershipTier("Twilight lantern hikes", "Not included", "2 / season", "Unlimited"),
        MembershipTier("Private custom guide", "Not included", "Not included", "Included"),
        MembershipTier("Annual fee", "$39 / yr", "$89 / yr", "$149 / yr")
    )

    val initialNotifications = listOf(
        NotificationItem(
            id = "n1",
            title = "Spot confirmed: Emerald Basin",
            body = "Check-in opens at Pinecrest Gate at 7:30 AM this Saturday. Bring a warm shell.",
            timeLabel = "12 min ago",
            category = "Alerts",
            isUnread = true,
            isPinned = true
        ),
        NotificationItem(
            id = "n2",
            title = "Weather update for Sunlit Canyon",
            body = "Afternoon winds lowered to 8 mph. Sunset visibility looks clear across the ridge.",
            timeLabel = "2 hr ago",
            category = "Alerts",
            isUnread = true
        ),
        NotificationItem(
            id = "n3",
            title = "New podcast episode available",
            body = "Morning Brew & Trail Prep is ready to play in the Media library.",
            timeLabel = "Yesterday",
            category = "Updates",
            isUnread = false
        ),
        NotificationItem(
            id = "n4",
            title = "Photo gallery published",
            body = "18 autumn snapshots from Cedar Overlook have been added to your club album.",
            timeLabel = "Oct 12",
            category = "Updates",
            isUnread = false
        )
    )

    val faqs = listOf(
        FaqItem(
            id = "f1",
            question = "What happens if rain is forecast on trip day?",
            answer = "Light rain walks proceed as scheduled with adjusted rest stops. In heavy storms or lightning advisories, we notify registered hikers at least 3 hours early and offer a full reschedule or credit."
        ),
        FaqItem(
            id = "f2",
            question = "Can I bring a friend or family member?",
            answer = "Yes. Use the Hikers stepper on the Book tab to reserve up to 8 spots under one registration, and share any notes for your group in the comments box."
        ),
        FaqItem(
            id = "f3",
            question = "Are trail maps available without cell signal?",
            answer = "Enable Offline Maps in Settings or tap Sync offline trail maps to save route directions, elevation profiles, and emergency contacts directly on your phone."
        ),
        FaqItem(
            id = "f4",
            question = "How do I cancel or change my date?",
            answer = "Changes made 48 hours before departure are completely free. Open your trip confirmation message or call the club desk to pick a new date."
        )
    )

    val trailheads = listOf(
        "Pinecrest Gate",
        "Riverbend Lot",
        "Mesa South",
        "Beacon Point",
        "Oak Hollow",
        "Timberline North"
    )

    val guides = listOf(
        "Maya Patel",
        "Daniel Brooks",
        "Elena Gomez",
        "Claire Nguyen",
        "Arjun Rao",
        "Liam O'Connor"
    )

    val regions = listOf(
        "All Regions",
        "North Cascades",
        "Redwood Valley",
        "High Desert",
        "Pacific Coast",
        "Sierra Foothills"
    )
}
