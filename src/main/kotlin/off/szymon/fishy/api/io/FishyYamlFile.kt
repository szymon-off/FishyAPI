package off.szymon.fishy.api.io

import org.simpleyaml.configuration.file.YamlConfiguration
import java.io.File
import java.nio.file.Path

@Suppress("unused")
class FishyYamlFile(val fileName: String, path: Path) : YamlConfiguration(), FishyFile {

    val file: File = path.resolve(fileName).toFile()

    constructor(fileName: String, path: Path, resource: String) : this(fileName, path) {
        if (!file.exists()) {
            javaClass.classLoader.getResourceAsStream(resource)?.use { stream ->
                file.parentFile.mkdirs()
                file.outputStream().use { outputStream ->
                    stream.copyTo(outputStream)
                }
            } ?: throw IllegalArgumentException("Resource $resource not found")
        }
        load(file)
    }

    init {
        if (!file.exists()) {
            file.parentFile.mkdirs()
            file.createNewFile()
        }
        load(file)
    }

    override fun save() {
        save(file)
    }

    override fun setAndSave(key: String, value: Any) {
        set(key, value)
        save()
    }

    override fun reload() {
        load(file)
    }

}