package neapolitan.fire.market.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import neapolitan.fire.market.data.dao.CartItemDao
import neapolitan.fire.market.data.dao.OrderDao
import neapolitan.fire.market.data.database.converter.Converters
import neapolitan.fire.market.data.entity.CartItemEntity
import neapolitan.fire.market.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NPLFRDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}