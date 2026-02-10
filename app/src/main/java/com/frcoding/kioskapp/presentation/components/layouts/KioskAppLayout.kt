package com.frcoding.kioskapp.presentation.components.layouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.frcoding.kioskapp.domain.model.MenuItem
import com.frcoding.kioskapp.presentation.components.KioskMenuItemCard

@Composable
fun KioskAppLayout(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit,
    topMenu: @Composable () -> Unit,
    categories: @Composable () -> Unit,
    items: List<MenuItem>,
    onItemClicked: (MenuItem) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(320.dp),
        modifier = modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            top = 16.dp,
            end = 16.dp,
            bottom = 30.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            topBar()
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            topMenu()
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            categories()
        }

        items(items) { item ->
            KioskMenuItemCard(
                item = item,
                onClick = { onItemClicked(item) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}