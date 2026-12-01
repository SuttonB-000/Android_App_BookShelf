# BookShelf Roadmap

This plan follows the [Android Bookshelf codelab](https://developer.android.com/codelabs/basic-android-kotlin-compose-bookshelf). The current app is still the Compose starter screen (`MainActivity.kt` with a greeting); the network, book models, repository, ViewModel, and bookshelf UI have not been added yet.

## Goal

Build an Android app that searches Google Books, retrieves book details and cover thumbnails, and displays book titles and covers in a scrollable Compose grid. Keep networking and data access testable behind a repository. Add optional features only after the codelab path works end to end.

## Phases

### 1. Prepare the project

- [x] Establish package groups under `com.example.bookshelf`: `ui` (including `ui.theme` and `ui.screens`), `data.network`, `data.repository`, and `model`. Move the activity into `ui`.
- [x] Add Retrofit, Gson conversion, lifecycle ViewModel/Compose integration, coroutine test support, and Coil through the version catalog.
- [x] Add Internet permission to `AndroidManifest.xml`.
- [ ] Confirm the starter app builds and runs on an emulator.

### 2. Implement Google Books data access

- [ ] Define serializable/API models for volume search results and volume details, including volume ID, title, and thumbnail URL.
- [ ] Define a Retrofit service for searching volumes (`/volumes?q=...`) and fetching a volume by ID (`/volumes/{id}`).
- [ ] Create a repository interface and production network implementation; the running app should make real HTTP requests to the Google Books API through Retrofit. Fetch search IDs, then request each volume's details using coroutines.
- [ ] Normalize cover image links to HTTPS and safely handle missing titles or thumbnails.

### 3. Build the bookshelf experience

- [ ] Add a ViewModel that requests books and exposes observable loading, success, and error states.
- [ ] Replace the starter greeting with a Material 3 screen containing a responsive, scrollable book grid.
- [ ] Load cover art asynchronously with Coil `AsyncImage`; show placeholders or errors and book titles.
- [ ] Check layout behavior on phone and larger screens, plus empty results and network failure.

### 4. Verify and polish

- [ ] Provide a fake API service or data source for tests only, then test the repository without network access. These tests must not call Google Books; keep the real Retrofit service wired into the app's normal runtime path.
- [ ] Add ViewModel or Compose UI tests for state transitions and key screen content.
- [ ] Run `./gradlew testDebugUnitTest`, `./gradlew assembleDebug`, and device tests when an emulator is available.
- [ ] Review accessibility labels, image descriptions, loading feedback, and resource strings.

## Scope Decisions

Start with the codelab's search-driven grid and reliable loading/error behavior. Keep navigation, book detail screens, favorites, persistence, and pagination out of the first milestone; revisit them after the core flow is complete.
