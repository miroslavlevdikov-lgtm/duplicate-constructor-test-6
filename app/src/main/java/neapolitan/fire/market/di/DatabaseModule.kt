package neapolitan.fire.market.di

import androidx.room.Room
import neapolitan.fire.market.data.database.NPLFRDatabase
import org.koin.dsl.module

private const val DB_NAME = "nplfr_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = NPLFRDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<NPLFRDatabase>().cartItemDao() }

    single { get<NPLFRDatabase>().orderDao() }
}