package ai.elimu.content_provider.room.entity

import androidx.room.Entity

/**
 * Links a [Video] to the [Number]s it is labeled with.
 *
 * For documentation, see [model](https://github.com/elimu-ai/webapp/tree/main/src/main/java/ai/elimu/model)
 */
@Entity(primaryKeys = ["Video_id", "numbers_id"])
class Video_Number {
    var Video_id: Long = 0L

    @JvmField
    var numbers_id: Long = 0L
}
