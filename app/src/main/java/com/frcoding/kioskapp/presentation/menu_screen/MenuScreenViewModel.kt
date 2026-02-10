package com.frcoding.kioskapp.presentation.menu_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.frcoding.kioskapp.domain.model.MenuItem
import com.frcoding.kioskapp.domain.repository.MerchantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.frcoding.kioskapp.domain.util.Result.Error
import com.frcoding.kioskapp.domain.util.Result.Success
import kotlinx.coroutines.async

class MenuScreenViewModel(
    private val merchantRepository: MerchantRepository
) : ViewModel() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(MenuScreenState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {

                loadInitialData()

                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = MenuScreenState()
        )

    fun onAction(action: MenuScreenAction) {
        when (action) {
            is MenuScreenAction.OnSelectMenu -> {
                _state.update {
                    val newState = it.copy(
                        selectedMenu = action.menu,
                        selectedMenuCategory = null
                    )
                    newState.copy(itemsToShow = calculateItems(newState))
                }
            }
            is MenuScreenAction.OnSelectCategory -> {
                _state.update {
                    val newState = it.copy(
                        selectedMenuCategory = action.category
                    )
                    newState.copy(itemsToShow = calculateItems(newState))
                }
            }
            is MenuScreenAction.OnOpenMenuItemDetails -> {
                _state.update {
                    it.copy(
                        selectedMenuItem = action.item,
                        isItemDetailOpened = true
                    )
                }
            }
            MenuScreenAction.CloseItemDetails -> {
                _state.update {
                    it.copy(
                        selectedMenuItem = null,
                        isItemDetailOpened = false
                    )
                }
            }
        }
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            try {
                val merchantDeferred = async { merchantRepository.getMerchant() }
                val menusDeferred = async { merchantRepository.getMenus() }

                val merchantResult = merchantDeferred.await()
                val menusResult = menusDeferred.await()

                var errorMessage: String? = null

                val merchant = when (merchantResult) {
                    is Success -> {
                        merchantResult.data
                    }
                    is Error -> {
                        errorMessage = merchantResult.message
                        null
                    }
                }

                val menus = when (menusResult) {
                    is Success -> {
                        menusResult.data
                    }
                    is Error -> {
                        errorMessage = errorMessage ?: menusResult.message
                        emptyList()
                    }
                }

                _state.update {
                    val updatedState = it.copy(
                        menus = menus,
                        merchant = merchant,
                        isLoading = false,
                        error = errorMessage
                    )
                    updatedState.copy(itemsToShow = calculateItems(updatedState))
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }

    private fun calculateItems(state: MenuScreenState): List<MenuItem> {
        return state.selectedMenu?.let { menu ->
            state.selectedMenuCategory?.menuItems ?: menu.categories.flatMap { it.menuItems }
        } ?: state.menus.flatMap { it.categories }.flatMap { it.menuItems }
    }
}