package com.frcoding.kioskapp.data.remote.graphql

import com.apollographql.apollo.ApolloClient
import com.frcoding.kioskapp.data.remote.mappers.toDomain
import com.frcoding.kioskapp.data.util.NetworkResult
import com.frcoding.kioskapp.domain.model.Menu
import com.frcoding.kioskapp.domain.model.Merchant
import com.frcoding.kioskapp.graphql.MenusQuery
import com.frcoding.kioskapp.graphql.MerchantQuery

class GraphQlServiceImpl(
    private val apolloClient: ApolloClient
): GraphQlService {
    override suspend fun getMerchant(merchantId: String): NetworkResult<Merchant> {
        return try {
            val response = apolloClient
                .query(MerchantQuery(merchantId = merchantId))
                .execute()

            if (response.hasErrors()) {
                return NetworkResult.Error(
                    response.errors?.firstOrNull()?.message ?: "Unknown error"
                )
            }

            response.data?.merchant?.toDomain()?.let {
                NetworkResult.Success(it)
            } ?: NetworkResult.Error("Merchant not found")
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Network error")
        }
    }

    override suspend fun getMenus(merchantId: String): NetworkResult<List<Menu>> {
        return try {
            val response = apolloClient
                .query(MenusQuery(merchantId = merchantId))
                .execute()

            if (response.hasErrors()) {
                return NetworkResult.Error(
                    response.errors?.firstOrNull()?.message ?: "Unknown error"
                )
            }

            val menus = response.data?.menus?.items?.map { it.toDomain() }
                ?: return NetworkResult.Error("Menu not found")

            NetworkResult.Success(menus)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Network error")
        }
    }
}