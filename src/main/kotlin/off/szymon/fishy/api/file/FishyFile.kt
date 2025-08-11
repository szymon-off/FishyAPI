package off.szymon.fishy.api.file

interface FishyFile {

    fun save()
    fun reload()
    fun setAndSave(key: String, value: Any)

}