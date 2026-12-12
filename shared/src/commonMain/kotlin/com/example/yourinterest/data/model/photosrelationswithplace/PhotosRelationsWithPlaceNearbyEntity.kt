package com.example.yourinterest.data.model.photosrelationswithplace

import kotlinx.serialization.Serializable


@Serializable
data class PlacesNearbyEntity(
    val results: List<PlacesNearbyResultResponse>

)

@Serializable
data class PlacesNearbyResultResponse(
    val fsq_place_id: String,
    val latitude: Double,
    val longitude: Double,
    val distance: Int? = null,
    val location: Location,
    val name: String,
    val categories: List<Category> = emptyList()
)

@Serializable
data class Category(
    val name: String,
    val icon: Icon
)

@Serializable
data class  Icon(
    val prefix: String,
    val suffix: String
)

@Serializable
data class  Location(
    val formatted_address: String
)
