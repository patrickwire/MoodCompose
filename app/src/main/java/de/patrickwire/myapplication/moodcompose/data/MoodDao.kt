package de.patrickwire.myapplication.moodcompose.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao {
    @Insert
    suspend fun insert(mood: Mood)

    @Query("SELECT * FROM Mood ORDER BY timestamp DESC")
    fun getAllMoods(): Flow<List<Mood>>
}
