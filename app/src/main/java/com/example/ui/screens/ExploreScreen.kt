package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.DeviceCategory
import com.example.data.model.WarrantyType
import com.example.ui.components.DeviceListCard
import com.example.ui.components.StoreMonogramBadge
import com.example.ui.state.PriceBracket
import com.example.ui.state.SearakUiState
import com.example.ui.state.SortOption

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ExploreScreen(
    uiState: SearakUiState,
    getStoreName: (String) -> String,
    onSearchChange: (String) -> Unit,
    onCommitSearch: (String) -> Unit,
    onClearRecentSearches: () -> Unit,
    onSelectSort: (SortOption) -> Unit,
    onApplyFilters: (DeviceCategory, String?, String?, PriceBracket, WarrantyType, Boolean) -> Unit,
    onResetFilters: () -> Unit,
    onOpenDevice: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onToggleCompare: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showFilterSheet by remember { mutableStateOf(false) }
    val keyboard = LocalSoftwareKeyboardController.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Sticky Search Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "البحث في أسواق مصر",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.ExtraBold
                )
                IconButton(
                    onClick = { showFilterSheet = true },
                    modifier = Modifier.testTag("open_filters_button")
                ) {
                    BadgedBox(
                        badge = {
                            if (uiState.activeFilterCount > 0) {
                                Badge { Text(uiState.activeFilterCount.toString()) }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FilterList,
                            contentDescription = "الفلاتر",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchChange,
                placeholder = {
                    Text(
                        text = "عايز ايه؟",
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "مسح البحث"
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        onCommitSearch(uiState.searchQuery)
                        keyboard?.hide()
                    }
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("explore_search_input")
            )

            // Sort chips
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SortOption.entries) { option ->
                    val selected = option == uiState.sortOption
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectSort(option) },
                        label = { Text(option.labelAr, style = MaterialTheme.typography.labelMedium) },
                        shape = RoundedCornerShape(10.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = MaterialTheme.colorScheme.outlineVariant
                        )
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (uiState.searchQuery.isEmpty() && uiState.recentSearches.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.History,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "عمليات بحث سابقة",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TextButton(onClick = onClearRecentSearches) {
                                Text("مسح الكل", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            uiState.recentSearches.forEach { term ->
                                FilterChip(
                                    selected = false,
                                    onClick = { onSearchChange(term) },
                                    label = { Text(term, style = MaterialTheme.typography.labelSmall) }
                                )
                            }
                        }
                    }
                }
            }

            if (uiState.activeFilterCount > 0) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "تم العثور على ${uiState.filteredDevices.size} جهاز (${uiState.activeFilterCount} فلتر نشط)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TextButton(onClick = onResetFilters) {
                            Text("إعادة ضبط", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            } else {
                item {
                    Text(
                        text = "${uiState.filteredDevices.size} جهاز متاح للمقارنة",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (uiState.filteredDevices.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 56.dp, horizontal = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SearchOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(56.dp)
                        )
                        Text(
                            text = "لم نجد نتائج مطابقة",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "جرّب البحث باسم آخر مثل شارب أو فريش أو بلايستيشن أو قم بإعادة ضبط الفلاتر.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        OutlinedButton(onClick = onResetFilters) {
                            Text("عرض كل الأجهزة")
                        }
                    }
                }
            } else {
                items(uiState.filteredDevices, key = { it.id }) { device ->
                    DeviceListCard(
                        device = device,
                        lowestStoreName = getStoreName(device.lowestOffer.storeId),
                        isFavorite = device.id in uiState.favoriteIds,
                        isInCompare = device.id == uiState.compareSlotAId || device.id == uiState.compareSlotBId,
                        onClick = {
                            if (uiState.searchQuery.isNotBlank()) {
                                onCommitSearch(uiState.searchQuery)
                            }
                            onOpenDevice(device.id)
                        },
                        onToggleFavorite = { onToggleFavorite(device.id) },
                        onToggleCompare = { onToggleCompare(device.id) }
                    )
                }
            }
        }
    }

    if (showFilterSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        var draftCat by remember(uiState.selectedCategory) { mutableStateOf(uiState.selectedCategory) }
        var draftBrand by remember(uiState.selectedBrand) { mutableStateOf(uiState.selectedBrand) }
        var draftStore by remember(uiState.selectedStoreId) { mutableStateOf(uiState.selectedStoreId) }
        var draftPrice by remember(uiState.priceBracket) { mutableStateOf(uiState.priceBracket) }
        var draftWarranty by remember(uiState.warrantyFilter) { mutableStateOf(uiState.warrantyFilter) }
        var draftInstallment by remember(uiState.installmentOnly) { mutableStateOf(uiState.installmentOnly) }

        val brandsForDraftCat = remember(uiState.allDevices, draftCat) {
            uiState.allDevices
                .filter { draftCat == DeviceCategory.ALL || it.category == draftCat }
                .map { it.brandAr }
                .distinct()
                .sorted()
        }

        ModalBottomSheet(
            onDismissRequest = { showFilterSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "تصفية النتائج",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text("الفئة", style = MaterialTheme.typography.titleSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DeviceCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = draftCat == cat,
                            onClick = {
                                draftCat = cat
                                val allowed = uiState.allDevices
                                    .filter { cat == DeviceCategory.ALL || it.category == cat }
                                    .map { it.brandAr }
                                if (draftBrand != null && draftBrand !in allowed) {
                                    draftBrand = null
                                }
                            },
                            label = { Text(cat.labelAr) }
                        )
                    }
                }

                Text("الماركة", style = MaterialTheme.typography.titleSmall)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = draftBrand == null,
                            onClick = { draftBrand = null },
                            label = { Text("كل الماركات") },
                            modifier = Modifier.testTag("explore_filter_brand_all")
                        )
                    }
                    items(brandsForDraftCat, key = { it }) { brand ->
                        FilterChip(
                            selected = draftBrand == brand,
                            onClick = { draftBrand = if (draftBrand == brand) null else brand },
                            label = { Text(brand) }
                        )
                    }
                }

                Text("الفئة السعرية", style = MaterialTheme.typography.titleSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PriceBracket.entries.forEach { bracket ->
                        FilterChip(
                            selected = draftPrice == bracket,
                            onClick = { draftPrice = bracket },
                            label = { Text(bracket.labelAr) }
                        )
                    }
                }

                Text("نوع الضمان", style = MaterialTheme.typography.titleSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    WarrantyType.entries.forEach { warranty ->
                        FilterChip(
                            selected = draftWarranty == warranty,
                            onClick = { draftWarranty = warranty },
                            label = { Text(warranty.labelAr) }
                        )
                    }
                }

                Text("المتجر", style = MaterialTheme.typography.titleSmall)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = draftStore == null,
                            onClick = { draftStore = null },
                            label = { Text("كل المتاجر") }
                        )
                    }
                    items(uiState.stores, key = { it.id }) { store ->
                        FilterChip(
                            selected = draftStore == store.id,
                            onClick = { draftStore = if (draftStore == store.id) null else store.id },
                            leadingIcon = {
                                StoreMonogramBadge(store = store, size = 20.dp)
                            },
                            label = { Text(store.nameAr) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("تقسيط متاح فقط", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = "فاليو، سهولة، ميني كاش، أو بنوك",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = draftInstallment,
                        onCheckedChange = { draftInstallment = it }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            onResetFilters()
                            showFilterSheet = false
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("إعادة ضبط")
                    }
                    Button(
                        onClick = {
                            onApplyFilters(draftCat, draftBrand, draftStore, draftPrice, draftWarranty, draftInstallment)
                            showFilterSheet = false
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("apply_filters_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("تطبيق الفلاتر")
                    }
                }
            }
        }
    }
}
