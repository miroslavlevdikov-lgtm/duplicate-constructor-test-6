package neapolitan.fire.market.data.model

import androidx.annotation.StringRes
import neapolitan.fire.market.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    FLOUR_AND_BASE(R.string.category_flour_base),
    TOMATO_SAUCES(R.string.category_tomato_sauces),
    ITALIAN_SNACKS(R.string.category_italian_snacks),
    BEVERAGES(R.string.category_beverages),
    CHEESE_AND_DAIRY(R.string.category_cheese_dairy),
    GIFT_SETS(R.string.category_gift_sets),
}
