package routes

sealed class Routes private constructor(val route: String) {
    object UserList : Routes("user_list")
    object AddUser : Routes("add_user")
}