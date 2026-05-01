package gbcorp.c999.novaframe.pro.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import gbcorp.c999.novaframe.pro.data.entity.NOFRBookingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {

    @Query("SELECT * FROM bookings")
    fun observeAll(): Flow<List<NOFRBookingEntity>>

    @Query("SELECT * FROM bookings WHERE serviceId = :serviceId")
    fun observeByServiceId(serviceId: Int): Flow<NOFRBookingEntity?>

    @Query("SELECT * FROM bookings WHERE serviceId = :serviceId")
    suspend fun getByServiceId(serviceId: Int): NOFRBookingEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun save(bookingEntity: NOFRBookingEntity)

    @Query("DELETE FROM bookings WHERE booking_number = :bookingNumber")
    suspend fun deleteByBookingNumber(bookingNumber: String)
}