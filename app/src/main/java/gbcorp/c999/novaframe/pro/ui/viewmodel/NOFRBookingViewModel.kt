package gbcorp.c999.novaframe.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c999.novaframe.pro.data.repository.NOFRBookingRepository
import gbcorp.c999.novaframe.pro.data.repository.NOFRServiceRepository
import gbcorp.c999.novaframe.pro.ui.state.NOFRBookingUiState
import gbcorp.c999.novaframe.pro.ui.state.NOFRDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class NOFRBookingViewModel(
    private val bookingRepository: NOFRBookingRepository,
    private val serviceRepository: NOFRServiceRepository,
) : ViewModel() {
    private val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

    private val _bookingsState =
        MutableStateFlow<NOFRDataUiState<List<NOFRBookingUiState>>>(NOFRDataUiState.Initial)
    val bookingsState: StateFlow<NOFRDataUiState<List<NOFRBookingUiState>>>
        get() = _bookingsState.asStateFlow()

    init {
        observeBookings()
    }

    private fun observeBookings() {
        viewModelScope.launch {
            bookingRepository.observeAll().collect { bookings ->
                val mapped = bookings.mapNotNull { booking ->
                    serviceRepository.getById(booking.serviceId)?.let { service ->
                        NOFRBookingUiState(
                            serviceName = service.name,
                            bookingNumber = booking.bookingNumber,
                            customerFirstName = booking.customerFirstName,
                            customerLastName = booking.customerLastName,
                            timestamp = booking.timestamp.format(formatter)
                        )
                    }
                }

                _bookingsState.update {
                    NOFRDataUiState.from(mapped)
                }
            }
        }
    }

    fun cancelBooking(bookingNumber: String){
        viewModelScope.launch {
            bookingRepository.deleteByBookingNumber(bookingNumber)
        }
    }
}