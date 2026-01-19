# Folios (Portfolio Tracker) App - Development Guide

## App Overview

A unified investment portfolio tracker that aggregates holdings across platforms and asset types. Real-time price updates for traded assets, manual entry for non-tradeable investments, and premium risk analysis features. Built with Kotlin Multiplatform.

## Project Structure

```
brief-3-portfolio-tracker/
├── composeApp/                    # Shared KMP module + Android app
│   ├── src/
│   │   ├── commonMain/kotlin/     # Shared Kotlin code
│   │   │   └── com/cooleymd/folios/
│   │   ├── commonTest/kotlin/     # Shared tests
│   │   ├── androidMain/kotlin/    # Android-specific
│   │   └── iosMain/kotlin/        # iOS-specific
│   └── build.gradle.kts
├── iosApp/                        # iOS app (SwiftUI)
├── backend/                       # Ktor server (sync, risk analysis)
├── specs/                         # Feature specifications
├── IMPLEMENTATION_PLAN.md         # Task tracking
└── loop.sh                        # Ralph loop orchestrator
```

## Tech Stack

### Shared (KMP)
- **SQLDelight** - Local database for assets, snapshots, price cache
- **Ktor Client** - Price APIs, backend communication
- **Kotlinx.serialization** - JSON parsing
- **Kotlinx.datetime** - Date handling for amortization
- **Kotlinx.coroutines** - Async operations, Flow
- **Koin** - Dependency injection

### Android
- **Jetpack Compose** - UI framework
- **Material 3** - Design system
- **WorkManager** - Background price updates

### iOS
- **SwiftUI** - UI framework
- **Swift Charts** - Performance charts
- **BackgroundTasks** - Background refresh

### Backend
- **Ktor Server** - REST API
- **PostgreSQL** - User data, ticker metadata
- **Price proxy** - Manages API keys for price services

## Commands

```bash
./gradlew build
./gradlew check
./gradlew :composeApp:installDebug
./gradlew clean build
```

## Architecture Patterns

### Code Organization
```
com.cooleymd.folios/
├── data/
│   ├── local/           # SQLDelight (Asset, PriceQuote, Snapshot)
│   ├── remote/
│   │   ├── alphavantage/ # Stock/ETF prices
│   │   ├── coingecko/    # Crypto prices
│   │   └── backend/      # Sync, risk analysis
│   └── repository/
├── domain/
│   ├── model/           # Asset, PriceQuote, RiskReport
│   ├── repository/
│   └── usecase/         # CalculatePortfolioValue, AnalyzeRisk
├── presentation/
│   ├── dashboard/       # Main dashboard
│   ├── holdings/        # Holdings list
│   ├── add/             # Add/edit asset
│   ├── detail/          # Asset detail
│   └── risk/            # Risk analysis (premium)
└── di/
```

### Key Domain Models
- **Asset**: id, type, name, ticker, quantity, purchasePrice, currentPrice
- **AssetType**: STOCK, ETF, CRYPTO, BOND, REAL_ESTATE, COMMODITY, CASH
- **FixedIncomeDetails**: principal, interestRate, maturityDate, paymentFrequency
- **PriceQuote**: ticker, price, timestamp, change24h
- **PortfolioSnapshot**: date, totalValue, breakdown
- **RiskReport**: diversificationScore, sectorExposure, warnings

## External APIs

### Alpha Vantage (Stocks/ETFs)
- `https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol={ticker}`
- Rate limit: 5 calls/min (free tier)

### CoinGecko (Crypto)
- `https://api.coingecko.com/api/v3/simple/price?ids={ids}&vs_currencies=usd`
- No API key required for basic usage

## Testing Strategy

- Unit tests for portfolio calculations
- Unit tests for price caching logic
- Unit tests for amortization schedule
- Repository tests with fake data sources
- Tests must pass: `./gradlew check`

## Dependencies to Add

```kotlin
// SQLDelight
sqldelight("app.cash.sqldelight:runtime:2.0.1")

// Ktor Client
implementation("io.ktor:ktor-client-core:2.3.7")

// Koin
implementation("io.insert-koin:koin-core:3.5.3")

// DateTime
implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.5.0")
```
