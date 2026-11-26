# Homework 1 - Energex-Lite

This application simulates an energy market data platform that handles 6 types of data streams at a 15-minute resolution (96 intervals per day). It reads a list of JSON commands (`startImport`, `stopImport`, `import`, `patch`, `get`), validates incoming entries, stores them in memory, and outputs the corresponding JSON responses.

## Architecture and OOP Concepts

The project is organized inside the `opcom` package, splitting responsibilities across a few main components:

### 1. Data Modeling and Polymorphic Validation
* **`MarketTimePoint`** is an abstract base class holding the common fields (`interval`, `intervalIndex`) and declaring two abstract methods: `validate(Double previousValue)` and `hasData()`.
* The 6 concrete subclasses (`DamPriceTimePoint`, `DamPricePredictionTimePoint`, `GridLoadTimePoint`, `GridLoadPredictionTimePoint`, `ImbalancePriceTimePoint`, `ImbalanceVolumeTimePoint`) are marked `final` and implement their own validation rules. This avoids having a single large `switch` statement with all business rules inside the ingestion logic.
* For Jackson serialization, `@JsonInclude(JsonInclude.Include.NON_NULL)` is used on the base class, and `@JsonIgnore` is placed on `reservesRequiredMW` (in the `GridLoad` classes) because the field is needed during validation but must not appear in the output JSON.

### 2. Data Repository (`MarketDataRepository`)
* **`MarketDataRepository`** defines the storage interface (`select`, `insert`, `update`, `getDayDocument`, `clear`), implemented in memory by **`MemoryMarketDataRepository`**.
* Internally, it uses an `EnumMap<DataTypes, TreeMap<String, MarketDayDocument<?>>>`. `EnumMap` gives fast lookup by data type, while `TreeMap` keeps ISO date keys (`yyyy-MM-dd`) sorted chronologically, making range queries (`subMap`) straightforward and efficient.

### 3. Templates and Simulation Clock
* **`TemplateLoader`** reads the JSON files from the `template/` directory using Jackson's `JavaType`, initializing each new day with its metadata and 96 empty (`null`) slots.
* **`SimulationClock`** tracks the current simulation timestamp, counts elapsed ticks (1 tick = 1 minute), and maintains the `importActive` state.
* **`MarketTimeUtils`** is a `final` utility class with a `private` constructor, holding time constants and static helpers to convert between `intervalIndex` (1..96) and the `"HH:MM - HH:MM"` format.

### 4. Commands and Output Events
* **Command hierarchy (`MarketCommand`)**: command execution is split into `IngestCommand` (handling `import` and `patch`) and `GetCommand` (handling `target`, `LATEST`, and `start`/`end` range queries). **`EnergexSim`** acts only as the main coordinator that advances the clock, delegates to the right command, and serializes the resulting events.
* **Output hierarchy (`OutputEvent`)**: instead of manually building `ObjectNode` objects inside the business logic, commands produce typed event objects (`IngestWarningEvent`, `GetSuccessEvent`, `GetWarningEvent`, `GetErrorEvent`, along with the `DayDataOutput` record). At the end of `run()`, `EnergexSim` converts them directly into the output `ArrayNode` via `mapper.valueToTree(...)`.

## Design Evolution

During initial prototyping, most of the logic (validation, repository updates, `get` queries, and JSON building) was placed inside a single large simulator class. While it passed basic tests, it became hard to follow, made edge cases harder to debug (such as overwriting a previously valid interval with an invalid one on `import`, or crossing midnight from `23:45` to `00:00` the next day), and underused polymorphism.

To fix this, the code was refactored step by step: moving validation into the `MarketTimePoint` subclasses, loading daily structures from `template/` via `TemplateLoader`, separating output formatting into the `OutputEvent` hierarchy, and extracting command logic into `MarketCommand`.

## Key Implementation Decisions
* **Decoupled validation:** `MarketTimePoint.validate(Double previousValue)` receives the previous valid value as a parameter instead of injecting `MarketDataRepository` into the model classes, keeping the data models independent of storage.
* **Slot-based daily storage:** Initializing each day with 96 empty slots from `template/` allows `O(1)` updates by `intervalIndex - 1` and clean handling of invalid `import` entries (resetting the slot to empty) without re-sorting lists.
* **Midnight boundary:** Range queries ending at `00:00` on a subsequent day exclude the next day's document, and interval `96` maps `23:45 - 00:00` cleanly to the end of the current day.

## Use of AI Tools

During development, an AI assistant was used as a guide for structuring the project and refactoring:
* discussing OOP design options (splitting the initial simulator into `MarketCommand`, `OutputEvent`, `SimulationClock`, and polymorphic validation);
* clarifying Jackson details (using `@JsonIgnore`, `@JsonInclude`, and deserializing generic types with `JavaType`);
* troubleshooting edge cases in tests and resolving Checkstyle warnings.

All components were integrated, tested, and committed incrementally after reviewing and understanding each change.
