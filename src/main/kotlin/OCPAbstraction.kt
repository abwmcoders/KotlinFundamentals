//Abstarction example
//class NoteListView: View(){
//
//}
//class NoteDetailView: View(){
//
//}
//class LoginView: View(){
//
//}
//
//abstract class View {
//    fun showMessage(msg: String) = println(msg)
//}


class NoteListView{

}
class NoteDetailView{

}
class LoginView{

}
//<Receiver.function name()>
fun Any.showMessage(msg: String) = println(msg)


fun main(args: Array<String>) {
    val list = NoteListView()
    val detailView = NoteDetailView()
    val login = LoginView()

    list.showMessage("Open")
    detailView.showMessage("Open")
    login.showMessage("Extension")



}

