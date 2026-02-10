package com.frcoding.kioskapp.presentation.components.modal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.frcoding.kioskapp.R
import com.frcoding.kioskapp.domain.model.MenuItem
import com.frcoding.kioskapp.presentation.util.toComposeColorOrNull

@Composable
fun MenuItemDetailsBottomSheet(
    item: MenuItem,
    selectedBgColor: String?,
    selectedTextColor: String?,
    onAddToOrder: (MenuItem, Int) -> Unit,
) {
    var quantity by remember { mutableIntStateOf(1) }
    val totalPrice = item.price?.times(quantity)
    val scrollState = rememberScrollState()

    val maxSheetHeight = LocalConfiguration.current.screenHeightDp.dp * 0.9f

    val selectedBg = selectedBgColor
        ?.toComposeColorOrNull()
        ?: MaterialTheme.colorScheme.primary

    val selectedText = selectedTextColor
        ?.toComposeColorOrNull()
        ?: MaterialTheme.colorScheme.onPrimary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = maxSheetHeight)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            if (item.imageUrl != null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(400.dp)
                            .height(150.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncImage(
                            model = item.imageUrl,
                            contentDescription = item.description,
                            contentScale = ContentScale.FillBounds,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (item.price != null) {
                        stringResource(R.string.price_placeholder, "${item.price}")
                    } else {
                        stringResource(R.string.na)
                    },
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            item.description?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                IconButton(
                    onClick = { if (quantity > 1) quantity-- },
                    modifier = Modifier.size(36.dp)
                ) {
                    Text(
                        text = "-",
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Text(
                    text = quantity.toString(),
                    style = MaterialTheme.typography.titleMedium
                )

                IconButton(
                    onClick = { quantity++ },
                    modifier = Modifier.size(36.dp)
                ) {
                    Text(
                        text = "+",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = { onAddToOrder(item, quantity) },
                modifier = Modifier
                    .weight(3f)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = selectedBg,
                    contentColor = selectedText
                )
            ) {
                Text(
                    text = if (item.price != null) {
                        buildAnnotatedString {
                            append(stringResource(R.string.add_to_order))
                            append(" ")
                            withStyle(
                                style = SpanStyle(fontWeight = FontWeight.Bold)
                            ) {
                                append(
                                    stringResource(R.string.price_placeholder, "$totalPrice")
                                )
                            }
                        }
                    } else {
                        buildAnnotatedString {
                            append(stringResource(R.string.price_na))
                        }
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun MenuItemDetailsBottomSheetPreview() {
    MenuItemDetailsBottomSheet(
        item = MenuItem(
            id = "1",
            name = "Pepperoni",
            description = "Cherry tomato, basil, cucumbers, pesto sauce, mozarella",
            imageUrl = null,
            price = 12,
            isAvailable = true
        ),
        onAddToOrder = { _, _ -> },
        selectedBgColor = "#FF5722",
        selectedTextColor = "#FFFFFF",
    )
}