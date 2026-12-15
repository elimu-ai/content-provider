package ai.elimu.content_provider.utils.converter

import ai.elimu.model.v2.gson.content.NumberGson
import android.database.Cursor
import android.util.Log

object CursorToNumberGsonConverter {

    private const val TAG = "CursorToNumberGsonConverter"

    fun getNumberGson(cursor: Cursor): NumberGson {
        Log.i(TAG, "getNumberGson")

        Log.i(TAG, "Arrays.toString(cursor.getColumnNames()): " + cursor.columnNames.contentToString())

        val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
        Log.i(TAG, "id: $id")

        val revisionNumber = cursor.getInt(cursor.getColumnIndexOrThrow("revisionNumber"))
        Log.i(TAG, "revisionNumber: $revisionNumber")

        val value = cursor.getInt(cursor.getColumnIndexOrThrow("value"))
        Log.i(TAG, "value: $value")

        val symbol = cursor.getString(cursor.getColumnIndexOrThrow("symbol"))
        Log.i(TAG, "symbol: \"$symbol\"")

        val number = NumberGson()
        number.id = id
        number.revisionNumber = revisionNumber
        number.value = value
        number.symbol = symbol

        return number
    }
}
