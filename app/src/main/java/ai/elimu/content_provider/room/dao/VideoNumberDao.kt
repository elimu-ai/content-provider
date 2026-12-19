package ai.elimu.content_provider.room.dao

import ai.elimu.content_provider.room.entity.Video_Number
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface VideoNumberDao {
    @Insert
    fun insert(videoNumber: Video_Number)

    @Query("DELETE FROM Video_Number WHERE Video_id = :videoId")
    fun delete(videoId: Long)

    @Query("DELETE FROM Video_Number")
    fun deleteAll()
}
