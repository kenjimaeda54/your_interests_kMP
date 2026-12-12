package com.example.yourinterest.data.repository

import com.example.yourinterest.data.client.SearchPlacesByQueryClient
import com.example.yourinterest.data.model.photosrelationswithplace.PhotoPlacesModel
import com.example.yourinterest.data.model.photosrelationswithplace.PhotosPlacesWithRelationNearbyModel
import com.example.yourinterest.data.model.photosrelationswithplace.toPlacesNearbyModel
import com.example.yourinterest.util.DataOrException
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class SearchPlacesByQueryRepository : KoinComponent {
    private val clientSearchPlacesByQuery: SearchPlacesByQueryClient by inject()

    suspend fun fetchPlacesByQuery(
        query: String,
        latitude: Double,
        longitude: Double
    ): DataOrException<List<PhotosPlacesWithRelationNearbyModel>, Exception, Boolean> {
        val result = clientSearchPlacesByQuery.fetchPlacesByQuery(
            query = query,
            latitude = latitude,
            longitude = longitude
        )
        if (result.data != null) {
            if (result.data.results.isEmpty()) {
                return DataOrException(data = listOf(), exception = null, isLoading = false)
            }
            val iconPLacesNearby = result.data.results.map { place ->
                val placeModel = place.toPlacesNearbyModel()
                PhotosPlacesWithRelationNearbyModel(
                    places = placeModel,
                    photoPlacesModel = PhotoPlacesModel(id = placeModel.fsqId, icon = placeModel.icon),
                    fsqId = placeModel.fsqId
                )
            }
            return DataOrException(data = iconPLacesNearby, exception = null, isLoading = false)
        }

        return DataOrException(data = null, exception = null, isLoading = false)
    }
}
