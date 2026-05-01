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

class NOFRServiceDetailsViewModel(
    private val serviceRepository: NOFRServiceRepository,
) : ViewModel() {
    private val _serviceState = MutableStateFlow<NOFRDataUiState<ServiceModel>>(NOFRDataUiState.Initial)
    val serviceState: StateFlow<NOFRDataUiState<ServiceModel>>
        get() = _serviceState.asStateFlow()

    fun observeServiceById(id: Int){
        viewModelScope.launch {
            serviceRepository.observeById(id).collect { service ->
                _serviceState.update {
                    NOFRDataUiState.from(service)
                }
            }
        }
    }
}