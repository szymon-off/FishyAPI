package off.szymon.fishy.api.file

/**
 * Represents a file-like object in the Fishy API.
 * Provides methods to save, reload, and update the file's content.
 */
interface FishyFile {

    /**
     * Saves the current state of the file.
     */
    fun save()

    /**
     * Reloads the file, refreshing its state from the source.
     */
    fun reload()

    /**
     * Sets a key-value pair in the file and saves the changes immediately after.
     *
     * @param key The key to be updated or added.
     * @param value The value to be associated with the key.
     */
    fun setAndSave(key: String, value: Any)

}