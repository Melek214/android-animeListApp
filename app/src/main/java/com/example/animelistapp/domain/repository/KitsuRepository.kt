package com.example.animelistapp.domain.repository

import com.example.animelistapp.domain.model.AnimeData

interface KitsuRepository {

    suspend fun getTrendingAnime(): List<AnimeData>

    suspend fun getAnime(id: Int): AnimeData?
}