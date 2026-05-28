# Media Content Apps - SIT305 Task 5.1C

## Overview

This Android application was developed for SIT305 Credit Task 5.1C. The project contains two mini applications inside one Android Studio project: a Sports News Feed App and an iStream Personal Video Playlist App.

The purpose of the project is to demonstrate media and content handling in Android using a single activity structure, fragments, RecyclerViews, Room database storage, user authentication, local playlists, bookmarks, and embedded YouTube playback.

The app opens with a launcher screen where the user can choose between the Sports News Feed App and the iStream Playlist App.

## Features

### Sports News Feed App

- Display a home screen using Fragment navigation
- Show Featured Matches in a horizontal RecyclerView
- Show Latest Sports News in a vertical RecyclerView
- Display hardcoded dummy sports news data
- Filter stories by sport category or search text
- Open a detail screen when a featured match or news story is tapped
- Show a large image area, title, category, and description on the detail screen
- Display related stories at the bottom of the detail screen using another RecyclerView
- Save favourite stories using a Bookmark button
- Store bookmarked stories locally using Room database
- View saved stories in a dedicated Bookmarked Stories fragment
- Remove existing bookmarks from the detail screen

### iStream Personal Video Playlist App

- Provide a login screen with username and password fields
- Provide a sign-up screen with full name, username, password, and confirm password fields
- Store user accounts locally using Room database
- Validate login details against stored Room database records
- Keep the logged-in user session using SharedPreferences
- Provide a home screen for entering a YouTube video URL
- Play valid YouTube URLs using a WebView iframe embed
- Handle invalid YouTube URLs with Toast error messages
- Save YouTube URLs to the logged-in user's playlist
- Store each user's playlist separately using Room database
- Display the current user's saved playlist items in a RecyclerView
- Allow saved playlist URLs to be tapped and loaded back into the player screen
- Provide logout buttons on the home and playlist screens

## Technologies Used

- Kotlin
- Android Studio
- XML layouts
- Single Activity Architecture
- Android Fragments
- RecyclerView
- Material Components
- Room database
- Room DAO, Entity, and Database classes
- Kotlin coroutines
- LifecycleScope
- SharedPreferences
- WebView
- YouTube iframe embed
- Toast messages

## App Screens

### Launcher Screen

The launcher screen is the first screen shown when the app starts. It contains two main buttons:

- Sports News Feed App
- iStream Playlist App

This keeps both required subtasks inside the same Android project while still separating their flows clearly.

### Sports News Home Screen

The Sports News home screen displays a search/filter bar, quick category buttons, a horizontal RecyclerView for Featured Matches, and a vertical RecyclerView for Latest Sports News.

The user can filter the news list by typing a category or keyword into the search bar. The app also provides quick filter buttons for common categories such as Football, Basketball, and Cricket.

### Sports Detail Screen

The Sports Detail screen opens when the user taps a featured match or latest news story. It displays a large image placeholder, the story category, title, and description.

The screen also includes a Bookmark button. If the story is not already bookmarked, tapping the button saves it to the Room database. If the story is already bookmarked, the button changes to Remove Bookmark and removes the saved story.

At the bottom of the screen, related stories are displayed using another vertical RecyclerView.

### Bookmarked Stories Screen

The Bookmarked Stories screen displays stories saved by the user. These bookmarks are stored locally using Room database.

Each bookmarked story can be tapped to reopen the detail screen. If no stories have been saved, the screen shows an empty message.

### iStream Login Screen

The iStream Login screen allows the user to enter a username and password. The app validates these details against the local Room database.

If the login details are correct, the user's details are saved into SharedPreferences and the app opens the iStream home screen. If the login details are incorrect, an error message is displayed.

### iStream Sign-Up Screen

The Sign-Up screen collects the user's full name, username, password, and confirm password. The app checks that all fields are filled in and that the password and confirm password values match.

The account is then saved to the local Room database. Usernames are stored as unique values so the same username cannot be registered twice.

### iStream Home Screen

The iStream Home screen allows the logged-in user to enter a YouTube video URL. The Play button validates the URL and loads the video into a WebView using an iframe embed.

The Add to Playlist button saves the entered URL to the logged-in user's playlist in the Room database. The My Playlist button opens the playlist screen. The Logout button clears the current session and returns the user to the login screen.

### My Playlist Screen

The My Playlist screen displays all saved YouTube URLs for the currently logged-in user. Each playlist item is shown in a RecyclerView.

When the user taps a saved URL, the app returns to the iStream Home screen and loads that selected video into the player. Since playlist records are linked to the logged-in user's user ID, one user's saved videos are kept separate from another user's playlist.

## App Data

### Sports News Data

The sports news stories are stored as hardcoded dummy data inside the app. Each story contains:

- story ID
- title
- sport category
- description
- image colour value used for the placeholder image area

This keeps the news feed simple while still demonstrating RecyclerView lists, fragment navigation, search/filtering, details, related stories, and local bookmarking.

### Room Database Data

The app uses Room database for local storage. The database stores:

- bookmarked sports stories
- registered iStream users
- saved YouTube playlist URLs

Playlist items are linked to the logged-in user's user ID, which ensures each user only sees their own saved playlist.

## Key Kotlin Files

### MainActivity.kt

Hosts the single activity used by the app. It loads the LauncherFragment into the fragment container when the app starts.

### LauncherFragment.kt

Displays the starting screen with buttons for opening the Sports News Feed App or the iStream Playlist App.

### SportsHomeFragment.kt

Controls the Sports News home screen. It sets up the Featured Matches and Latest Sports News RecyclerViews, handles filtering, and opens the story detail screen when an item is selected.

### SportsDetailFragment.kt

Displays a selected sports story in detail. It shows the story image area, category, title, description, related stories, and bookmark controls.

### BookmarksFragment.kt

Loads saved bookmark records from Room database and displays them in a RecyclerView.

### NewsAdapter.kt

RecyclerView adapter used to display standard sports news story cards.

### FeaturedMatchAdapter.kt

RecyclerView adapter used to display the horizontal Featured Matches list.

### NewsItem.kt

Data class used to represent sports news stories inside the app.

### SportsData.kt

Contains the hardcoded dummy sports news stories and helper functions for retrieving stories and related stories.

### LoginFragment.kt

Handles the iStream login screen. It validates username and password values against the Room database and saves the logged-in session when authentication succeeds.

### SignUpFragment.kt

Handles new account creation for iStream. It validates user input and stores new user records in the Room database.

### StreamHomeFragment.kt

Controls the iStream home screen. It validates YouTube URLs, loads videos into the WebView, saves URLs to the user's playlist, opens the playlist screen, and handles logout.

### PlaylistFragment.kt

Loads and displays the logged-in user's saved YouTube playlist items. Tapping a saved URL returns to the home screen and plays that video.

### PlaylistAdapter.kt

RecyclerView adapter used to display saved YouTube playlist URLs.

### YoutubeHelper.kt

Provides helper functions for extracting YouTube video IDs from supported URL formats and generating the iframe HTML used by the WebView player.

### SessionManager.kt

Uses SharedPreferences to store and clear the currently logged-in user's session details.

### AppDatabase.kt

Defines the Room database used by the app. It includes DAOs for bookmarks, users, and playlist items.

### BookmarkEntity.kt / BookmarkDao.kt

Defines and manages bookmarked sports story records in the local Room database.

### UserEntity.kt / UserDao.kt

Defines and manages registered iStream user accounts in the local Room database.

### PlaylistEntity.kt / PlaylistDao.kt

Defines and manages saved YouTube playlist items for each logged-in user.

## How to Run

1. Open the project in Android Studio.
2. Allow Gradle to sync.
3. Select an emulator or physical Android device.
4. Click Run.
5. On the launcher screen, choose either Sports News Feed App or iStream Playlist App.
6. Test the required features in each section of the app.

## Testing Flow

### Sports News Feed App Testing

The Sports News Feed App can be tested using the following flow:

1. Open the app.
2. Tap Sports News Feed App on the launcher screen.
3. Confirm that the Featured Matches horizontal RecyclerView appears.
4. Confirm that the Latest Sports News vertical RecyclerView appears.
5. Tap a featured match or latest news story.
6. Confirm that the detail screen opens.
7. Confirm that the detail screen shows the story image area, category, title, and description.
8. Confirm that related stories appear at the bottom of the detail screen.
9. Return to the Sports News home screen.
10. Use the search bar or category buttons to filter the news list.
11. Confirm that the list updates based on the selected category or search term.
12. Open a story and tap Bookmark Story.
13. Return to the Sports News home screen.
14. Tap View Bookmarked Stories.
15. Confirm that the bookmarked story appears.
16. Tap the bookmarked story to reopen the detail screen.
17. Tap Remove Bookmark.
18. Return to the bookmarks screen and confirm the story is no longer saved.

### iStream App Testing

The iStream app can be tested using the following flow:

1. Open the app.
2. Tap iStream Playlist App on the launcher screen.
3. Tap Sign Up.
4. Enter a full name, username, password, and confirm password.
5. Tap Create Account.
6. Return to the login screen.
7. Enter the created username and password.
8. Tap Login.
9. Confirm that the iStream home screen opens.
10. Enter a valid YouTube URL.
11. Tap Play.
12. Confirm that the YouTube video loads in the WebView player.
13. Tap Add to Playlist.
14. Tap My Playlist.
15. Confirm that the saved URL appears in the playlist.
16. Tap the saved URL.
17. Confirm that the app returns to the home screen and loads the selected video.
18. Enter invalid text into the YouTube URL field.
19. Tap Play and confirm that an invalid URL message appears.
20. Tap Logout.
21. Confirm that the app returns to the login screen.

## Notes

This project uses hardcoded sports news data because the task focuses on Android UI structure, RecyclerViews, Fragments, Room database storage, authentication, local playlists, and media playback rather than live network news data.