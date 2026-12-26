package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.DeviceCategory
import com.example.data.model.ElectronicDevice
import com.example.ui.components.DeviceProductImage
import com.example.ui.components.formatEgp
import com.example.ui.state.SearakUiState
import com.example.ui.theme.SearakThemeExtras
import kotlin.math.abs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompareScreen(
    uiState: SearakUiState,
    getStoreName: (String) -> String,
    onSetSlotA: (String) -> Unit,
    onSetSlotB: (String) -> Unit,
    onOpenDevice: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val devA = uiState.compareDeviceA
    val devB = uiState.compareDeviceB
    // 0 = none, 1 = slot A, 2 = slot B
    var pickerSlot by remember { mutableIntStateOf(0) }
    val extras = SearakThemeExtras.colors

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "المقارنة المباشرة",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "قارن المواصفات وأسعار المتاجر في مصر جنباً إلى جنب",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (devA != null && devB != null) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CompareSlotCard(
                        device = devA,
                        isCheaper = devA.minPriceEgp < devB.minPriceEgp,
                        onSwapClick = { pickerSlot = 1 },
                        onOpenClick = { onOpenDevice(devA.id) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("compare_slot_a")
                    )
                    CompareSlotCard(
                        device = devB,
                        isCheaper = devB.minPriceEgp < devA.minPriceEgp,
                        onSwapClick = { pickerSlot = 2 },
                        onOpenClick = { onOpenDevice(devB.id) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("compare_slot_b")
                    )
                }
            }

            item {
                val priceDiff = abs(devA.minPriceEgp - devB.minPriceEgp)
                val cheaper = if (devA.minPriceEgp <= devB.minPriceEgp) devA else devB
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = extras.dealGreenContainer
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Balance,
                            contentDescription = null,
                            tint = extras.onDealGreenContainer,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = if (priceDiff == 0) {
                                "الجهازان بنفس أقل سعر في السوق المصري حالياً (${formatEgp(cheaper.minPriceEgp)})"
                            } else {
                                "${cheaper.nameAr} أوفر بـ ${formatEgp(priceDiff)} عن الجهاز الآخر حسب أقل سعر متاح"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = extras.onDealGreenContainer
                        )
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        CompareRow(
                            label = "الماركة",
                            valueA = devA.brandAr,
                            valueB = devB.brandAr
                        )
                        CompareRow(
                            label = "أقل سعر",
                            valueA = formatEgp(devA.minPriceEgp),
                            valueB = formatEgp(devB.minPriceEgp),
                            highlightA = devA.minPriceEgp < devB.minPriceEgp,
                            highlightB = devB.minPriceEgp < devA.minPriceEgp
                        )
                        CompareRow(
                            label = "أرخص متجر",
                            valueA = getStoreName(devA.lowestOffer.storeId),
                            valueB = getStoreName(devB.lowestOffer.storeId)
                        )
                        CompareRow(
                            label = "فرق السعر بالسوق",
                            valueA = formatEgp(devA.savingsSpreadEgp),
                            valueB = formatEgp(devB.savingsSpreadEgp),
                            highlightA = devA.savingsSpreadEgp > devB.savingsSpreadEgp,
                            highlightB = devB.savingsSpreadEgp > devA.savingsSpreadEgp
                        )
                        CompareRow(
                            label = "عدد المتاجر",
                            valueA = "${devA.storeCount} متاجر",
                            valueB = "${devB.storeCount} متاجر",
                            highlightA = devA.storeCount > devB.storeCount,
                            highlightB = devB.storeCount > devA.storeCount
                        )
                        CompareRow(
                            label = "التقييم",
                            valueA = "${devA.rating} ★ (${devA.reviewCount})",
                            valueB = "${devB.rating} ★ (${devB.reviewCount})",
                            highlightA = devA.rating > devB.rating,
                            highlightB = devB.rating > devA.rating
                        )
                        CompareRow(
                            label = "الضمان الأرخص",
                            valueA = devA.dominantWarranty.labelAr,
                            valueB = devB.dominantWarranty.labelAr
                        )
                        val sameCategory = devA.category == devB.category
                        val specLabels = if (sameCategory) devA.category.specLabels() else null
                        CompareRow(
                            label = specLabels?.primaryLabel ?: "المواصفة الرئيسية",
                            valueA = devA.specs.screenAr,
                            valueB = devB.specs.screenAr
                        )
                        CompareRow(
                            label = specLabels?.secondaryLabel ?: "الأداء / المحرك",
                            valueA = devA.specs.processorAr,
                            valueB = devB.specs.processorAr
                        )
                        CompareRow(
                            label = specLabels?.thirdLabel ?: "السعة / التخزين",
                            valueA = devA.specs.memoryAr,
                            valueB = devB.specs.memoryAr
                        )
                        CompareRow(
                            label = specLabels?.fourthLabel ?: "مواصفات إضافية",
                            valueA = devA.specs.cameraAr,
                            valueB = devB.specs.cameraAr
                        )
                        CompareRow(
                            label = specLabels?.fifthLabel ?: "الطاقة / البطارية",
                            valueA = devA.specs.batteryAr,
                            valueB = devB.specs.batteryAr
                        )
                        CompareRow(
                            label = specLabels?.extraLabel ?: "مميزات إضافية",
                            valueA = devA.specs.extraAr,
                            valueB = devB.specs.extraAr,
                            showDivider = false
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onOpenDevice(devA.id) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "عروض ${devA.brandAr}",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    OutlinedButton(
                        onClick = { onOpenDevice(devB.id) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "عروض ${devB.brandAr}",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }

    if (pickerSlot != 0) {
        val currentSlotId = if (pickerSlot == 1) devA?.id else devB?.id
        val otherSlotId = if (pickerSlot == 1) devB?.id else devA?.id
        CompareDevicePickerSheet(
            pickerSlot = pickerSlot,
            devices = uiState.allDevices,
            currentSlotId = currentSlotId,
            otherSlotId = otherSlotId,
            onDismiss = { pickerSlot = 0 },
            onSelectDevice = { selectedId ->
                if (pickerSlot == 1) onSetSlotA(selectedId) else onSetSlotB(selectedId)
                pickerSlot = 0
            }
        )
    }
}

private enum class ComparePickerFilter(val labelAr: String, val tag: String) {
    ALL("الكل", "all"),
    FRIDGES("ثلاجات", "fridges"),
    WASHERS("غسالات", "washers"),
    COOKERS("بوتاجازات", "cookers"),
    PHONES("موبايلات", "phones"),
    GAMING("بلايستيشن", "gaming"),
    LAPTOPS("لابتوبات", "laptops"),
    TABLETS("تابلت", "tablets"),
    AUDIO("سماعات", "audio"),
    WATCHES("ساعات", "watches")
}

private fun ElectronicDevice.matchesPickerFilter(filter: ComparePickerFilter): Boolean {
    return when (filter) {
        ComparePickerFilter.ALL -> true
        ComparePickerFilter.FRIDGES -> id.contains("fridge") || nameAr.contains("ثلاجة")
        ComparePickerFilter.WASHERS -> id.contains("washer") || nameAr.contains("غسالة")
        ComparePickerFilter.COOKERS -> id.contains("cooker") || nameAr.contains("بوتاجاز")
        ComparePickerFilter.PHONES -> category == DeviceCategory.PHONES
        ComparePickerFilter.GAMING -> category == DeviceCategory.GAMING
        ComparePickerFilter.LAPTOPS -> category == DeviceCategory.LAPTOPS
        ComparePickerFilter.TABLETS -> category == DeviceCategory.TABLETS
        ComparePickerFilter.AUDIO -> category == DeviceCategory.AUDIO
        ComparePickerFilter.WATCHES -> category == DeviceCategory.WATCHES
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CompareDevicePickerSheet(
    pickerSlot: Int,
    devices: List<ElectronicDevice>,
    currentSlotId: String?,
    otherSlotId: String?,
    onDismiss: () -> Unit,
    onSelectDevice: (String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var searchQuery by remember(pickerSlot) { mutableStateOf("") }
    var selectedFilter by remember(pickerSlot) { mutableStateOf(ComparePickerFilter.ALL) }
    var selectedBrand by remember(pickerSlot) { mutableStateOf<String?>(null) }
    val extras = SearakThemeExtras.colors

    val availableBrands = remember(devices, selectedFilter) {
        devices
            .filter { it.matchesPickerFilter(selectedFilter) }
            .map { it.brandAr }
            .distinct()
            .sorted()
    }

    val filteredDevices = remember(devices, searchQuery, selectedFilter, selectedBrand) {
        val q = searchQuery.trim().lowercase()
        devices.filter { device ->
            val matchesFilter = device.matchesPickerFilter(selectedFilter)
            val matchesBrand = selectedBrand == null || device.brandAr == selectedBrand
            val matchesQuery = q.isEmpty() ||
                device.nameAr.lowercase().contains(q) ||
                device.nameEn.lowercase().contains(q) ||
                device.brandAr.lowercase().contains(q) ||
                device.brandEn.lowercase().contains(q) ||
                device.variantLabelAr.lowercase().contains(q) ||
                device.searchKeywords.lowercase().contains(q) ||
                device.category.labelAr.lowercase().contains(q)
            matchesFilter && matchesBrand && matchesQuery
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = if (pickerSlot == 1) "اختر الجهاز الأول" else "اختر الجهاز الثاني",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "ابحث أو اختر النوع والماركة للمقارنة بين كل المنتجات",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("compare_picker_search"),
                placeholder = {
                    Text(
                        text = "عايز تقارن إيه؟ (مثال: ثلاجة، غسالة، آيفون...)",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { searchQuery = "" },
                            modifier = Modifier.testTag("compare_picker_clear_search")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "مسح البحث",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f),
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                )
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 2.dp)
            ) {
                items(ComparePickerFilter.entries, key = { it.name }) { filter ->
                    val isSelected = selectedFilter == filter
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedFilter = filter
                            val brandsInFilter = devices
                                .filter { it.matchesPickerFilter(filter) }
                                .map { it.brandAr }
                            if (selectedBrand != null && selectedBrand !in brandsInFilter) {
                                selectedBrand = null
                            }
                        },
                        label = {
                            Text(
                                text = filter.labelAr,
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        modifier = Modifier.testTag("compare_picker_chip_${filter.tag}")
                    )
                }
            }

            if (availableBrands.size > 1) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "الماركة:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 1.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = selectedBrand == null,
                                onClick = { selectedBrand = null },
                                label = {
                                    Text(
                                        text = "كل الماركات",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                shape = RoundedCornerShape(10.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                ),
                                modifier = Modifier.testTag("compare_picker_brand_all")
                            )
                        }
                        items(availableBrands, key = { it }) { brand ->
                            val isSelected = selectedBrand == brand
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedBrand = if (isSelected) null else brand },
                                label = {
                                    Text(
                                        text = brand,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                shape = RoundedCornerShape(10.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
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
                Text(
                    text = "${filteredDevices.size} منتج متاح",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (searchQuery.isNotBlank() || selectedFilter != ComparePickerFilter.ALL || selectedBrand != null) {
                    TextButton(
                        onClick = {
                            searchQuery = ""
                            selectedFilter = ComparePickerFilter.ALL
                            selectedBrand = null
                        },
                        modifier = Modifier.testTag("compare_picker_reset")
                    ) {
                        Text("عرض الكل")
                    }
                }
            }

            if (filteredDevices.isEmpty()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SearchOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "مفيش منتجات مطابقة لبحثك",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "جرّب كلمة تانية أو اختار تصنيف مختلف من الشريط بالأعلى",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 240.dp, max = 380.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredDevices, key = { it.id }) { device ->
                        val isCurrent = device.id == currentSlotId
                        val isOther = device.id == otherSlotId
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectDevice(device.id) }
                                .testTag("compare_picker_item_${device.id}"),
                            shape = RoundedCornerShape(14.dp),
                            color = when {
                                isCurrent -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                            },
                            border = if (isCurrent) {
                                BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f))
                            } else {
                                null
                            }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                DeviceProductImage(
                                    imageRes = device.imageRes,
                                    contentDescription = device.nameAr,
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = device.nameAr,
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f, fill = false)
                                        )
                                        if (isCurrent || isOther) {
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = if (isCurrent) {
                                                    MaterialTheme.colorScheme.primary
                                                } else {
                                                    MaterialTheme.colorScheme.secondaryContainer
                                                }
                                            ) {
                                                Text(
                                                    text = if (isCurrent) "الحالي" else "الطرف الآخر",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = if (isCurrent) {
                                                        MaterialTheme.colorScheme.onPrimary
                                                    } else {
                                                        MaterialTheme.colorScheme.onSecondaryContainer
                                                    },
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        text = "${device.brandAr} • ${device.category.labelAr} • ${device.variantLabelAr}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Column(
                                    horizontalAlignment = Alignment.End,
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = formatEgp(device.minPriceEgp),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = extras.dealGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (isCurrent) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "مختار حالياً",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CompareSlotCard(
    device: ElectronicDevice,
    isCheaper: Boolean,
    onSwapClick: () -> Unit,
    onOpenClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extras = SearakThemeExtras.colors
    Card(
        modifier = modifier.clickable(onClick = onOpenClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isCheaper) 1.5.dp else 1.dp,
            color = if (isCheaper) extras.dealGreen else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                DeviceProductImage(
                    imageRes = device.imageRes,
                    contentDescription = device.nameAr,
                    modifier = Modifier.fillMaxSize()
                )
                if (isCheaper) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(6.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = extras.dealGreen
                    ) {
                        Text(
                            text = "الأوفر",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Text(
                text = device.brandAr,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = device.nameAr,
                style = MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.height(40.dp)
            )
            Text(
                text = formatEgp(device.minPriceEgp),
                style = MaterialTheme.typography.titleMedium,
                color = if (isCheaper) extras.dealGreen else MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.ExtraBold
            )
            OutlinedButton(
                onClick = onSwapClick,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Rounded.SwapHoriz,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.size(4.dp))
                Text("تغيير", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun CompareRow(
    label: String,
    valueA: String,
    valueB: String,
    highlightA: Boolean = false,
    highlightB: Boolean = false,
    showDivider: Boolean = true
) {
    val extras = SearakThemeExtras.colors
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                .padding(vertical = 5.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = valueA,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (highlightA) FontWeight.ExtraBold else FontWeight.Medium,
                color = if (highlightA) extras.dealGreen else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = valueB,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (highlightB) FontWeight.ExtraBold else FontWeight.Medium,
                color = if (highlightB) extras.dealGreen else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
        }
        if (showDivider) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}
