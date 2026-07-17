package com.example.smarthouseapp.data.api

import com.example.smarthouseapp.data.model.ApiResponse
import com.example.smarthouseapp.data.model.DeviceUsageLogResponse
import com.example.smarthouseapp.data.model.PageResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface HistoryApi {
    @GET("logs/myLogs")
    suspend fun getMyLogs(
        @Query("pageNo") pageNo: Int,
        @Query("pageSize") pageSize: Int
    ): ApiResponse<PageResponse<DeviceUsageLogResponse>>
}
