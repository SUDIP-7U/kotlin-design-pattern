
//https://youtu.be/pSx6yb1QLdk?si=JsjqFTak-X5v-w7y
// we had still the essense of state pattern
enum class UserState(
    val signup: (User, String) -> Unit,
    val verifyEmail: (User, String) -> Unit,
    val viewContent: () -> Unit,
    val viewProfile: (User) -> Unit,
    val editProfile: (User, String) -> Unit,
) {

    ANONYMOUS(
        signup = { user, email ->
            println("Anonymous signing up with $email")
            user.email = email
            user.state = UNVERIFIED
        },
        verifyEmail = { _, _ -> println("Anonymous cannot verify email") },
        viewContent = { println("Anonymous can only view public content") },
        viewProfile = { println("Anonymous cannot view profiles") },
        editProfile = { _, _ -> println("Anonymous cannot edit profile") }
    ),

    UNVERIFIED(
        signup = { _, _ -> println("Already signed up as Unverified user") },
        verifyEmail = { user, token ->
            println("Email verified with token: $token")
            user.state = AUTHENTICATED
        },
        viewContent = { println("Unverified user can view limited content") },
        viewProfile = { user -> println("Unverified user can view profile of ${user.email}") },
        editProfile = { user, newEmail ->
            println("Unverified user can edit limited profile fields")
            user.email = newEmail
        }
    ),

    AUTHENTICATED(
        signup = { _, _ -> println("Already authenticated, signup not needed") },
        verifyEmail = { _, _ -> println("Authenticated user email already verified") },
        viewContent = { println("Authenticated user can view all content") },
        viewProfile = { user -> println("Authenticated user viewing profile of ${user.email}") },
        editProfile = { user, newEmail ->
            println("Authenticated user editing full profile with $newEmail")
            user.email = newEmail
        }
    )
}


class User(var email: String? = null, var state: UserState = UserState.ANONYMOUS) {

    fun signup(email: String) = state.signup(this, email)

    fun verifyEmail(token: String) = state.verifyEmail(this, token)

    fun viewContent() = state.viewContent()

    fun viewProfile() = state.viewProfile(this)

    fun editProfile(newEmail: String) = state.editProfile(this, newEmail)
}


fun main() {
    val user = User()

    user.viewContent()
    // Anonymous can only view public content

    user.signup("sudip@example.com")
    user.viewProfile()
    // Unverified user can view profile of sudip@example.com

    user.verifyEmail("token123")
    user.viewContent()
    // Authenticated user can view all content

    user.editProfile("new_sudip@example.com")
    user.viewProfile()
    // Authenticated user viewing profile of new_sudip@example.com
}
