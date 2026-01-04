// Contract interface
interface  ONoteContract {
    interface View{
        fun displayResult(result: String)
    }

    interface Logic{
        fun handleEvent(event: ViewEvent)
    }
}

sealed class ViewEvent {
    object OnStart : ViewEvent()
}

sealed class NoteResult{
    object Error : NoteResult()
    data class Success(val note: String) : NoteResult()
}

//Repository
interface ONoteRepository {
    fun getNotes(): NoteResult
}


class NoteView(val logic: ONoteContract.Logic): ONoteContract.View{
    override fun displayResult(result: String) {
        println(result)
    }

    fun clickEvent() = logic.handleEvent(ViewEvent.OnStart)
}

class NoteLogic : ONoteContract.Logic {

    lateinit var repository: ONoteRepository
    lateinit var view: ONoteContract.View

    override fun handleEvent(event: ViewEvent) {
        when (event) {
            is ViewEvent.OnStart -> getData()
        }
    }

    fun getData(){
        val result = repository.getNotes()
        when(result){
            is NoteResult.Success -> view.displayResult(result.note)
            is NoteResult.Error -> view.displayResult(GENERIC_ERROR)
        }
    }
}

const val GENERIC_ERROR = "An error has occurred."

class NoteRepositoryImpl(
    val localDataBase: ONoteRepository,
    val remoteDatabase: ONoteRepository
) : ONoteRepository {
    override fun getNotes(): NoteResult {
        val remoteResult = remoteDatabase.getNotes()
        when(remoteResult){
            is NoteResult.Success -> return remoteResult
            is NoteResult.Error -> return localDataBase.getNotes()
        }
    }
}

object LocalNoteRepositoryImpl: ONoteRepository {
    override fun getNotes(): NoteResult = NoteResult.Success("Effort and Patience(Local).")
}

object RemoteNoteRepositoryImpl: ONoteRepository {
    override fun getNotes(): NoteResult = NoteResult.Error
//    override fun getNotes(): NoteResult = NoteResult.Success("Effort and Patience(Remote).")
}

//Application Container
//!. Create the different things in this program
//2. Bind the different things together
//3. Set the program in motion


fun main(args: Array<String>) {
    val data = NoteRepositoryImpl(LocalNoteRepositoryImpl, RemoteNoteRepositoryImpl)
    val logic = NoteLogic()
    val view = NoteView(logic)

    logic.repository = data
    logic.view = view

    view.clickEvent()
}