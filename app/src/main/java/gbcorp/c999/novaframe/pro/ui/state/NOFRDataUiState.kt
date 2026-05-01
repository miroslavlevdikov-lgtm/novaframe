package gbcorp.c999.novaframe.pro.ui.state

sealed class NOFRDataUiState<out T> {

    object Initial : NOFRDataUiState<Nothing>()
    object Empty : NOFRDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : NOFRDataUiState<T>()

    companion object {
        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): NOFRDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}