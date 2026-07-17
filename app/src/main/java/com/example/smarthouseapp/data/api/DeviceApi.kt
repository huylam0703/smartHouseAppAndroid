package com.example.smarthouseapp.data.api

import com.example.smarthouseapp.data.model.ApiResponse
import com.example.smarthouseapp.data.model.DeviceControlRequest
import com.example.smarthouseapp.data.model.DeviceControlResponse
import com.example.smarthouseapp.data.model.DeviceResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface DeviceApi {
    @GET("devices")
    suspend fun getDevices(): ApiResponse<List<DeviceResponse>>

    @POST("devices/code/{deviceCode}/control")
    suspend fun controlDevice(
        @Path("deviceCode") deviceCode: String,
        @Body request: DeviceControlRequest
    ): ApiResponse<DeviceControlResponse>
}
