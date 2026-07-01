# Fishy API

Fishy API is a Kotlin/Java library providing simple YAML file management and flexible message handling for Minecraft plugins. It is designed for use with PaperMC server software (such as Paper and Velocity), leveraging the [Adventure](https://docs.advntr.dev/) and [MiniMessage](https://docs.advntr.dev/minimessage/) APIs for modern chat formatting.

## Features

- **YAML File Management**  
  Use `FishyConfigurateFile` for easy loading, saving, and modifying YAML files.  
  - Ensures file existence and auto-creation.
  - Supports loading from resources.
  - Simple methods for saving, reloading, and updating values.

- **Message Handling**  
  Use `FishyMessenger` and `FishyFileMessenger` for sending formatted messages to audiences.  
  - Supports MiniMessage formatting.
  - Prefix support for consistent message styling.
  - Message parsing and escaping.
  - Load messages from YAML files for easy localization.

## Usage

> For snapshot builds, check the [wiki](https://github.com/szymon-off/fishyapi/wiki).

### Maven

Add the following to your `pom.xml`:

```xml
<repository>
    <id>fishy-releases</id>
    <url>https://repo.jadanaryby.pl/repository/fishy-releases/</url>
</repository>

<dependency>
    <groupId>off.szymon.fishy.api</groupId>
    <artifactId>FishyAPI</artifactId>
    <version>1.0.0</version> <!-- Replace with the latest version -->
</dependency>
```

### Gradle Groovy

```groovy
repositories {
    maven { url 'https://repo.jadanaryby.pl/repository/fishy-releases/' }
}

dependencies {
    implementation 'off.szymon.fishy.api:FishyAPI:1.0.0' // Replace with the latest version
}
```

### Gradle Kotlin DSL

```kotlin
repositories {
    maven { url = uri("https://repo.jadanaryby.pl/repository/fishy-releases/") }
}

dependencies {
    implementation("off.szymon.fishy.api:FishyAPI:1.0.0") // Replace with the latest version
}
```