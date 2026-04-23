fun main() {
    val shop = Shop()

    while (true) {
        println("\n===== SHOP MENU =====")
        println("1. Add Product")
        println("2. List Products")
        println("3. Buy Product")
        println("4. Remove Product")
        println("5. Exit")
        print("Enter your choice: ")

        val choice = readln().toIntOrNull()

        when (choice) {
            1 -> {
                print("Enter product name: ")
                val name = readln()

                print("Enter price: ")
                val price = readln().toDoubleOrNull()

                print("Enter quantity: ")
                val quantity = readln().toIntOrNull()

                if (price != null && quantity != null) {
                    shop.addProduct(name, price, quantity)
                } else {
                    println("Invalid input!")
                }
            }

            2 -> shop.listProducts()

            3 -> {
                print("Enter product ID: ")
                val id = readln().toIntOrNull()

                print("Enter quantity: ")
                val qty = readln().toIntOrNull()

                if (id != null && qty != null) {
                    shop.buyProduct(id, qty)
                } else {
                    println("Invalid input!")
                }
            }

            4-> {
                println("Enter product ID to remove: ")
                val id = readln().toIntOrNull()
                if (id != null) {
                    shop.removeProduct(id)
                } else {
                    println("Invalid input!")
                }
            }

            5 -> {
                println("Exiting program...")
                break
            }

            else -> println("Invalid choice! Try again.")
        }
    }
}

data class Product(
    val id: Int,
    var name: String,
    var price: Double,
    var quantity: Int
)

class 

class Shop {

    private val products = mutableListOf<Product>()
    private var nextId = 1 

    fun addProduct(name: String, price: Double, quantity: Int) {
        
        // Validation (important)
        if (price <= 0 || quantity < 0) {
            println("Invalid price or quantity!")
            return
        }

        val product = Product(
            id = nextId++,
            name = name,
            price = price,
            quantity = quantity
        )

        products.add(product)
        println("Product added successfully: $product")
    }

    fun listProducts() {
        if (products.isEmpty()) {
            println("No products available.")
            return
        }
        println("Available products:")
        for (product in products) {
            println("ID: ${product.id}, Name: ${product.name}, Price: ${product.price}, Quantity: ${product.quantity}")
        }
    }

    fun buyProduct(id: Int, quantity: Int) {
        val product = products.find { it.id == id }
        if (product == null) {
            println("Product not found!")
            return
        }
        if (quantity <= 0) {
            println("Invalid quantity!")
            return
        }
        if (product.quantity < quantity) {
            println("Not enough stock available!")
            return
        }
        product.quantity -= quantity
        println("Purchased $quantity of ${product.name}. Remaining stock: ${product.quantity}")
    }

    fun removeProduct(id: Int) {
        val product = products.find { it.id == id }
        if (product == null) {
            println("Product not found!")
            return
        }
        products.remove(product)
        println("Product removed successfully: ${product.name}")
    }
}