package com.frcoding.kioskapp.data.repository

import com.frcoding.kioskapp.data.remote.graphql.GraphQlService
import com.frcoding.kioskapp.data.util.Constants.MERCHANT_ID
import com.frcoding.kioskapp.data.util.NetworkResult
import com.frcoding.kioskapp.domain.model.Menu
import com.frcoding.kioskapp.domain.model.Merchant
import com.frcoding.kioskapp.domain.repository.MerchantRepository
import com.frcoding.kioskapp.domain.util.Result

class MerchantRepositoryImpl(
    private val graphQlService: GraphQlService
): MerchantRepository {
    override suspend fun getMerchant(): Result<Merchant> {
        return when (val result = graphQlService.getMerchant(MERCHANT_ID)) {
            is NetworkResult.Success -> {
                Result.Success(result.data)
            }

            is NetworkResult.Error ->
                Result.Error(result.message)
        }
    }

    override suspend fun getMenus(): Result<List<Menu>> {
        return when (val result = graphQlService.getMenus(MERCHANT_ID)) {
            is NetworkResult.Success -> {
                Result.Success(result.data)
            }

            is NetworkResult.Error ->
                Result.Error(result.message)
        }
    }
}