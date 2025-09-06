package com.susan.nowapp.features.login.domain.usecase

import com.susan.nowapp.features.login.domain.model.LoginRequest
import com.susan.nowapp.features.login.domain.model.LoginResponse
import com.susan.nowapp.features.login.domain.repository.LoginRepository
import kotlinx.coroutines.flow.Flow

class LoginUseCase(
    private val loginRepository: LoginRepository
) {
    operator fun invoke(username: String, password: String): Flow<Result<LoginResponse>> {
        val request = LoginRequest(username, password)
        return loginRepository.login(request)
    }
}