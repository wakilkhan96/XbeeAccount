/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.xbit.xbeeaccount.data.db.dao.ProfileInfoDao
import com.xbit.xbeeaccount.data.db.entity.ProfileInfoEntity

@Database(
    entities = [ProfileInfoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileInfoDao(): ProfileInfoDao
}