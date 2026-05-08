package com.example.kashtakala.data.local.dao

import androidx.room.*
import com.example.kashtakala.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DesignDao {
    @Query("SELECT * FROM designs")
    fun getAll(): Flow<List<DesignItem>>

    @Query("SELECT * FROM designs WHERE category = :category")
    fun getByCategory(category: Category): Flow<List<DesignItem>>

    @Query("SELECT * FROM designs WHERE isFavorite = 1")
    fun getFavorites(): Flow<List<DesignItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(designs: List<DesignItem>)

    @Query("UPDATE designs SET isFavorite = NOT isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: String)

    @Query("UPDATE designs SET viewCount = viewCount + 1 WHERE id = :id")
    suspend fun incrementViewCount(id: String)

    @Query("UPDATE designs SET styleTag = :tag WHERE id = :id")
    suspend fun updateStyleTag(id: String, tag: String)
}

@Dao
interface EstimationDao {
    @Query("SELECT * FROM estimations ORDER BY createdAt DESC")
    fun getAll(): Flow<List<EstimationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(estimation: EstimationEntity)
}

@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes ORDER BY createdAt DESC")
    fun getAll(): Flow<List<QuoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(quote: QuoteEntity)

    @Query("UPDATE quotes SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: String, status: String)
}

@Dao
interface PortfolioDao {
    @Query("SELECT * FROM portfolio ORDER BY createdAt DESC")
    fun getAll(): Flow<List<PortfolioItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: PortfolioItem)

    @Query("SELECT COUNT(*) FROM portfolio")
    suspend fun getCount(): Int

    @Query("UPDATE portfolio SET viewCount = viewCount + 1 WHERE id = :id")
    suspend fun incrementViewCount(id: String)
}
