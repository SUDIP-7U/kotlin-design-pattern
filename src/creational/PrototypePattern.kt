package creational

data class Document(var text: String) {
    fun clone(): Document = this.copy()
}

fun main() {
    val original = Document("Hello Kotlin")
    val copy = original.clone()
    copy.text = "Hello Design Patterns"

    println(original.text) // Hello Kotlin
    println(copy.text)     // Hello Design Patterns
}
