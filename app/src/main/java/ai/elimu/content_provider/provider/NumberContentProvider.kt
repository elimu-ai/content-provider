package ai.elimu.content_provider.provider

import ai.elimu.content_provider.BuildConfig
import ai.elimu.content_provider.room.db.RoomDb
import ai.elimu.content_provider.room.entity.Number
import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import android.util.Log

class NumberContentProvider : ContentProvider() {
    override fun onCreate(): Boolean {
        Log.i(TAG, "onCreate")
        return true
    }

    /**
     * Handles query requests from clients.
     */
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

        val roomDb = RoomDb.getDatabase(context)
        val numberDao = roomDb.numberDao()

        val code = MATCHER.match(uri)
        Log.i(TAG, "code: $code")
        val cursor = when (code) {
            CODE_NUMBERS -> numberDao.loadAllOrderedByValueCursor()
            CODE_NUMBER_ID -> {
                // Extract the Number ID from the URI
                val numberId = uri.pathSegments[1].toLong()
                Log.i(TAG, "numberId: $numberId")
                numberDao.loadCursor(numberId)
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
        Log.i(TAG, "cursor: $cursor")

        cursor.setNotificationUri(context.contentResolver, uri)

        cursor.extras = prepareBundle()

        return cursor
    }

    /**
     * Prepare database column names needed by the Cursor-to-Gson converter in the `:utils` module.
     */
    private fun prepareBundle(): Bundle {
        Log.i(TAG, "prepareBundle")
        val bundle = Bundle().apply {
            putInt("version_code", BuildConfig.VERSION_CODE)
            putString("id", Number::id.name)
            putString("revision_number", Number::revisionNumber.name)
            putString("usage_count", Number::usageCount.name)
            putString("value", Number::value.name)
            putString("symbol", Number::symbol.name)
        }
        return bundle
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
        private const val TAG = "NumberContentProvider"
        private const val AUTHORITY = BuildConfig.APPLICATION_ID + ".provider.number_provider"
        private const val TABLE_NUMBERS = "numbers"
        private const val CODE_NUMBERS = 1
        private const val CODE_NUMBER_ID = 2
        private val MATCHER = UriMatcher(UriMatcher.NO_MATCH)

        init {
            MATCHER.addURI(AUTHORITY, TABLE_NUMBERS, CODE_NUMBERS)
            MATCHER.addURI(AUTHORITY, "$TABLE_NUMBERS/#", CODE_NUMBER_ID)
        }
    }
}
