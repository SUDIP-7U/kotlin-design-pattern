package behaviour

// Command interface
interface Command {
    fun execute()
}

// Concrete Commands
class SaveCommand : Command {
    override fun execute() = println("File Saved!")
}

class DeleteCommand : Command {
    override fun execute() = println("File Deleted!")
}

// Invoker
class Button(private val command: Command) {
    fun click() = command.execute()
}

// Usage
fun main() {
    val saveButton = Button(SaveCommand())
    val deleteButton = Button(DeleteCommand())

    saveButton.click()   // Output: File Saved!
    deleteButton.click() // Output: File Deleted!
}
