package com.example.yourinterest.data.repository

import com.example.yourinterest.data.client.DataBaseSapabaseClient
import com.example.yourinterest.data.local.UsersDBLocalSource
import com.example.yourinterest.data.model.user.UserEntityResponse
import com.example.yourinterest.data.model.user.UserModel
import com.example.yourinterest.data.model.user.toUserModel
import com.example.yourinterest.util.DataOrException
import io.github.jan.supabase.gotrue.auth
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class UserRepository : KoinComponent {
    private val clientSupabase: DataBaseSapabaseClient by inject()
    private val userLocalResource: UsersDBLocalSource by inject()


    suspend fun fetchUser(phone: String? = null): DataOrException<UserModel, Exception, Boolean> {
        val localUser = userLocalResource.getUser().data
        if (localUser != null) return DataOrException(data = localUser, exception = null, isLoading = false)
        clientSupabase.supabase.auth.awaitInitialization()
        val sessionPhone = phone ?: clientSupabase.supabase.auth.currentUserOrNull()?.phone
        if (sessionPhone != null) {
            val result = clientSupabase.fetchUser(sessionPhone)
            if (result.data != null) {
                val userModel = result.data.toUserModel()
                userLocalResource.insertUser(userModel)
                return DataOrException(data = userModel, exception = null, isLoading = false)
            }
            return DataOrException(data = null, exception = result.exception, isLoading = false)
        }
        return DataOrException(data = null, exception = null, isLoading = false)
    }


    suspend fun insertUser(user: UserEntityResponse): DataOrException<Boolean, Exception, Boolean> {
        userLocalResource.insertUser(user.toUserModel())
        return clientSupabase.insertUser(user)
    }
}