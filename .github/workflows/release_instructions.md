## What's changed?
{COMMITS}

## How to use this FishyAPI release in your project

### Maven
```xml
<repositories>
  <repository>
    <id>fishy-releases</id>
    <url>https://repo.jadanaryby.pl/repository/fishy-releases/</url>
  </repository>
</repositories>

<dependency>
  <groupId>off.szymon</groupId>
  <artifactId>fishy-api</artifactId>
  <version>{VERSION}</version>
</dependency>
```

### Gradle (Groovy)
```groovy
repositories {
    maven { url "https://repo.jadanaryby.pl/repository/fishy-releases/" }
}

dependencies {
    implementation "off.szymon:fishy-api:{VERSION}"
}
```

### Gradle (Kotlin DSL)
```kotlin
repositories {
    maven { url = uri("https://repo.jadanaryby.pl/repository/fishy-releases/") }
}

dependencies {
    implementation("off.szymon:fishy-api:{VERSION}")
}
```
