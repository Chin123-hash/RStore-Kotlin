package com.example.inventory.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Database class with a singleton Instance object.
 */
@Database(entities = [Item::class, User::class, Sales::class, Material::class], version = 4, exportSchema = false)
abstract class RStoreDatabase : RoomDatabase() {

    abstract fun itemDao(): ItemDao
    abstract fun userDao() : UserDao
    abstract fun salesDao() : SalesDao
    abstract fun materialDao(): MaterialDao

    companion object {
        @Volatile
        private var Instance: RStoreDatabase? = null

        fun getDatabase(context: Context): RStoreDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, RStoreDatabase::class.java, "item_database")
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4)
                    .build()
                    .also { Instance = it }
            }
        }

        // Migration from version 1 to 2: Adds user table
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    CREATE TABLE user (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        name TEXT NOT NULL,
                        password TEXT NOT NULL,
                        role TEXT NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        // Migration from version 2 to 3: Adds sales table
        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    CREATE TABLE sales (
                        salesId INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        itemId INTEGER NOT NULL,
                        quantitySold INTEGER NOT NULL,
                        totalPrice REAL NOT NULL,
                        FOREIGN KEY(itemId) REFERENCES item(id) ON DELETE CASCADE
                    )
                    """.trimIndent()
                )
            }
        }

        // Migration from version 3 to 4: Adds material table
        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(database: SupportSQLiteDatabase) {
                // First, check if the "material" table already exists
                val cursor = database.query("SELECT name FROM sqlite_master WHERE type='table' AND name='material'")
                if (!cursor.moveToNext()) {
                    // If table doesn't exist, create it
                    database.execSQL(
                        """
                        CREATE TABLE materials (
                            id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                            name TEXT NOT NULL,
                            brand TEXT NOT NULL,
                            amount INTEGER NOT NULL,
                            usage INTEGER NOT NULL
                        )
                        """.trimIndent()
                    )
                }
                cursor.close()
            }
        }
    }
}
