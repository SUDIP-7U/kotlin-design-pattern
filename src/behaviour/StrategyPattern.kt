package behaviour

// Strategy interface
interface PaymentStrategy {
    fun pay(amount: Double)
}

// Concrete Strategies
class CreditCardPayment : PaymentStrategy {
    override fun pay(amount: Double) {
        println("Paid $amount using Credit Card")
    }
}

class PayPalPayment : PaymentStrategy {
    override fun pay(amount: Double) {
        println("Paid $amount using PayPal")
    }
}

// Context
class ShoppingCart(private var strategy: PaymentStrategy) {
    fun checkout(amount: Double) {
        strategy.pay(amount)
    }

    fun setStrategy(newStrategy: PaymentStrategy) {
        strategy = newStrategy
    }
}

// Usage
fun main() {
    val cart = ShoppingCart(CreditCardPayment())
    cart.checkout(100.0)   // Paid 100.0 using Credit Card

    cart.setStrategy(PayPalPayment())
    cart.checkout(200.0)   // Paid 200.0 using PayPal
}
