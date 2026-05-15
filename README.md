# SmartStore AI Companion

SmartStore AI Companion is a portfolio-grade Android retail shopping app that demonstrates how an enterprise grocery platform could combine mobile commerce, aisle-aware store navigation, offline cart persistence, and AI-assisted recommendations.

The project is intentionally built with fake/local data so it can be reviewed, cloned, and run without API keys, Firebase setup, or backend services.

## Problem Statement

Modern shoppers expect fast product discovery, accurate in-store location guidance, personalized recommendations, and a cart that works even when store connectivity is poor. Retail teams also need an architecture that can evolve from prototype data to real services without rewriting the app.

## Solution Overview

SmartStore AI Companion provides a polished retail shopping flow:

- Browse a fake product catalog with category filters and search.
- View premium product detail pages with aisle, shelf, rating, nutrition, and inventory metadata.
- Add products to an offline Room-backed smart cart.
- Generate fake AI recommendations based on cart tags, ratings, deals, and product metadata.
- Simulate a barcode scanner flow that is ready for CameraX and ML Kit.
- View an optimized aisle route based on cart contents.
- Manage local profile, preferences, and settings.

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- Clean Architecture package structure
- Hilt dependency injection
- Navigation Compose
- Coroutines, Flow, and StateFlow
- Room
- Retrofit-ready API boundary
- CameraX-ready scanner dependency setup
- Gradle Kotlin DSL
- Target SDK 35

## Architecture

```text
com.smartstore.aicompanion
├── core
│   ├── common              # UiState and integration roadmap
│   ├── di                  # Hilt database, repository, network modules
│   ├── navigation          # Route contracts and bottom destinations
│   └── theme               # Material 3 color and typography system
├── data
│   ├── ai                  # Fake AI recommendation engine and OpenAI boundary
│   ├── local               # Room DAO, entity, database
│   ├── remote              # Retrofit API and DTO placeholders
│   ├── repository          # Data implementations
│   └── sample              # Fake product dataset
├── domain
│   ├── model               # Product, CartItem, UserProfile, route models
│   ├── repository          # Repository contracts
│   └── usecase             # Store aisle route generation
└── presentation
    ├── cart
    ├── components          # Reusable retail UI components
    ├── details
    ├── home
    ├── login
    ├── navigation
    ├── products
    ├── profile
    └── scanner
```

## App Flow

```text
Splash -> Login -> Home
                  ├── Products -> Product Details -> Smart Cart
                  ├── Scanner Placeholder
                  ├── Store Aisle Navigation
                  └── Profile and Settings
```

All primary screens are reachable through Navigation Compose. Home, Products, Scanner, Aisles, and Profile are available from bottom navigation. Product details and cart are routed as focused task screens.

## Feature Breakdown

### Home Dashboard

- Retail-style dashboard with cart metrics, trip total, deal count, and AI recommendation banner.
- Featured deal carousel.
- Basket-aware recommendation list.
- Loading and error state handling through sealed `UiState`.

### Product Listing

- Adaptive Compose grid for phones and larger screens.
- Search by product name, brand, and tags.
- Category filter chips.
- Empty state with clear-filter action.
- Premium reusable product cards.

### Product Details

- Scroll-safe layout for small screens.
- Product metadata: aisle, shelf, stock, rating, category, deal status, nutrition score.
- AI basket-fit banner showing recommendation signals.
- Add-to-cart action wired to Room-backed cart repository.

### Smart Cart

- Room-backed offline cart.
- Quantity increase, decrease, remove, and clear actions.
- Subtotal and estimated savings metrics.
- Empty state and continue-shopping flow.

### Scanner Placeholder

- CameraX-ready screen structure.
- Simulated scan action for portfolio review.
- TODO boundary for CameraX PreviewView, ML Kit barcode parsing, runtime permissions, and product lookup.

### Store Navigation

- Cart-aware route use case.
- Generates route steps from cart product aisles.
- Includes a polished route visualization placeholder for future indoor positioning.

### Profile and Settings

- Fake user profile, loyalty tier, points, and preferences.
- Toggleable local settings.
- TODO boundaries for Firebase Auth, Firestore profile sync, consent storage, and analytics.

## AI Recommendation Design

The current recommendation engine is intentionally local and deterministic:

1. It reads products currently in the cart.
2. It extracts product tags from cart items.
3. It scores candidate products by shared tags.
4. It boosts deals and high ratings.
5. It returns a small ranked list for the dashboard.

This keeps the app runnable without external services while preserving a clean integration boundary for OpenAI or a secured backend recommendation service.

Future AI integration point:

- `data/ai/OpenAiRecommendationGateway.kt`
- `data/ai/FakeRecommendationEngine.kt`
- `domain/repository/RecommendationRepository.kt`

## Offline Cart Design

The cart is stored locally with Room:

- `CartItemEntity`
- `CartDao`
- `SmartStoreDatabase`
- `OfflineCartRepository`

The repository maps local cart entities back to fake catalog products. This mirrors a production approach where cart state can work offline and later sync to Firebase, REST, or GraphQL services.

## CameraX Scanner Integration

CameraX dependencies are included and the scanner package is structured for a future implementation:

- Add `PreviewView` inside the scanner screen.
- Request camera permission.
- Bind CameraX preview and image analysis use cases.
- Use ML Kit barcode scanning or a custom analyzer.
- Resolve scanned barcodes through product lookup.
- Add scanned products to the smart cart.

## Screenshots

Add screenshots or animated GIFs here after running the app:

```text
docs/screenshots/home.png
docs/screenshots/products.png
docs/screenshots/details.png
docs/screenshots/cart.png
docs/screenshots/scanner.png
docs/screenshots/navigation.png
docs/screenshots/profile.png
```

## Future Roadmap

- Firebase Auth for real sign-in.
- Firestore user profiles, preferences, and loyalty data.
- Cloud-synced cart and saved shopping lists.
- OpenAI-backed recommendation service through a secure backend.
- GraphQL product catalog with pagination, facets, and store inventory.
- CameraX and ML Kit barcode scanning.
- Indoor positioning and real store map routing.
- Unit tests for repositories and use cases.
- Compose UI tests for navigation and cart flows.
- CI build workflow for GitHub Actions.

## Interview Talking Points

- Clean separation between domain contracts and data implementations.
- Room-backed offline cart demonstrates practical local-first architecture.
- Fake AI engine shows explainable ranking while leaving a safe OpenAI integration boundary.
- Navigation routes are centralized and strongly named.
- Hilt modules isolate database, repository, and network setup.
- Compose UI uses reusable components for product cards, banners, metrics, empty states, and errors.
- The app is intentionally service-ready without requiring credentials for portfolio review.

## Setup

1. Open the project in Android Studio.
2. Confirm Android SDK 35 is installed.
3. Sync Gradle.
4. Run the `app` configuration on an emulator or device.

Build from the command line:

```powershell
gradlew.bat assembleDebug
```

If the Gradle wrapper is not available in your local copy, use Android Studio's Gradle runner or generate a wrapper with a compatible Gradle version.

## Current Status

- Uses fake/local product and profile data.
- Builds as a debug Android app.
- No API keys required.
- Ready for Firebase, OpenAI, GraphQL, CameraX, and cloud sync integrations.
