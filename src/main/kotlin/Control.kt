fun retrieveData(networkConnected: Boolean): String {
    if (networkConnected) {
        return CloudStorage.getRemoteData()
    }else {
        return DeviceStorage.getLocalData()
    }
}

object DeviceStorage {
    // single expression
    fun getLocalData() = ""
}
object CloudStorage {
    // single expression
    fun getRemoteData() = ""
}