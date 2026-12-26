package com.example.data.remote

import androidx.annotation.Keep
import com.example.data.model.CityRegion
import com.google.firebase.Timestamp
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class CloudUserProfile(
    val userId: String = "",
    val displayName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val cityRegion: String = CityRegion.ALL.name,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toRegionEnum(): CityRegion =
        enumValues<CityRegion>().firstOrNull { it.name == cityRegion } ?: CityRegion.ALL
}

@Keep
@IgnoreExtraProperties
data class CloudFavorite(
    val userId: String = "",
    val deviceId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudPriceAlert(
    val userId: String = "",
    val deviceId: String = "",
    val targetPriceEgp: Long = 0L,
    val active: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
