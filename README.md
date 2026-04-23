# Sports News Feed App

A modern Android application built using Java that demonstrates dynamic content handling, efficient list rendering, and local data persistence within a Single Activity Architecture.

## Key Features

- **Dynamic News Feed:** Displays top stories and latest sports news using multiple RecyclerViews.
- **Single Activity Architecture:** Utilizes Jetpack Navigation for seamless transitions between fragments.
- **Real-time Search:** Filter news items by sport category or title instantly as you type.
- **Local Bookmarks:** Save favorite stories locally using SharedPreferences and GSON for offline access.
- **Responsive UI:** Clean, modern design following the project wireframes with image loading optimized by Glide.

## Technologies Used

- **Language:** Java
- **Architecture:** Single Activity with Fragments
- **Navigation:** Jetpack Navigation Component
- **Image Loading:** [Glide](https://github.com/bumptech/glide)
- **Data Persistence:** SharedPreferences & [GSON](https://github.com/google/gson)
- **UI Components:** RecyclerView, Material Design 3, ViewBinding

## Project Structure & Key Files

### Navigation & UI
- **`MainActivity.java`**: The entry point and host for all fragments.
- **`nav_graph.xml`**: Defines the navigation paths (Home -> Detail -> Bookmarks).
- **`HomeFragment.java`**: Manages the main dashboard, search logic, and news categories.
- **`DetailFragment.java`**: Displays full story details and related news.
- **`BookmarksFragment.java`**: Shows the list of stories saved by the user.

### Adapters
- **`NewsAdapter.java`**: A reusable adapter for vertical news lists (Latest News, Related Stories, Bookmarks).
- **`FeaturedAdapter.java`**: A specialized horizontal adapter for the "Top Stories" section.

### Data & Logic
- **`NewsItem.java`**: The core data model (Parcelable for easy fragment communication).
- **`BookmarkManager.java`**: Handles the logic for saving, removing, and retrieving bookmarked items from local storage.
