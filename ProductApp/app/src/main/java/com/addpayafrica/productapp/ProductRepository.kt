package com.addpayafrica.productapp

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

// ProductRepository.kt
interface ProductRepository {
    fun getProductsPaging(
        groupId: String,
        searchParams: ProductPagingSource.SearchParams
    ): Flow<PagingData<Product>>
}

@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : ProductRepository {

    override fun getProductsPaging(
        groupId: String,
        searchParams: ProductPagingSource.SearchParams
    ): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                enablePlaceholders = false,
                initialLoadSize = 10
            ),
            pagingSourceFactory = {
                ProductPagingSource(apiService, groupId, searchParams)
            }
        ).flow
    }
}