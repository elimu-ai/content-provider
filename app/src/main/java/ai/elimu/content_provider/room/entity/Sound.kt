package ai.elimu.content_provider.room.entity

import ai.elimu.model.v2.enums.content.sound.Viseme
import androidx.room.Entity

/**
 * For documentation, see [model](https://github.com/elimu-ai/webapp/tree/main/src/main/java/ai/elimu/model)
 */
@Entity
class Sound : Content() {
    @JvmField
    var valueIpa: String? = null

    @JvmField
    var diacritic: Boolean? = null

    @JvmField
    var visemes: List<Viseme>? = null
}
