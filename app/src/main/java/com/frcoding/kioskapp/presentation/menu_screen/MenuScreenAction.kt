package com.frcoding.kioskapp.presentation.menu_screen

import com.frcoding.kioskapp.domain.model.Menu
import com.frcoding.kioskapp.domain.model.MenuCategory
import com.frcoding.kioskapp.domain.model.MenuItem

sealed interface MenuScreenAction {
    data class OnSelectMenu(val menu: Menu?) : MenuScreenAction
    data class OnSelectCategory(val category: MenuCategory?) : MenuScreenAction
    data class OnOpenMenuItemDetails(val item: MenuItem): MenuScreenAction
    object CloseItemDetails: MenuScreenAction
}