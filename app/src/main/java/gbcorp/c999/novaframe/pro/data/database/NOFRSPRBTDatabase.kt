package gbcorp.c999.novaframe.pro.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c999.novaframe.pro.data.dao.BookingDao
import gbcorp.c999.novaframe.pro.data.database.converter.Converters
import gbcorp.c999.novaframe.pro.data.entity.NOFRBookingEntity

@Database(
    entities = [NOFRBookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NOFRSPRBTDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

