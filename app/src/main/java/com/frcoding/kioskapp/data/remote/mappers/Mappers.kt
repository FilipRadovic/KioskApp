package com.frcoding.kioskapp.data.remote.mappers

import com.frcoding.kioskapp.domain.model.Menu
import com.frcoding.kioskapp.domain.model.MenuCategory
import com.frcoding.kioskapp.domain.model.MenuItem
import com.frcoding.kioskapp.domain.model.Merchant
import com.frcoding.kioskapp.domain.model.MerchantBranding
import com.frcoding.kioskapp.graphql.MenusQuery
import com.frcoding.kioskapp.graphql.MerchantQuery

fun MenusQuery.Item.toDomain(): Menu {
    return Menu(
        id = this.id,
        name = this.name,
        categories = this.categories.map { it.toDomain() }
    )
}

fun MenusQuery.Category.toDomain(): MenuCategory {
    return MenuCategory(
        id = this.id,
        name = this.name,
        order = this.order,
        menuItems = this.menuItems.map { it.toDomain() }
    )
}

fun MenusQuery.MenuItem.toDomain(): MenuItem {
    return MenuItem(
        id = this.id,
        name = this.name,
        description = this.description,
        imageUrl = this.imageUrl,
        price = this.price,
        isAvailable = this.enabled
    )
}

fun MerchantQuery.Merchant.toDomain(): Merchant {
    return Merchant(
        id = id,
        businessName = businessName,
        branding = branding?.toDomain() ?:
            MerchantBranding(
                logoUrl = null,
                coverUrl = null,
                buttonBgColor = null,
                buttonTextColor = null
            )
    )
}

fun MerchantQuery.Branding.toDomain(): MerchantBranding {
    return MerchantBranding(
        logoUrl = logoUrl,
        coverUrl = coverUrl,
        buttonBgColor = buttonBgColor,
        buttonTextColor = buttonTextColor
    )
}