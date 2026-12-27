# FishyAPI

A small Kotlin/Java library I use in my Minecraft plugins, like [vMessage](https://github.com/szymon-off/vMessage). It handles config files (on top of [Configurate](https://github.com/SpongePowered/Configurate)) and sending [MiniMessage](https://docs.advntr.dev/minimessage/) messages with placeholders. It works on anything that uses [Adventure](https://docs.advntr.dev/), like Velocity and Paper.

It isn't 1.0 yet, so things can still change between versions.

## Adding it

You need Java 17 or newer.

```kotlin
repositories {
    maven("https://repo.szymonoff.me/repository/maven-public/")
}

dependencies {
    implementation("off.szymon:fishy-api:<version>")
}
```

Shade and relocate it, so it doesn't clash with other plugins using a different version. Velocity and Paper already come with Adventure, so exclude `net.kyori` there.

Versions like `0.9.5+eaab114a` are snapshots: the last release plus the commit they were built from.

## Config files

`FishySerializedConfigurateFile` loads a file into a class and saves it back. The file is created with the defaults on first start, and options you add later are written into existing files.

```kotlin
@ConfigSerializable
class MyConfig {
    @Comment("Shown to players when they join")
    var welcome = "<green>Welcome!"
}

val config = FishySerializedConfigurateFile(
    "config.yml", dataDirectory, { YamlConfigurationLoader.builder() }, MyConfig::class.java
)

config.tree.welcome // read
config.load()       // reload from disk
config.save()       // write changes to tree back to disk
```

`FishyConfigurateFile` is the same without the class, if you'd rather work with nodes. Both take any Configurate loader, not just YAML.

## Messages

`FishyMessenger` sends MiniMessage strings to an audience, with an optional prefix. Placeholders are filled in by a `MessageParser`:

```kotlin
val messenger = FishyMessenger(Component.text("[MyPlugin] "))

messenger.sendMessage(player, $$"Hi $player$!", PlaceholderParser($$"$player$" to player.username))
```

`MultiParser` runs several parsers in order. `FishyFileMessenger` reads its messages from a config file.

Placeholder values are parsed as MiniMessage too, so escape anything a player typed before passing it in.

## Building from source

```bash
./gradlew build
```

The jar ends up in `build/libs/`.

## License

GPL-3.0, the full text is in [LICENSE.md](LICENSE.md). Plugins that include FishyAPI have to be GPL-3.0 compatible too.
