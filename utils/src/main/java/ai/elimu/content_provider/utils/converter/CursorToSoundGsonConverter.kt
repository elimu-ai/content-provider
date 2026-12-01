package ai.elimu.content_provider.utils.converter

import ai.elimu.model.v2.enums.content.sound.Viseme
import ai.elimu.model.v2.gson.content.SoundGson
import android.content.Context
import android.database.Cursor
import android.util.Log
import androidx.core.net.toUri

object CursorToSoundGsonConverter {
    
    private const val TAG = "CursorToSoundGsonConverter"
    
    @JvmStatic
    fun getSoundGson(
        cursor: Cursor,
        context: Context,
        contentProviderApplicationId: String
    ): SoundGson {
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

        val visemes = getVisemes(id, context, contentProviderApplicationId)

        val soundGson = SoundGson().apply {
            this.id = id
            this.revisionNumber = revisionNumber
            this.valueIpa = valueIpa
            this.visemes = visemes
        }

        return soundGson
    }

    /**
     * Returns the Sound's visemes (mouth shapes), in the order they are made. Returns an empty list
     * if the Sound has no visemes, or if they cannot be fetched from the Content Provider.
     */
    private fun getVisemes(
        soundId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): List<Viseme> {
        val visemes = mutableListOf<Viseme>()

        val visemesUri =
            "content://$contentProviderApplicationId.provider.sound_provider/visemes/by-sound-id/$soundId".toUri()
        Log.i(TAG, "visemesUri: $visemesUri")

        val visemesCursor = try {
            context.contentResolver.query(visemesUri, null, null, null, null)
        } catch (e: IllegalArgumentException) {
            // Older versions of the Content Provider app do not support this URI
            Log.e(TAG, "Unable to query visemes", e)
            null
        }
        if (visemesCursor == null) {
            Log.e(TAG, "visemesCursor == null")
        } else {
            visemesCursor.use {
                while (it.moveToNext()) {
                    val value = it.getString(it.getColumnIndexOrThrow("visemes"))
                    // Skip values added in a newer model version than the one used by this library
                    val viseme = Viseme.values().find { entry -> entry.name == value }
                    if (viseme == null) {
                        Log.w(TAG, "Unknown viseme: \"$value\"")
                    } else {
                        visemes.add(viseme)
                    }
                }
            }
        }
        Log.i(TAG, "visemes: $visemes")

        return visemes
    }
}
