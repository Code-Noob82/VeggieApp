package de.syntax_institut.theveggieapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_meals")
data class FavoriteMeal(
    @PrimaryKey
    val mealName: String = "",
    val mealImageURL: String = ""
)