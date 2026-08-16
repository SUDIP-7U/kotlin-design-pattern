package creational

// Product
data class House(
    val walls: String?,
    val roof: String?,
    val floor: String?
)

// Builder
class HouseBuilder {
    private var walls: String? = null
    private var roof: String? = null
    private var floor: String? = null

    fun setWalls(walls: String) = apply { this.walls = walls }

    fun setRoof(roof: String) = apply { this.roof = roof }

    fun setFloor(floor: String) = apply { this.floor = floor }

    fun build(): House {
        return House(walls, roof, floor)
    }
}

// Client
fun main() {
    val house = HouseBuilder()
        .setWalls("Brick Walls")
        .setRoof("Concrete Roof")
        .setFloor("Wooden Floor")
        .build()

    println(house)
}
