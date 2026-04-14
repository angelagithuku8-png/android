package com.samuel.models

data class CloudinaryResponse(
    val url: String?=null,
    var secure_url: String?=null,
    var public_id: String?=null,
    var version: Int?=null,
    var width: Int?=null,
    var height: Int?=null,
    var format: String?=null,
    var resource_type: String?=null,
    var created_at: String?=null,
)