package com.oneclick.poster.network

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

data class SiteInfoResponse(
    val site_name: String,
    val site_url: String,
    val site_logo: String,
    val site_icon: String,
    val primary_color: String
)

data class CategoryModel(
    val id: Int,
    val name: String,
    val slug: String
)

data class MediaUploadResponse(
    val media_id: Int,
    val url: String
)

data class CreatePostRequest(
    val title: String,
    val content: String,
    val category_id: Int,
    val featured_media_id: Int,
    val status: String
)

data class CreatePostResponse(
    val post_id: Int,
    val post_url: String,
    val status: String,
    val message: String
)

interface WordPressApiService {
    @GET("wp-json/oneclick/v1/site-info")
    suspend fun getSiteInfo(): Response<SiteInfoResponse>

    @GET("wp-json/oneclick/v1/categories")
    suspend fun getCategories(): Response<List<CategoryModel>>

    @Multipart
    @POST("wp-json/oneclick/v1/upload-media")
    suspend fun uploadMedia(
        @Part file: MultipartBody.Part
    ): Response<MediaUploadResponse>

    @POST("wp-json/oneclick/v1/create-post")
    suspend fun createPost(
        @Body request: CreatePostRequest
    ): Response<CreatePostResponse>
}
