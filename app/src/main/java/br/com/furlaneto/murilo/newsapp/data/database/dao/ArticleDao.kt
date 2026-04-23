package br.com.furlaneto.murilo.newsapp.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import br.com.furlaneto.murilo.newsapp.data.database.model.ArticleModel
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(article: ArticleModel)

    @Delete
    suspend fun deleteFavorite(article: ArticleModel)

    @Query("SELECT * FROM articles")
    fun getAllFavorites(): Flow<List<ArticleModel>>
}