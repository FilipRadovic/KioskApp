package com.frcoding.kioskapp.domain.repository

import com.frcoding.kioskapp.domain.model.Menu
import com.frcoding.kioskapp.domain.model.Merchant
import com.frcoding.kioskapp.domain.util.Result

interface MerchantRepository {
    suspend fun getMerchant(): Result<Merchant>
    suspend fun getMenus(): Result<List<Menu>>
}