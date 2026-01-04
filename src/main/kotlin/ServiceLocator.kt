
class GetAccount {
    fun  execute(locator: ServiceLocator, id: String): ResultWrapper {
        val remoteResult = locator.remote.getAccounts(id)

        if (remoteResult is ResultWrapper.Success){
            return remoteResult
        }else {
            return locator.local.getAccounts(id)
        }
    }
}

class ServiceLocator (
    val local: IRepo,
    val remote: IRepo,
){

}

// Starter

class DependencyInjection {
    fun providerLocalRepo(): IRepo = LocalRepositoryImpl
    fun providerRemoteRepo(): IRepo = RemoteRepositoryImpl
}

data class Account(val id: String, val name: String, val avatar: String)

sealed class ResultWrapper{
    data class Success(val account: Account): ResultWrapper()
    data class Exception(val exception: String): ResultWrapper()
}

interface IRepo{
    fun getAccounts(id: String): ResultWrapper
}

object LocalRepositoryImpl: IRepo{
    override fun getAccounts(id: String): ResultWrapper = ResultWrapper.Success(Account("23133422", "Adams Helley", "https://en.wikipedia.org/wiki/Adams_Halley"))
}

object RemoteRepositoryImpl: IRepo{
    override fun getAccounts(id: String): ResultWrapper = ResultWrapper.Exception("No Network Connection")
}

fun main(args: Array<String>) {
    val provider = DependencyInjection()

    val result: ResultWrapper = GetAccount().execute(ServiceLocator(provider.providerLocalRepo(), provider.providerRemoteRepo()), "55453663")

    println(result.toString())
}

