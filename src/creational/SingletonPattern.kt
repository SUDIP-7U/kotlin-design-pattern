package creational

object DatabaseConnection {
    init { println("Database connected!") }
    fun query(sql: String) = println("Executing: $sql")
}

fun main() {
    DatabaseConnection.query("SELECT * FROM users")
    DatabaseConnection.query("SELECT * FROM orders")
}
