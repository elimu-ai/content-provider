package ai.elimu.content_provider.utils.converter

import ai.elimu.model.v2.enums.content.sound.Viseme
import ai.elimu.model.v2.gson.content.SoundGson
import android.database.Cursor
import android.util.Log

object CursorToSoundGsonConverter {
    
    private const val TAG = "CursorToSoundGsonConverter"
    
    @JvmStatic
    fun getSoundGson(cursor: Cursor): SoundGson {
        Log.i(TAG, "getSoundGson")

        Log.i(TAG,
            "Arrays.toString(cursor.getColumnNames()): " + cursor.columnNames.contentToString()
        )

        val columnIndexId = cursor.getColumnIndex("id")
        val id = cursor.getLong(columnIndexId)
        Log.i(TAG, "id: $id")

        val columnIndexRevisionNumber = cursor.getColumnIndex("revisionNumber")
        val revisionNumber = cursor.getInt(columnIndexRevisionNumber)
        Log.i(TAG, "revisionNumber: $revisionNumber")

        val columnIndexValueIpa = cursor.getColumnIndex("valueIpa")
        val valueIpa = cursor.getString(columnIndexValueIpa)
        Log.i(TAG, "valueIpa: \"$valueIpa\"")

        val columnIndexDiacritic = cursor.getColumnIndex("diacritic")
        val diacritic = (cursor.getInt(columnIndexDiacritic) == 1)
        Log.i(TAG, "diacritic: $diacritic")

        val columnIndexVisemes = cursor.getColumnIndex("visemes")
        val visemesAsString = cursor.getString(columnIndexVisemes)
        Log.i(TAG, "visemesAsString: ${visemesAsString}")
        var visemes: List<Viseme>? = null
        if (!visemesAsString.isNullOrBlank()) {
            // See Converters.kt
            visemes = visemesAsString.split(",")
                .filter { it.isNotBlank() }
                .map { Viseme.valueOf(it) }
        }

        val soundGson = SoundGson().apply {
            this.id = id
            this.revisionNumber = revisionNumber
            this.valueIpa = valueIpa
            this.diacritic = diacritic
            this.visemes = visemes
        }

        return soundGson
    }
}
