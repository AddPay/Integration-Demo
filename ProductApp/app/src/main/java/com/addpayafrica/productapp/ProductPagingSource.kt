package com.addpayafrica.productapp

import androidx.paging.PagingSource
import androidx.paging.PagingState

// ProductPagingSource.kt
class ProductPagingSource(
    private val apiService: ApiService,
    private val groupId: String,
    private val searchParams: SearchParams
) : PagingSource<Int, Product>() {

    data class SearchParams(
        val search: String? = null,
        val startDate: String? = null,
        val endDate: String? = null,
        val state: String? = null,
        val sortBy: String? = null,
        val orderBy: String? = null,
        val perPage: Int? = null,
        val contractId: String? = null
    )

    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        val page = params.key ?: 1
        return try {
            val response = apiService.getProducts(
                groupId = groupId,
                page = page,
                limit = params.loadSize,
                search = searchParams.search,
                startDate = searchParams.startDate,
                endDate = searchParams.endDate,
                state = searchParams.state,
                sortBy = searchParams.sortBy,
                orderBy = searchParams.orderBy,
                perPage = searchParams.perPage,
                contractId = searchParams.contractId
            )

            val nextKey = if (response.data.size < response.limit) null else page + 1
            val prevKey = if (page == 1) null else page - 1

            LoadResult.Page(
                data = response.data,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}