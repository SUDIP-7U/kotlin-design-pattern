package creational

// Product
interface Pizza {
    fun prepare(): String
}

// Concrete Products
class VegPizza : Pizza {
    override fun prepare() = "Preparing Veg Pizza 🍕"
}

class ChickenPizza : Pizza {
    override fun prepare() = "Preparing Chicken Pizza 🍗🍕"
}

// Creator
abstract class PizzaFactory {
    abstract fun createPizza(): Pizza
}

// Concrete Creators
class VegPizzaFactory : PizzaFactory() {
    override fun createPizza(): Pizza = VegPizza()
}

class ChickenPizzaFactory : PizzaFactory() {
    override fun createPizza(): Pizza = ChickenPizza()
}

// Client
fun main() {
    val vegFactory = VegPizzaFactory()
    println(vegFactory.createPizza().prepare())

    val chickenFactory = ChickenPizzaFactory()
    println(chickenFactory.createPizza().prepare())
}
