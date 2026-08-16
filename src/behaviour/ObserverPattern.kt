package behaviour

// Subject (Observable)
class NewsPublisher {
    private val observers = mutableListOf<Observer>()

    fun addObserver(observer: Observer) = observers.add(observer)
    fun removeObserver(observer: Observer) = observers.remove(observer)

    fun publishNews(news: String) {
        println("Publisher: $news")
        observers.forEach { it.update(news) }
    }
}

// Observer Interface
interface Observer {
    fun update(news: String)
}

// Concrete Observers
class EmailSubscriber : Observer {
    override fun update(news: String) {
        println("Email received: $news")
    }
}

class SmsSubscriber : Observer {
    override fun update(news: String) {
        println("SMS received: $news")
    }
}

// Usage
fun main() {
    val publisher = NewsPublisher()
    val email = EmailSubscriber()
    val sms = SmsSubscriber()

    publisher.addObserver(email)
    publisher.addObserver(sms)

    publisher.publishNews("Breaking News: Kotlin Observer Pattern!")
}
