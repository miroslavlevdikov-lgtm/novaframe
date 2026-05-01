package gbcorp.c999.novaframe.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c999.novaframe.pro.data.model.ServiceModel
import gbcorp.c999.novaframe.pro.data.repository.NOFRServiceRepository
import gbcorp.c999.novaframe.pro.ui.state.NOFRDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NOFRServiceViewModel(
    private val serviceRepository: NOFRServiceRepository
) : ViewModel() {
    private val _servicesState =
        MutableStateFlow<NOFRDataUiState<List<ServiceModel>>>(NOFRDataUiState.Initial)
    val servicesState: StateFlow<NOFRDataUiState<List<ServiceModel>>>
        get() = _servicesState.asStateFlow()

    init {
        observeServices()
    }

    private fun observeServices() {
        viewModelScope.launch {
            serviceRepository.observeAll().collect { services ->
                _servicesState.update {
                    NOFRDataUiState.from(services)
                }
            }
        }
    }
}