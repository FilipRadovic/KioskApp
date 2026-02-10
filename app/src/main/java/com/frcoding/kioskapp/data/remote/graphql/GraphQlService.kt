package com.frcoding.kioskapp.data.remote.graphql

import com.frcoding.kioskapp.data.util.NetworkResult
import com.frcoding.kioskapp.domain.model.Menu
import com.frcoding.kioskapp.domain.model.Merchant

interface GraphQlService {
    suspend fun getMerchant(merchantId: String): NetworkResult<Merchant>
    suspend fun getMenus(merchantId: String): NetworkResult<List<Menu>>
}