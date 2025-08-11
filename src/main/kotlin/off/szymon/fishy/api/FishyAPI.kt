package off.szymon.fishy.api

import net.kyori.adventure.text.Component
import off.szymon.fishy.api.file.FishyYamlFile
import off.szymon.fishy.api.messenger.FishyYamlMessenger
import java.nio.file.Path

class FishyAPI {

    init {
        val exampleYaml = FishyYamlFile("fishy.yml", Path.of("config"))
        val exampleMessenger = FishyYamlMessenger(exampleYaml, Component.text("[PREFIX]"))
    }

}