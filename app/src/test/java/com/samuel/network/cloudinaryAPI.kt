package com.samuel.network

import com.samuel.models.CloudinaryResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface CloudinaryApi {
    @Multipart
    @POST("v1_1/dgm2zgwll/image/upload") // replace dgm2zgwll with your cloud name
    suspend fun uploadImage(
        @Part file: MultipartBody.Part,
        @Part("upload_preset") uploadPresent: RequestBody
    ): Response<CloudinaryResponse>
}
