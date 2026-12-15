package me.rerere.nexus.data.favorite

import me.rerere.nexus.data.db.entity.FavoriteEntity
import me.rerere.nexus.data.model.FavoriteType

interface FavoriteAdapter<T> {
    val type: FavoriteType

    fun buildRefKey(target: T): String

    fun buildFavoriteEntity(
        target: T,
        existing: FavoriteEntity? = null,
        now: Long = System.currentTimeMillis()
    ): FavoriteEntity
}
