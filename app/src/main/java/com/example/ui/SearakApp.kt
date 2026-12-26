package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.screens.CompareScreen
import com.example.ui.screens.DeviceDetailScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.StoresScreen
import com.example.ui.state.MainTab
import com.example.ui.state.SearakUiState
import com.example.ui.viewmodel.SearakViewModel

@Composable
fun SearakApp(
    uiState: SearakUiState,
    viewModel: SearakViewModel,
    onSignOut: () -> Unit,
    onSignInFromGuest: () -> Unit = {}
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.snackbarMessage) {
        uiState.snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearMessage()
        }
    }

    val getStoreName: (String) -> String = { storeId ->
        viewModel.getStoreById(storeId)?.nameAr ?: storeId
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isExpanded = maxWidth >= 840.dp
        val showNavChrome = uiState.selectedDevice == null

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!isExpanded && showNavChrome) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = uiState.currentTab == tab
                            val badgeCount = if (tab == MainTab.SAVED) {
                                uiState.favoriteIds.size + uiState.priceAlerts.size
                            } else 0
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    NavTabIcon(tab = tab, selected = selected, badgeCount = badgeCount)
                                },
                                label = {
                                    Text(
                                        text = tab.labelAr,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isExpanded && showNavChrome) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = uiState.currentTab == tab
                            val badgeCount = if (tab == MainTab.SAVED) {
                                uiState.favoriteIds.size + uiState.priceAlerts.size
                            } else 0
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    NavTabIcon(tab = tab, selected = selected, badgeCount = badgeCount)
                                },
                                label = {
                                    Text(
                                        text = tab.labelAr,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    val activeDevice = uiState.selectedDevice
                    AnimatedContent(
                        targetState = Pair(activeDevice?.id, uiState.currentTab),
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "screen_transition",
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = if (isExpanded) 960.dp else 680.dp)
                    ) { (detailId, tab) ->
                        val detailDevice = detailId?.let { id -> uiState.allDevices.find { it.id == id } }
                        if (detailDevice != null) {
                            val existingAlert = uiState.priceAlerts.find { it.deviceId == detailDevice.id }
                            DeviceDetailScreen(
                                device = detailDevice,
                                isFavorite = detailDevice.id in uiState.favoriteIds,
                                existingAlertPrice = existingAlert?.targetPriceEgp,
                                lastPriceSyncMs = detailDevice.lastPriceUpdatedMs ?: 0L,
                                isSyncingPrices = uiState.isSyncingPrices,
                                getStoreById = { viewModel.getStoreById(it) },
                                onBack = { viewModel.closeDeviceDetail() },
                                onToggleFavorite = { viewModel.toggleFavorite(detailDevice.id) },
                                onAddToCompare = { viewModel.addToCompareAndOpen(detailDevice.id) },
                                onSaveAlert = { target -> viewModel.savePriceAlert(detailDevice.id, target) },
                                onRefreshPrices = { viewModel.syncPricesNow(silent = false) }
                            )
                        } else {
                            when (tab) {
                                MainTab.HOME -> HomeScreen(
                                    uiState = uiState,
                                    getStoreName = getStoreName,
                                    onOpenSearch = { viewModel.openSearchFromHome() },
                                    onOpenDevice = { viewModel.openDevice(it) },
                                    onSelectCategory = { viewModel.selectCategory(it) },
                                    onToggleStore = { viewModel.toggleStoreFilter(it) },
                                    onSelectRegion = { viewModel.selectRegion(it) },
                                    onToggleFavorite = { viewModel.toggleFavorite(it) },
                                    onToggleCompare = { viewModel.addToCompareAndOpen(it) },
                                    onToggleDarkMode = { viewModel.toggleDarkMode(it) },
                                    onRefreshPrices = { viewModel.syncPricesNow(silent = false) }
                                )

                                MainTab.EXPLORE -> ExploreScreen(
                                    uiState = uiState,
                                    getStoreName = getStoreName,
                                    onSearchChange = { viewModel.updateSearchQuery(it) },
                                    onCommitSearch = { viewModel.commitSearch(it) },
                                    onClearRecentSearches = { viewModel.clearRecentSearches() },
                                    onSelectSort = { viewModel.selectSortOption(it) },
                                    onApplyFilters = { cat, brand, store, price, warranty, inst ->
                                        viewModel.updateFilters(cat, brand, store, price, warranty, inst)
                                    },
                                    onResetFilters = { viewModel.resetFilters() },
                                    onOpenDevice = { viewModel.openDevice(it) },
                                    onToggleFavorite = { viewModel.toggleFavorite(it) },
                                    onToggleCompare = { viewModel.addToCompareAndOpen(it) }
                                )

                                MainTab.STORES -> StoresScreen(
                                    uiState = uiState,
                                    onBrowseStore = { viewModel.openStoreInExplore(it) }
                                )

                                MainTab.COMPARE -> CompareScreen(
                                    uiState = uiState,
                                    getStoreName = getStoreName,
                                    onSetSlotA = { viewModel.setCompareSlotA(it) },
                                    onSetSlotB = { viewModel.setCompareSlotB(it) },
                                    onOpenDevice = { viewModel.openDevice(it) }
                                )

                                MainTab.SAVED -> SavedScreen(
                                    uiState = uiState,
                                    getStoreName = getStoreName,
                                    onOpenDevice = { viewModel.openDevice(it) },
                                    onToggleFavorite = { viewModel.toggleFavorite(it) },
                                    onToggleCompare = { viewModel.addToCompareAndOpen(it) },
                                    onToggleAlert = { id, active -> viewModel.toggleAlertActive(id, active) },
                                    onDeleteAlert = { viewModel.deletePriceAlert(it) },
                                    onSaveProfile = { name, email, phone, region ->
                                        viewModel.saveUserProfile(name, email, phone, region)
                                    },
                                    onSignOut = onSignOut,
                                    onSignInFromGuest = onSignInFromGuest,
                                    onToggleDarkMode = { viewModel.toggleDarkMode(it) },
                                    onRefreshPrices = { viewModel.syncPricesNow(silent = false) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NavTabIcon(
    tab: MainTab,
    selected: Boolean,
    badgeCount: Int
) {
    val icon = when (tab) {
        MainTab.HOME -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
        MainTab.EXPLORE -> if (selected) Icons.Rounded.Search else Icons.Outlined.Search
        MainTab.STORES -> if (selected) Icons.Rounded.Storefront else Icons.Outlined.Storefront
        MainTab.COMPARE -> if (selected) Icons.Rounded.Balance else Icons.Outlined.Balance
        MainTab.SAVED -> if (selected) Icons.Rounded.Person else Icons.Outlined.Person
    }

    if (badgeCount > 0) {
        BadgedBox(
            badge = { Badge { Text(badgeCount.toString()) } }
        ) {
            Icon(imageVector = icon, contentDescription = tab.labelAr)
        }
    } else {
        Icon(imageVector = icon, contentDescription = tab.labelAr)
    }
}
