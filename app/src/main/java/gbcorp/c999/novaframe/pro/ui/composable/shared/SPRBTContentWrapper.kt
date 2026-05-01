package gbcorp.c999.novaframe.pro.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import gbcorp.c999.novaframe.pro.ui.state.NOFRDataUiState

@Composable
fun <T> SPRBTContentWrapper(
    modifier: Modifier = Modifier,
    dataState: NOFRDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is NOFRDataUiState.Populated -> {
                dataPopulated()
            }

            NOFRDataUiState.Empty -> {
                dataEmpty()
            }

            NOFRDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}