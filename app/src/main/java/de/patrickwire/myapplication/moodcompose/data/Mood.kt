package de.patrickwire.myapplication.moodcompose.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Mood(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val emoji: String,
    val timestamp: Long = System.currentTimeMillis()
)
