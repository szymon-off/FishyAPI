package off.szymon.fishy.api.io

interface FishyFile {

    fun save()
    fun reload()
    fun setAndSave(key: String, value: Any)

}