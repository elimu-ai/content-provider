package ai.elimu.content_provider.utils.converter

import ai.elimu.model.v2.enums.content.LiteracySkill
import ai.elimu.model.v2.enums.content.NumeracySkill
import ai.elimu.model.v2.enums.content.VideoFormat
import ai.elimu.model.v2.gson.content.ImageGson
import ai.elimu.model.v2.gson.content.VideoGson
import android.database.Cursor
import android.util.Log

object CursorToVideoGsonConverter {
    private val TAG: String = CursorToVideoGsonConverter::class.java.name

    fun getVideoGson(cursor: Cursor): VideoGson {
        Log.i(TAG, "getVideoGson")
        Log.i(TAG, "Arrays.toString(cursor.getColumnNames()): "
                + cursor.columnNames.contentToString())
        if (cursor.isBeforeFirst && !cursor.moveToFirst()) {
            throw IllegalArgumentException("Cursor must be positioned on a valid row")
        }
        val columnId = cursor.getColumnIndex("id")
        if (columnId == -1) {
            throw IllegalArgumentException("Column 'id' not found in cursor")
        }
        val id = cursor.getLong(columnId)
        Log.i(TAG, "id: $id")

        val columnRevisionNumber = cursor.getColumnIndex("revisionNumber")
        if (columnRevisionNumber == -1) {
            throw IllegalArgumentException("Column 'revisionNumber' not found in cursor")
        }
        val revisionNumber = cursor.getInt(columnRevisionNumber)
        Log.i(TAG, "revisionNumber: $revisionNumber")

        val columnTitle = cursor.getColumnIndex("title")
        if (columnTitle == -1) {
            throw IllegalArgumentException("Column 'title' not found in cursor")
        }
        val title = cursor.getString(columnTitle)
        Log.i(TAG, "title: \"$title\"")

        val columnVideoFormat = cursor.getColumnIndex("videoFormat")
        if (columnVideoFormat == -1) {
            throw IllegalArgumentException("Column 'videoFormat' not found in cursor")
        }
        val videoFormatAsString = cursor.getString(columnVideoFormat)
        Log.i(TAG, "videoFormatAsString: $videoFormatAsString")
        val videoFormat = try {
            VideoFormat.valueOf(videoFormatAsString)
        } catch (e: IllegalArgumentException) {
            Log.e(TAG, "Invalid video format: $videoFormatAsString", e)
            throw IllegalArgumentException("Invalid video format: $videoFormatAsString", e)
        }
        Log.i(TAG, "videoFormat: $videoFormat")

        val columnPosterImageId = cursor.getColumnIndex("posterImageId")
        if (columnPosterImageId == -1) {
            throw IllegalArgumentException("Column 'posterImageId' not found in cursor")
        }
        val posterImageId = cursor.getLong(columnPosterImageId)
        Log.i(TAG, "posterImageId: ${posterImageId}")
        val posterImage = ImageGson()
        posterImage.id = posterImageId

        // Optional, since older versions of the Content Provider don't have this column
        val columnSubtitles = cursor.getColumnIndex("subtitles")
        val subtitles = if (columnSubtitles == -1) null else cursor.getString(columnSubtitles)
        Log.i(TAG, "subtitles length: ${subtitles?.length}")

        // See Converters.kt
        val columnLiteracySkills = cursor.getColumnIndex("literacySkills")
        if (columnLiteracySkills == -1) {
            throw IllegalArgumentException("Column 'literacySkills' not found in cursor")
        }
        val literacySkillsAsString = cursor.getString(columnLiteracySkills)
        Log.i(TAG, "literacySkillsAsString: $literacySkillsAsString")
        var literacySkills: Set<LiteracySkill>? = null
        if (!literacySkillsAsString.isNullOrBlank()) {
            literacySkills = literacySkillsAsString.split(",")
                .filter { it.isNotBlank() }
                .map { LiteracySkill.valueOf(it) }
                .toSet()
        }

        val columnNumeracySkills = cursor.getColumnIndex("numeracySkills")
        if (columnNumeracySkills == -1) {
            throw IllegalArgumentException("Column 'numeracySkills' not found in cursor")
        }
        val numeracySkillsAsString = cursor.getString(columnNumeracySkills)
        Log.i(TAG, "numeracySkillsAsString: $numeracySkillsAsString")
        var numeracySkills: Set<NumeracySkill>? = null
        if (!numeracySkillsAsString.isNullOrBlank()) {
            numeracySkills = numeracySkillsAsString.split(",")
                .filter { it.isNotBlank() }
                .map { NumeracySkill.valueOf(it) }
                .toSet()
        }

        val video = VideoGson()
        video.id = id
        video.revisionNumber = revisionNumber
        video.title = title
        video.videoFormat = videoFormat
        video.posterImage = posterImage
        video.subtitles = subtitles
        video.literacySkills = literacySkills
        video.numeracySkills = numeracySkills
        return video
    }
}
