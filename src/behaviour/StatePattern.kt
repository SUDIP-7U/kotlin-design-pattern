package behaviour

// Define possible states
sealed class UIState {
    object Loading : UIState()
    data class Success(val data: String) : UIState()
    data class Error(val message: String) : UIState()
}

// Context class
class Screen {
    var state: UIState = UIState.Loading

    fun render() {
        when (state) {
            is UIState.Loading -> println("Loading...")
            is UIState.Success -> println("Data: ${(state as UIState.Success).data}")
            is UIState.Error -> println("Error: ${(state as UIState.Error).message}")
        }
    }
}

// Usage
fun main() {
    val screen = Screen()

    screen.state = UIState.Loading
    screen.render()

    screen.state = UIState.Success("User profile loaded")
    screen.render()

    screen.state = UIState.Error("Network failure")
    screen.render()
}
