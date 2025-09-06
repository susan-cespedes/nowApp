package com.susan.nowapp.features.olvidepass.domain.usecase


import com.susan.nowapp.features.olvidepass.domain.model.OlvidepassModel
import com.susan.nowapp.features.olvidepass.domain.repository.OlvidepassRepository
import com.susan.nowapp.navigation.Screen
import kotlinx.coroutines.flow.Flow

class OlvidepassUseCase(private val repository: OlvidepassRepository) {
    fun sendRecovery(email: String): Flow<Result<OlvidepassModel>> {
        return repository.getOlvidepass(email)
    }
}