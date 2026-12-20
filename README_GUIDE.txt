================================================================
WAYFINDER - PURE KOTLIN ANDROID APP GUIDE
================================================================

App Name:        Wayfinder (Outdoor Trails, Media & Club App)
Language:        Pure Kotlin (Jetpack Compose + Material 3)
Build System:    Gradle 8.9 + Android Gradle Plugin 8.7.3
Min Android:     Android 7.0 (API 24)
Target Android:  Android 15 (API 35)
Local Setup:     NONE required (0 MB extra on your laptop!)
Build Method:    GitHub Actions (FREE cloud APK build)

----------------------------------------------------------------
1. WHAT THIS APP IS
----------------------------------------------------------------
Wayfinder is a realistic outdoor trails and club Android app
built purely in Kotlin. Every screen looks and behaves like a
real-world app, so you can turn on TalkBack, Switch Access,
font scaling, dark mode, or high-contrast settings and study
how native Android components announce, focus, and interact.

Note: No internet connection is needed after installing the APK.
All images are crisp built-in vector/canvas illustrations, and
both the video player and audio player play real gentle offline
ambient audio generated on the device.

----------------------------------------------------------------
2. ALL 8 SCREENS & COMPONENTS TO TEST WITH TALKBACK
----------------------------------------------------------------
Bottom Navigation Tabs (5 main screens):

  1) Home
     - Headings (main & section headings)
     - Paragraphs with inline clickable Links
     - Primary & Outlined Buttons
     - Floating Action Button (opens quick trip note dialog)
     - Top App Bar with Search icon, Notification Bell Badge,
       and Overflow Menu button
     - Live advisory alert banner
     - Segmented Buttons (Today / Weekend / Season)
     - Horizontal featured card List (with custom actions!)
     - Filter Chips (All / Easy / Moderate / Challenging)
     - Vertical upcoming walks List with Bookmark toggle buttons
       and star ratings

  2) Media
     - Tabs (Videos / Audio / Transcripts)
     - Video player: animated scene frame, Play/Pause, Rewind 10s,
       Forward 10s, seek Slider, Captions (CC) toggle button,
       Mute toggle button, Playback Speed menu button,
       Video Quality menu button, Fullscreen modal Dialog,
       expandable Captions accordion, Up Next list
     - Audio player (real offline sound): cover artwork Image,
       Play/Pause, Previous/Next, Shuffle toggle button,
       Repeat mode toggle button, timeline Slider, Volume Slider,
       Sleep Timer menu button, episode queue list
     - Transcripts tab: paragraphs with clickable timestamp Links

  3) Schedule
     - Info Tooltip button (difficulty legend)
     - Linear Progress Indicator & Circular Progress Indicator
     - Segmented Buttons (Table / Grid / Plans)
     - Sortable Data Table (tap headers to sort ascending/descending)
     - 2-column Photo Region Grid with Images, Ratings & Bookmarks
     - Horizontal-scroll Membership Comparison Matrix Table

  4) Book (Guided Walk Reservation Form)
     - Single-line Edit Boxes (Full Name, Email, Phone) with
       required field validation & error announcements
     - Password-style Edit Box (Group check-in PIN with
       Show/Hide password toggle button)
     - Multi-line Textarea with character counter (0 / 200)
     - Dropdown Combobox (Departure Trailhead)
     - Searchable / Filterable Autocomplete Combobox (Guide)
     - Date Picker Dialog
     - Time Picker Dialog
     - Stepper control (Hikers minus / plus)
     - Radio Buttons group (Experience level)
     - Tri-state Parent Checkbox + Child Checkboxes (Gear checklist)
     - Pace Slider & Budget RangeSlider
     - Switches (Include trail lunch, SMS weather alerts)
     - Multi-select Toggle Filter Chips (Backup days)
     - Interactive Star Rating Selector (1 to 5 stars)
     - Terms Checkbox with inline Link opening Safety Policy Dialog
     - Submit Button (validation alert banner OR Confirmation Dialog)
     - Reset Button (opens Clear Form confirmation Dialog)

  5) Settings
     - Profile Avatar Image
     - Switches (Dark theme, Stronger contrast, Offline maps,
       Trip notifications, Share live location)
     - Single-choice Radio Dialog (Distance units)
     - Multi-choice Checkbox Dialog (Notification topics)
     - Modal Bottom Sheet (Share Club Pass)
     - Sync Maps progress indicator (Circular + Linear + live updates)
     - Destructive Confirmation Dialog (Clear Cache)
     - Expandable FAQ Accordions
     - Support Link & Dialog

Sub-Screens (3 additional screens):

  6) Trail Detail (tap any trail card or table row)
     - Back button, Bookmark toggle, More Options Menu button
     - Hero scenic Image, quick stat cards
     - Tabs (Overview / Trailhead / Reviews)
     - Bullet highlight List, expandable Packing & Weather Accordions
     - Bottom bar "Book This Trail" button

  7) Search & Explore (tap Search icon on Home or Settings)
     - Search Edit Box with Clear button
     - Region Dropdown Combobox & Sort Menu button
     - Difficulty Filter Chips
     - Live result count announcement
     - Empty State card with "Reset Filters" button

  8) Notifications & Inbox (tap Bell icon on Home or Settings)
     - Tabs (All / Unread / Alerts)
     - Mark All Read button
     - Per-item Menu button (Mark read, Pin, Delete)
     - Custom Accessibility Actions (swipe up/down on an item
       with TalkBack -> Actions!)
     - Snackbar with Undo button after deleting a message

----------------------------------------------------------------
3. IMPORTANT PROJECT FILES
----------------------------------------------------------------
  .github/workflows/build-apk.yml   GitHub cloud build script
  settings.gradle.kts               Project name & repositories
  build.gradle.kts                  Root Gradle & Kotlin versions
  app/build.gradle.kts              App config & dependencies
  app/src/main/AndroidManifest.xml  App manifest & launcher entry
  app/src/main/kotlin/com/wayfinder/app/
      MainActivity.kt               Navigation, TopBar, BottomBar, FAB
      audio/AmbientAudioEngine.kt   Offline AudioTrack synthesizer
      data/AppData.kt               Sample trails, media, FAQs, etc.
      ui/theme/Theme.kt             Light, Dark & High-Contrast themes
      ui/components/Artwork.kt      Scenic vector/canvas illustrations
      ui/components/CommonComponents.kt  Headings, Accordions, Stepper
      ui/screens/HomeScreen.kt
      ui/screens/MediaScreen.kt
      ui/screens/ScheduleScreen.kt
      ui/screens/BookingScreen.kt
      ui/screens/SettingsScreen.kt
      ui/screens/DetailScreens.kt   TrailDetail, Search, Notifications

----------------------------------------------------------------
4. STEP-BY-STEP: HOW TO BUILD THE .APK USING GITHUB ACTIONS (FREE)
----------------------------------------------------------------
You do NOT need to install Android Studio, Java, or Gradle!

Step 1: Create a free GitHub account
  Go to https://github.com and sign up (or log in).

Step 2: Create a new repository
  - Click the "+" icon (top right) -> "New repository".
  - Name it: Wayfinder
  - Keep it Public (unlimited free builds) or Private
    (2,000 free minutes/month).
  - Do NOT check "Add a README file".
  - Click "Create repository".

Step 3: Upload this entire folder to GitHub
  Easiest way (no Git commands needed):
  Option A (Browser upload):
    - On the empty repo page, click "uploading an existing file".
    - Drag ALL files and folders inside mobile_app into the page
      (NOTE: Make sure hidden folder ".github" is included! If
       Windows Explorer hides it, enable View -> Show -> Hidden
       items, OR use GitHub Desktop / Git below).
    - Click "Commit changes".

  Option B (GitHub Desktop - super easy for hidden .github folder):
    - Install GitHub Desktop from https://desktop.github.com
    - Sign in -> File -> Add Local Repository -> choose
      d:\my_data\tool\mobile_app (click "create a repository")
    - Click "Publish repository" to send everything including
      the .github/workflows/build-apk.yml file automatically!

Step 4: Watch GitHub build your APK
  - On your GitHub repository page, click the "Actions" tab.
  - You will see "Build Android APK" running (yellow spinner).
  - First build usually takes about 3 to 6 minutes.
  - If it doesn't start automatically, click "Build Android APK"
    on the left -> "Run workflow" -> green "Run workflow" button.

Step 5: Download and install on your Android phone
  - When the build shows a GREEN checkmark, click on that run.
  - Scroll down to the bottom section called "Artifacts".
  - Click "Wayfinder-APK" to download the ZIP file.
  - Unzip it to get "Wayfinder-debug.apk".
  - Send it to your Android phone (or open GitHub directly on
    your phone to download it).
  - Tap the .apk file -> if Android asks, allow "Install unknown
    apps" for your browser/file manager -> tap "Install".
  - Open "Wayfinder" and turn on TalkBack to explore!

----------------------------------------------------------------
5. TIPS FOR TESTING WITH TALKBACK
----------------------------------------------------------------
  - Swipe right / left to move focus element by element.
  - Double-tap to activate buttons, links, checkboxes, switches.
  - On Home cards or Inbox messages, swipe up or down (TalkBack
    Actions menu) to test Custom Accessibility Actions!
  - On Sliders (Video seek, Audio volume, Pace, Budget), swipe
    up/down to adjust values.
  - Try turning on Settings -> "Stronger contrast" and
    "Dark theme", plus Android Display -> Font Size (Largest)
    to test low-vision scaling and readability.

================================================================
