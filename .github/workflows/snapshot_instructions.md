## What's changed?
- {COMMIT_MSG}

## How to use this FishyAPI snapshot in your project

### Maven
```xml
<repositories>
  <repository>
    <id>fishy-snapshots</id>
    <url>https://repo.jadanaryby.pl/repository/fishy-snapshots/</url>
  </repository>
</repositories>


<dependency>
  <groupId>off.szymon.fishy.api</groupId>
  <artifactId>FishyAPI</artifactId>
  <version>{VERSION}</version>
</dependency>
```
### Gradle (Groovy)
```groovy
repositories {
    maven { url "https://repo.jadanaryby.pl/repository/fishy-snapshots/" }
}

dependencies {
    implementation "off.szymon.fishy.api:FishyAPI:{VERSION}"
}
```

### Gradle (Kotlin DSL)
```kotlin
repositories {
    maven { url = uri("https://repo.jadanaryby.pl/repository/fishy-snapshots/") }
}

dependencies {
    implementation("off.szymon.fishy.api:FishyAPI:{VERSION}")
}
```
