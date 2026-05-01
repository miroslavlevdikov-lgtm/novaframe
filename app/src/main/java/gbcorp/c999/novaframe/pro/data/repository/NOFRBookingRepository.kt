package gbcorp.c999.novaframe.pro.data.repository

import gbcorp.c999.novaframe.pro.data.dao.BookingDao
import gbcorp.c999.novaframe.pro.data.entity.NOFRBookingEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class NOFRBookingRepository(
    private val bookingDao: BookingDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {
    fun observeAll(): Flow<List<NOFRBookingEntity>> {
        return bookingDao.observeAll()
    }

    suspend fun save(bookingEntity: NOFRBookingEntity) {
        return withContext(coroutineDispatcher) {
            bookingDao.save(bookingEntity)
        }
    }

    suspend fun deleteByBookingNumber(bookingNumber: String) {
        withContext(coroutineDispatcher) {
            bookingDao.deleteByBookingNumber(bookingNumber)
        }
    }
}