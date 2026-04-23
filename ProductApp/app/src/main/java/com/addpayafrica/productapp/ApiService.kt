package com.addpayafrica.productapp

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

        @GET("products/group/{group_id}")
        suspend fun getProducts(
            @Path("group_id") groupId: String,
            @Query("page") page: Int,
            @Query("limit") limit: Int = 10,
            @Query("search") search: String? = null,
            @Query("start_date") startDate: String? = null,
            @Query("end_date") endDate: String? = null,
            @Query("state") state: String? = null,
            @Query("sort_by") sortBy: String? = null,
            @Query("order_by") orderBy: String? = null,
            @Query("per_page") perPage: Int? = null,
            @Query("contract_id") contractId: String? = null,
        ): ProductResponse

}