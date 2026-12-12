package com.example.yourinterest.data.repository

import com.example.yourinterest.data.client.PlacesNearbyClient
import com.example.yourinterest.data.model.photosrelationswithplace.PhotoPlacesModel
import com.example.yourinterest.data.model.photosrelationswithplace.PhotosPlacesWithRelationNearbyModel
import com.example.yourinterest.data.model.photosrelationswithplace.toPlacesNearbyModel
import com.example.yourinterest.util.DataOrException
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject


class PlacesNearbyRepository : KoinComponent {
    private val clientPlacesNearby: PlacesNearbyClient by inject()


    suspend fun fetchPlacesNearby(
        latitude: Double,
        longitude: Double
    ): DataOrException<List<PhotosPlacesWithRelationNearbyModel>, Exception, Boolean> {
        val result =
            clientPlacesNearby.fetchPlacesNearby(latitude = latitude, longitude = longitude)
        if (result.data != null) {
            if (result.data.results.isEmpty()) {
                return DataOrException(data = listOf(), exception = null, isLoading = false)
            }
            val iconCategory = result.data.results.map { place ->
                val placeModel = place.toPlacesNearbyModel()
                PhotosPlacesWithRelationNearbyModel(
                    places = placeModel,
                    photoPlacesModel = PhotoPlacesModel(id = placeModel.fsqId, icon = placeModel.icon),
                    fsqId = placeModel.fsqId
                )
            }
            return DataOrException(data = iconCategory, exception = null, isLoading = false)
        }
        return DataOrException(data = null, exception = result.exception, isLoading = false)
    }
}
