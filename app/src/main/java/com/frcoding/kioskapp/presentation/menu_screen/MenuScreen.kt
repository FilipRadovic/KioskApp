@file:OptIn(ExperimentalMaterial3Api::class)

package com.frcoding.kioskapp.presentation.menu_screen

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.frcoding.kioskapp.R
import com.frcoding.kioskapp.presentation.components.KioskMenuCategoriesRow
import com.frcoding.kioskapp.presentation.components.KioskTopDropdownMenu
import com.frcoding.kioskapp.presentation.components.brand.KioskTopBar
import com.frcoding.kioskapp.presentation.components.layouts.KioskAppLayout
import com.frcoding.kioskapp.presentation.components.layouts.KioskScaffold
import com.frcoding.kioskapp.presentation.components.modal.MenuItemDetailsBottomSheet
import com.frcoding.kioskapp.ui.theme.KioskAppTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MenuScreenRoot(
    viewModel: MenuScreenViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    MenuScreen(
        state = state,
        onAction = viewModel::onAction
    )
}

@Composable
fun MenuScreen(
    state: MenuScreenState,
    onAction: (MenuScreenAction) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    val itemsToShow = state.itemsToShow

    KioskScaffold {
        KioskAppLayout(
            topBar = {
                KioskTopBar(
                    coverUrl = state.merchant?.branding?.coverUrl,
                    logoUrl = state.merchant?.branding?.logoUrl,
                    businessName = state.merchant?.businessName ?: ""
                )
            },
            topMenu = {
                val menuOptions = state.menus.map { it.name }.let { list ->
                    listOf(stringResource(R.string.all_menus)) + list
                }

                KioskTopDropdownMenu(
                    selectedText = state.selectedMenu?.name ?: stringResource(R.string.all_menus),
                    options = menuOptions,
                    onOptionSelected = { selectedName ->
                        val menu = state.menus.find { it.name == selectedName }
                        onAction(MenuScreenAction.OnSelectMenu(menu))
                    }
                )
            },
            categories = {
                val categories = state.selectedMenu?.categories ?: emptyList()
                KioskMenuCategoriesRow(
                    categories = categories.map { it.name },
                    selectedIndex = state.selectedMenuCategory?.let { categories.indexOf(it) } ?: -1,
                    selectedBgColor = state.merchant?.branding?.buttonBgColor,
                    selectedTextColor = state.merchant?.branding?.buttonTextColor,
                    onCategorySelected = { index ->
                        val category = categories.getOrNull(index)
                        onAction(MenuScreenAction.OnSelectCategory(category))
                    }
                )
            },
            items = itemsToShow,
            onItemClicked = { item ->
                onAction(MenuScreenAction.OnOpenMenuItemDetails(item))
            }
        )

        state.selectedMenuItem?.let { item ->
            ModalBottomSheet(
                onDismissRequest = {
                    onAction(MenuScreenAction.CloseItemDetails)
                },
                sheetState = sheetState
            ) {
                MenuItemDetailsBottomSheet(
                    item = item,
                    selectedBgColor = state.merchant?.branding?.buttonBgColor,
                    selectedTextColor = state.merchant?.branding?.buttonTextColor,
                    onAddToOrder = { _, _ ->
                        onAction(MenuScreenAction.CloseItemDetails)
                    },
                )
            }
        }

    }
}

@Preview(
    name = "Small Landscape",
    showBackground = true,
    widthDp = 900,
    heightDp = 400
)
@Preview(
    name = "Tablet Landscape",
    showBackground = true,
    widthDp = 1280,
    heightDp = 800
)
@Composable
private fun MenuScreenPreview() {
    KioskAppTheme {
        MenuScreen(
            state = MenuScreenState(),
            onAction = {}
        )
    }
}