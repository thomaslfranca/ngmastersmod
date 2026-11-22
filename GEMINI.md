# Gemini Project Overview: Tabela Periódica Mod

This document provides a comprehensive overview of the "Tabela Periódica Mod" for Minecraft, intended to be used as a quick-reference guide for future AI-assisted development.

## Project Overview

The "Tabela Periódica Mod" is a [Minecraft Java Edition](https://www.minecraft.net/en-us/store/minecraft-java-pc) mod built with the [Fabric toolchain](https://fabricmc.net/). The mod's primary function is to add a vast number of new ores to the game, corresponding to the metallic elements of the periodic table. The rarity of these ores is based on their real-world abundance in the Earth's crust, providing a unique and educational gameplay experience.

The mod is written in Java and uses the Gradle build system with Fabric Loom. It dynamically generates items, blocks, and world generation rules for each element, making it highly scalable and easy to maintain.

### Key Technologies

*   **Language:** Java 17
*   **Build Tool:** Gradle with Fabric Loom
*   **Minecraft Version:** 1.20.1
*   **Mod Loader:** Fabric
*   **Core Libraries:**
    *   Fabric API

## Building and Running

The project can be built and run using the included Gradle wrapper (`gradlew`).

### Building the Mod

To compile the mod and create the `.jar` file, run the following command from the project root:

```bash
./gradlew build
```

The compiled `.jar` file will be located in the `build/libs/` directory.

### Running the Development Environment

To launch the Minecraft client with the mod loaded for development and testing, use the following command:

```bash
./gradlew runClient
```

## Development Conventions

The project follows standard Java and Fabric modding conventions.

### Code Style

The code is well-structured and follows standard Java naming conventions. It makes extensive use of static initializers and maps to manage the large amount of data required for the periodic table elements.

### Mod Structure

The mod's source code is organized into the following packages:

*   `com.ngmasters.ngmastersmod`: The main package, containing the mod's entry point.
*   `com.ngmasters.ngmastersmod.element`: Contains the `PeriodicTable` and `ElementData` classes, which define the properties of each element.
*   `com.ngmasters.ngmastersmod.item`:  Handles the registration of all the mod's items.
*   `com.ngmasters.ngmastersmod.block`: Handles the registration of all the mod's blocks.
*   `com.ngmasters.ngmastersmod.world.gen`: Manages the world generation of the new ores.

### Data Management

The core of the mod's data is managed in the `PeriodicTable.java` file. This file contains a large static map of all the elements, their properties, and their real-world abundance. This centralized approach makes it easy to add, remove, or modify elements without having to change code in multiple places.

### Adding New Elements

To add a new element to the mod, you simply need to add a new entry to the `ELEMENTS` map in `PeriodicTable.java`. The mod's dynamic registration system will automatically create all the necessary items, blocks, and world generation rules for the new element.

## External Assets

### Textures Directory
There is an external directory containing textures that are manually created and added incrementally. This directory is located at:
`textures_true/` (na raiz do projeto; `scripts/sync_textures.py` copia para `src/main/resources` a cada build)

Structure:
*   `ingot/`: Contains textures for ingots (e.g., `[element]_ingot.png`).
*   `ore/`: Contains textures for ore blocks (e.g., `[element]_ore.png`).
*   `raw/`: Contains textures for raw ores (e.g., `raw_[element].png` or `raw_[element]_ore.png`).

These textures serve as the source for the mod's visual assets and should be referenced when adding new textures to the mod.