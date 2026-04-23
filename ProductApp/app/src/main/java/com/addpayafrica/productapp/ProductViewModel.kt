package com.addpayafrica.productapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

// ProductViewModel.kt
@HiltViewModel
class ProductViewModel @Inject constructor(
    private val getProductsPagingUseCase: GetProductsPagingUseCase
) : ViewModel() {

    private val _searchParams = MutableStateFlow(ProductPagingSource.SearchParams())
    private val _groupId = MutableStateFlow("9c712511-0e50-4838-a69c-90a1dd113445") // from screenshot

    val products: StateFlow<PagingData<Product>> = _searchParams
        .flatMapLatest { params ->
            getProductsPagingUseCase(_groupId.value, params)
        }
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    fun updateSearch(query: String) {
        _searchParams.value = _searchParams.value.copy(search = query)
    }

    fun updateDateRange(start: String, end: String) {
        _searchParams.value = _searchParams.value.copy(startDate = start, endDate = end)
    }

    // ... other filters
}