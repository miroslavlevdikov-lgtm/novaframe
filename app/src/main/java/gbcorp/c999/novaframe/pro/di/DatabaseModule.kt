package gbcorp.c999.novaframe.pro.di

import androidx.room.Room
import gbcorp.c999.novaframe.pro.data.database.NOFRSPRBTDatabase
import org.koin.dsl.module

private const val DB_NAME = "sprbt_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = NOFRSPRBTDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<NOFRSPRBTDatabase>().bookingDao()}

}