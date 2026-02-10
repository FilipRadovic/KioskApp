package com.frcoding.kioskapp.presentation.menu_screen

import com.frcoding.kioskapp.domain.model.MenuCategory
import com.frcoding.kioskapp.domain.model.MenuItem
import com.frcoding.kioskapp.domain.model.Menu
import com.frcoding.kioskapp.domain.model.Merchant

data class MenuScreenState(
    val menus: List<Menu> = emptyList(),
    val merchant: Merchant? = null,
    val selectedMenu: Menu? = null,
    val selectedMenuCategory: MenuCategory? = null,
    val selectedMenuItem: MenuItem? = null,
    val itemsToShow: List<MenuItem> = emptyList(),
    val isItemDetailOpened: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)