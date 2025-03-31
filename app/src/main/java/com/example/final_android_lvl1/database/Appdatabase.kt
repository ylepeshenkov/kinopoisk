package com.example.final_android_lvl1.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.final_android_lvl1.database.entity.CollectionFilm
import com.example.final_android_lvl1.database.entity.CollectionFilmDao
import com.example.final_android_lvl1.database.entity.CustomCollection
import com.example.final_android_lvl1.database.entity.CustomCollectionDao
import com.example.final_android_lvl1.database.entity.FavoriteFilm
import com.example.final_android_lvl1.database.entity.FavoriteFilmDao
import com.example.final_android_lvl1.database.entity.HistoryDao
import com.example.final_android_lvl1.database.entity.HistoryItem
import com.example.final_android_lvl1.database.entity.IWatchedThisFilm
import com.example.final_android_lvl1.database.entity.IWatchedThisFilmDao
import com.example.final_android_lvl1.database.entity.WatchlistFilm
import com.example.final_android_lvl1.database.entity.WatchlistFilmDao

@Database(
    entities = [
        IWatchedThisFilm::class,
        FavoriteFilm::class,
        WatchlistFilm::class,
        CustomCollection::class,
        CollectionFilm::class,
        HistoryItem::class
    ],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun watchedFilmDao(): IWatchedThisFilmDao
    abstract fun favoriteFilmDao(): FavoriteFilmDao
    abstract fun watchlistFilmDao(): WatchlistFilmDao
    abstract fun customCollectionDao(): CustomCollectionDao
    abstract fun collectionFilmDao(): CollectionFilmDao
    abstract fun historyDao(): HistoryDao


    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("""
                    CREATE TABLE history_items (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        itemId INTEGER NOT NULL,
                        type TEXT NOT NULL,
                        name TEXT NOT NULL,
                        posterUrl TEXT,
                        accessedAt INTEGER NOT NULL
                    )
                """)
            }
        }

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "film_database"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
