package ai.elimu.content_provider.provider

import ai.elimu.content_provider.BuildConfig
import ai.elimu.content_provider.util.SharedPreferencesHelper
import ai.elimu.content_provider.utils.SharedDataKeys
import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import android.util.Log

/**
 * Shares data managed by the Content Provider (e.g. the chosen language) with other apps.
 */
class SharedDataProvider : ContentProvider() {
    override fun onCreate(): Boolean {
        Log.i(TAG, "onCreate")
        return true
    }

    override fun query(
        uri: Uri,
        projection: Array<String>?,
        selection: String?,
        selectionArgs: Array<String>?,
        sortOrder: String?
    ): Cursor? {
        Log.i(TAG, "query")
        Log.i(TAG, "uri: $uri")

        val context = context ?: return null

        when (MATCHER.match(uri)) {
            CODE_SHARED_DATA -> {
                val cursor = MatrixCursor(arrayOf(SharedDataKeys.KEY_LANGUAGE))

                // The cursor remains empty until a language has been chosen
                SharedPreferencesHelper.getLanguage(context)?.let { language ->
                    cursor.addRow(arrayOf(language.isoCode))
                }

                return cursor
            }
            else -> {
                throw IllegalArgumentException("Unknown URI: $uri")
            }
        }
    }

    override fun getType(uri: Uri): String? {
        Log.i(TAG, "getType")

        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        Log.i(TAG, "insert")

        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<String>?
    ): Int {
        Log.i(TAG, "update")

        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
        Log.i(TAG, "delete")

        throw UnsupportedOperationException("Not yet implemented")
    }

    companion object {
        private const val TAG = "SharedDataProvider"
        private const val AUTHORITY = BuildConfig.APPLICATION_ID + ".provider.shared_data"
        private const val PATH_SHARED_DATA = "shared_data"
        private const val CODE_SHARED_DATA = 1
        private val MATCHER = UriMatcher(UriMatcher.NO_MATCH)

        init {
            MATCHER.addURI(AUTHORITY, PATH_SHARED_DATA, CODE_SHARED_DATA)
        }
    }
}
