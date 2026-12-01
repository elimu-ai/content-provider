package ai.elimu.content_provider.room.dao

import ai.elimu.content_provider.room.entity.Sound_Viseme
import android.database.Cursor
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SoundVisemeDao {
    @Insert
    fun insert(soundViseme: Sound_Viseme)

    @Query("SELECT * FROM Sound_Viseme WHERE Sound_id = :soundId ORDER BY visemes_ORDER")
    fun loadAllBySoundCursor(soundId: Long?): Cursor

    @Query("DELETE FROM Sound_Viseme")
    fun deleteAll()
}
