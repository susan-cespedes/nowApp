package com.susan.nowapp.features.login.domain.repository

import com.susan.nowapp.features.login.domain.model.LoginRequest
import com.susan.nowapp.features.login.domain.model.LoginResponse
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    fun login(request: LoginRequest): Flow<Result<LoginResponse>>
}