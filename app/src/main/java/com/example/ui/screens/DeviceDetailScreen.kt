package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceOffer
import com.example.data.model.StoreInfo
import com.example.ui.components.DeviceProductImage
import com.example.ui.components.PriceHistoryChart
import com.example.ui.components.ReferencePriceNotice
import com.example.ui.components.SavingsBadge
import com.example.ui.components.StoreMonogramBadge
import com.example.ui.components.WarrantyChip
import com.example.ui.components.formatEgp
import com.example.ui.components.formatSyncDateTimeAr
import com.example.ui.components.openExternalUrl
import com.example.ui.theme.SearakThemeExtras

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceDetailScreen(
    device: ElectronicDevice,
    isFavorite: Boolean,
    existingAlertPrice: Int?,
    lastPriceSyncMs: Long = 0L,
    isSyncingPrices: Boolean = false,
    getStoreById: (String) -> StoreInfo?,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onAddToCompare: () -> Unit,
    onSaveAlert: (Int) -> Unit,
    onRefreshPrices: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val extras = SearakThemeExtras.colors
    var selectedTab by remember { mutableIntStateOf(0) }
    var showAlertSheet by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = {
                Text(
                    text = device.nameAr,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "رجوع"
                    )
                }
            },
            actions = {
                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier.testTag("detail_favorite_button")
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "حفظ في المتابعة",
                        tint = if (isFavorite) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                val hasLiveCloudPrice = lastPriceSyncMs > 0L
                val statusLabel = when {
                    isSyncingPrices -> "جاري فحص تحديثات الأسعار..."
                    hasLiveCloudPrice -> "آخر تحديث للأسعار: ${formatSyncDateTimeAr(lastPriceSyncMs)}"
                    else -> "أسعار مرجعية تقديرية • اضغط على المتجر لمعرفة السعر الفعلي"
                }
                val bannerContainer = if (hasLiveCloudPrice || isSyncingPrices) {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                } else {
                    SearakThemeExtras.colors.amberContainer
                }
                val bannerContent = if (hasLiveCloudPrice || isSyncingPrices) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    SearakThemeExtras.colors.onAmberContainer
                }
                val bannerBorder = if (hasLiveCloudPrice || isSyncingPrices) {
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                } else {
                    SearakThemeExtras.colors.amberAccent.copy(alpha = 0.35f)
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("detail_last_updated_banner"),
                    shape = RoundedCornerShape(14.dp),
                    color = bannerContainer,
                    border = BorderStroke(1.dp, bannerBorder),
                    onClick = onRefreshPrices
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = bannerContent,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = statusLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = bannerContent,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        if (isSyncingPrices) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.Sync,
                                contentDescription = "تحديث الأسعار",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 10f)
                                .clip(RoundedCornerShape(18.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            DeviceProductImage(
                                imageRes = device.imageRes,
                                contentDescription = device.nameAr,
                                modifier = Modifier.fillMaxSize()
                            )
                            SavingsBadge(
                                amountEgp = device.savingsSpreadEgp,
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(10.dp)
                            )
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(10.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Star,
                                        contentDescription = null,
                                        tint = extras.amberAccent,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = "${device.rating} (${device.reviewCount})",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "${device.brandAr} • ${device.nameEn}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = device.nameAr,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = device.variantLabelAr,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PriceKpiBox(
                                label = "أقل سعر",
                                value = formatEgp(device.minPriceEgp),
                                valueColor = extras.dealGreen,
                                modifier = Modifier.weight(1f)
                            )
                            PriceKpiBox(
                                label = "متوسط السوق",
                                value = formatEgp(device.avgPriceEgp),
                                valueColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            PriceKpiBox(
                                label = "أعلى سعر",
                                value = formatEgp(device.maxPriceEgp),
                                valueColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { showAlertSheet = true },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("set_price_alert_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(
                                    imageVector = if (existingAlertPrice != null) {
                                        Icons.Rounded.NotificationsActive
                                    } else {
                                        Icons.Outlined.NotificationsActive
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (existingAlertPrice != null) {
                                        "تنبيه: ${formatEgp(existingAlertPrice)}"
                                    } else {
                                        "تنبيه سعر"
                                    },
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            OutlinedButton(
                                onClick = onAddToCompare,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("detail_compare_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Balance,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("قارن بجهاز")
                            }
                        }
                    }
                }
            }

            item {
                // Interactive 6-month price chart card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "تطور السعر خلال 6 شهور",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "اسحب للمعاينة",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        PriceHistoryChart(points = device.priceHistory6M)
                    }
                }
            }

            item {
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier.clip(RoundedCornerShape(14.dp))
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("عروض المتاجر (${device.storeCount})") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("المواصفات الفنية") }
                    )
                }
            }

            if (selectedTab == 0) {
                val sorted = device.sortedOffers
                itemsIndexed(sorted, key = { idx, o -> "${o.storeId}_$idx" }) { index, offer ->
                    val isCheapest = index == 0 && offer.inStock
                    val diffFromMin = (offer.priceEgp - device.minPriceEgp).coerceAtLeast(0)
                    StoreOfferCard(
                        offer = offer,
                        store = getStoreById(offer.storeId),
                        isCheapest = isCheapest,
                        diffFromMinEgp = diffFromMin,
                        onVisitStore = { openExternalUrl(context, offer.url) }
                    )
                }
            } else {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            val labels = device.category.specLabels()
                            SpecRow(labels.primaryLabel, device.specs.screenAr)
                            SpecRow(labels.secondaryLabel, device.specs.processorAr)
                            SpecRow(labels.thirdLabel, device.specs.memoryAr)
                            SpecRow(labels.fourthLabel, device.specs.cameraAr)
                            SpecRow(labels.fifthLabel, device.specs.batteryAr)
                            SpecRow(labels.sixthLabel, device.specs.osAr)
                            SpecRow(labels.extraLabel, device.specs.extraAr, showDivider = false)
                        }
                    }
                }
            }

            item {
                ReferencePriceNotice()
            }
        }
    }

    if (showAlertSheet) {
        val sheetState = rememberModalBottomSheetState()
        val minSlider = (device.minPriceEgp * 0.75f).toInt().coerceAtLeast(1000)
        val maxSlider = device.maxPriceEgp
        val initialTarget = (existingAlertPrice ?: (device.minPriceEgp * 0.94f).toInt())
            .coerceIn(minSlider, maxSlider)
        var targetPrice by remember { mutableFloatStateOf(initialTarget.toFloat()) }

        ModalBottomSheet(
            onDismissRequest = { showAlertSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "ضبط تنبيه سعر",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "اختر السعر المستهدف لـ ${device.nameAr} لحفظه في قائمة المتابعة.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "السعر المستهدف",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = formatEgp((targetPrice.toInt() / 100) * 100),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
                Slider(
                    value = targetPrice,
                    onValueChange = { targetPrice = it },
                    valueRange = minSlider.toFloat()..maxSlider.toFloat()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(formatEgp(minSlider), style = MaterialTheme.typography.labelSmall)
                    Text(formatEgp(maxSlider), style = MaterialTheme.typography.labelSmall)
                }
                Button(
                    onClick = {
                        onSaveAlert((targetPrice.toInt() / 100) * 100)
                        showAlertSheet = false
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("confirm_alert_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("حفظ التنبيه")
                }
            }
        }
    }
}

@Composable
private fun PriceKpiBox(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = valueColor,
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun StoreOfferCard(
    offer: PriceOffer,
    store: StoreInfo?,
    isCheapest: Boolean,
    diffFromMinEgp: Int,
    onVisitStore: () -> Unit
) {
    val extras = SearakThemeExtras.colors
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isCheapest) 1.5.dp else 1.dp,
            color = if (isCheapest) extras.dealGreen else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StoreMonogramBadge(store = store, size = 44.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = store?.nameAr ?: offer.storeId,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1
                        )
                        if (isCheapest) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = extras.dealGreen
                            ) {
                                Text(
                                    text = "الأرخص",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.surface,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = offer.conditionAr,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = formatEgp(offer.priceEgp),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isCheapest) extras.dealGreen else MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (!offer.inStock) {
                        Text(
                            text = "نفد المخزون",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    } else if (diffFromMinEgp > 0) {
                        Text(
                            text = "+${formatEgp(diffFromMinEgp)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                WarrantyChip(warranty = offer.warranty)
                offer.installmentLabelAr?.let { inst ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CreditCard,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = inst,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalShipping,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(15.dp)
                    )
                    val shipText = if (offer.shippingFeeEgp == 0) "شحن مجاني" else "شحن ${formatEgp(offer.shippingFeeEgp)}"
                    Text(
                        text = "$shipText • ${offer.deliveryEtaAr}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Button(
                    onClick = onVisitStore,
                    enabled = offer.inStock,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    colors = if (isCheapest) {
                        ButtonDefaults.buttonColors(containerColor = extras.dealGreen)
                    } else {
                        ButtonDefaults.buttonColors()
                    }
                ) {
                    Text("زيارة المتجر", style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Outlined.OpenInNew,
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SpecRow(
    label: String,
    value: String,
    showDivider: Boolean = true
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(0.38f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(0.62f)
            )
        }
        if (showDivider) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}
