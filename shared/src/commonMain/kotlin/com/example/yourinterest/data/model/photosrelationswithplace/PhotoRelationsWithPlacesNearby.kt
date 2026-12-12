package com.example.yourinterest.data.model.photosrelationswithplace


data class PlacesNearbyModel(
    val geocode: GeocodeModel,
    val address: String,
    val name: String,
    val distance: Int,
    val fsqId: String,
    val icon: String = ""
)



data class  GeocodeModel(
    val latitude: Double,
    val longitude: Double
)


fun PlacesNearbyResultResponse.toPlacesNearbyModel() = PlacesNearbyModel(
    fsqId = fsq_place_id,
    name = name,
    distance = distance ?: 0,
    geocode = GeocodeModel(
        latitude = latitude,
        longitude = longitude
    ),
    address = location.formatted_address,
    icon = categories.firstOrNull()?.let { "${it.icon.prefix}64${it.icon.suffix}" } ?: ""
)



data class PhotoPlacesModel(
    val id: String,
    val icon: String
)

data class  PhotosPlacesWithRelationNearbyModel(
    val photoPlacesModel: PhotoPlacesModel,
    val places: PlacesNearbyModel,
    val fsqId: String
)
