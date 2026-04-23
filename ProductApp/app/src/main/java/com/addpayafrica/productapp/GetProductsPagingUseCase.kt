package com.addpayafrica.productapp

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// GetProductsPagingUseCase.kt
class GetProductsPagingUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(
        groupId: String,
        params: ProductPagingSource.SearchParams
    ): Flow<PagingData<Product>> =
        repository.getProductsPaging(groupId, params)
}