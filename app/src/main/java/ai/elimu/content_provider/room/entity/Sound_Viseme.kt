package ai.elimu.content_provider.room.entity

import ai.elimu.model.v2.enums.content.sound.Viseme
import androidx.room.Entity

/**
 * For documentation, see [model](https://github.com/elimu-ai/webapp/tree/main/src/main/java/ai/elimu/model)
 */
@Entity(primaryKeys = ["Sound_id", "visemes_ORDER"])
class Sound_Viseme {
    var Sound_id: Long = 0L

    lateinit var visemes: Viseme

    @JvmField
    var visemes_ORDER: Int = 0
}
