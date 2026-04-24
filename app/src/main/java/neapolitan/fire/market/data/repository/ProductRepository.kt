package neapolitan.fire.market.data.repository

import neapolitan.fire.market.data.model.Product
import neapolitan.fire.market.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Caputo Pizzeria '00' Flour",
            description = "The gold standard of Neapolitan pizza flour. Stone-milled from select soft wheat, Caputo Pizzeria delivers an elastic, strong dough with outstanding extensibility. Ideal for long fermentation at room temperature, producing an airy, leopard-spotted crust true to the Naples tradition.",
            category = ProductCategory.FLOUR_AND_BASE,
            price = 5.99,
            imageUrl = "https://pizzapro.in/cdn/shop/files/25-pizzeria-piena.jpg?v=1751880512",
        ),
        Product(
            id = 2,
            title = "San Marzano DOP Crushed Tomatoes",
            description = "Grown in the volcanic soil at the foot of Mount Vesuvius, these San Marzano tomatoes carry the coveted DOP certification. Hand-picked at peak ripeness, they are lightly crushed and preserved with just a pinch of sea salt, delivering a naturally sweet, low-acid sauce base beloved by Neapolitan pizzaiolos worldwide.",
            category = ProductCategory.TOMATO_SAUCES,
            price = 4.49,
            imageUrl = "https://laz-img-sg.alicdn.com/p/d0a1cabfa2cf03ed22624c5242c47e76.jpg",
        ),
        Product(
            id = 3,
            title = "De Cecco Bronze-Die Spaghetti",
            description = "Crafted from 100% durum wheat semolina and drawn through traditional bronze dies, De Cecco Spaghetti has a pleasantly rough surface that clings to every sauce. Slow-dried at low temperature to preserve the wheat's natural flavour and al dente bite. A staple of the Italian Sunday table.",
            category = ProductCategory.FLOUR_AND_BASE,
            price = 3.99,
            imageUrl = "https://cdn.dsmcdn.com/ty1816/prod/QC_PREP/20260129/12/4e7d4c5d-0390-3d6b-a79b-09481364aa9d/1_org_zoom.jpg",
        ),
        Product(
            id = 4,
            title = "Mutti Passata Rustica",
            description = "Mutti's Passata Rustica is made exclusively from Italian tomatoes pressed the same day they are harvested. A coarser, chunkier texture than standard passata gives this sauce a robust, home-made character. Perfect for a quick spaghetti al pomodoro or as the base for a slow-simmered ragù.",
            category = ProductCategory.TOMATO_SAUCES,
            price = 3.49,
            imageUrl = "https://media.houra.fr/ART-IMG-XL/83/05/8005110630583-1.jpg",
        ),
        Product(
            id = 5,
            title = "Frantoio Muraglia Extra Virgin Olive Oil",
            description = "Cold-pressed within hours of harvest at the Muraglia estate in Puglia, this award-winning extra virgin olive oil carries notes of fresh-cut grass, green almond, and a peppery Apulian finish. Packaged in a hand-decorated ceramic bottle, it is as beautiful on the table as it is drizzled over bruschetta or a wood-fired pizza.",
            category = ProductCategory.ITALIAN_SNACKS,
            price = 18.99,
            imageUrl = "https://intlloft.com/cdn/shop/files/muraglia_intense_WHITE.jpg?v=1769111679&width=1920",
        ),
        Product(
            id = 6,
            title = "Parmigiano Reggiano DOP 24-Month",
            description = "Aged for a full 24 months in the cellars of a small Emilian dairy, this wheel-cut Parmigiano Reggiano is richly granular with complex notes of toasted hazelnut and dried fruit. Each block is supplied with its authentic DOP fire-mark. Grate generously over pasta or enjoy in shards with a drizzle of aged balsamic.",
            category = ProductCategory.CHEESE_AND_DAIRY,
            price = 12.99,
            imageUrl = "https://m.media-amazon.com/images/I/71Rf-jzyqRL.jpg",
        ),
        Product(
            id = 7,
            title = "Neapolitan Pizza Night Box",
            description = "Everything you need for an authentic pizza serata at home: one kilogram of Caputo '00' flour, a 400 g tin of San Marzano DOP tomatoes, a block of Fior di Latte mozzarella, a bottle of Muraglia olive oil, and a small jar of dried Sicilian oregano. Serves four. Instructions written by a certified Associazione Verace Pizza Napoletana pizzaiolo.",
            category = ProductCategory.GIFT_SETS,
            price = 24.99,
            imageUrl = "https://i.pinimg.com/originals/65/1f/c0/651fc0f651905f708a7f3b56977c4392.jpg",
        ),
        Product(
            id = 8,
            title = "Taralli Pugliesi al Finocchietto",
            description = "These ring-shaped snacks from Puglia are made with extra virgin olive oil and wild fennel seeds, then briefly poached before baking to achieve their signature crisp, crumbly bite. Wonderful alongside an aperitivo of Campari soda or simply broken into a caprese salad as a rustic crouton alternative.",
            category = ProductCategory.ITALIAN_SNACKS,
            price = 5.49,
            imageUrl = "https://i.pinimg.com/originals/33/67/1c/33671c92dd6b70b58f8ac86008db9276.jpg",
        ),
        Product(
            id = 9,
            title = "Croccantini Crackers with Sea Salt",
            description = "Ultra-thin, extra-crunchy flatbread crackers baked with Sicilian sea salt and a hint of rosemary. A perfect carrier for the finest Italian cheeses and cured meats. Made by an artisan bakery in Campania using only stone-ground flour, cold-pressed olive oil, and natural sea salt — nothing more.",
            category = ProductCategory.ITALIAN_SNACKS,
            price = 4.99,
            imageUrl = "https://img.thrivemarket.com/store/full/8/1/810571031316_1_1_1.jpg",
        ),
        Product(
            id = 10,
            title = "Aranciata Rossa San Pellegrino",
            description = "Crafted by San Pellegrino since 1932, Aranciata Rossa combines sparkling mineral water with the bittersweet juice of blood oranges from Sicily. Its vivid ruby colour and perfectly balanced sweetness make it the quintessential Italian afternoon refreshment. Served ice-cold alongside a slice of pizza bianca, it is pure Mediterranean pleasure.",
            category = ProductCategory.BEVERAGES,
            price = 3.99,
            imageUrl = "https://denmak.com.mk/wp-content/uploads/2020/10/SAN-PELLEGRINO-CRVEN-PORTOKAL.jpg",
        ),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}
