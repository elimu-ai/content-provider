package ai.elimu.content_provider.utils

import ai.elimu.content_provider.utils.converter.CursorToEmojiGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToImageGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToLetterGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToLetterSoundGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToNumberGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToStoryBookChapterGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToStoryBookGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToVideoGsonConverter
import ai.elimu.content_provider.utils.converter.CursorToWordGsonConverter
import ai.elimu.model.v2.enums.content.LiteracySkill
import ai.elimu.model.v2.enums.content.NumeracySkill
import ai.elimu.model.v2.gson.content.EmojiGson
import ai.elimu.model.v2.gson.content.ImageGson
import ai.elimu.model.v2.gson.content.LetterGson
import ai.elimu.model.v2.gson.content.LetterSoundGson
import ai.elimu.model.v2.gson.content.NumberGson
import ai.elimu.model.v2.gson.content.StoryBookChapterGson
import ai.elimu.model.v2.gson.content.StoryBookGson
import ai.elimu.model.v2.gson.content.StoryBookParagraphGson
import ai.elimu.model.v2.gson.content.VideoGson
import ai.elimu.model.v2.gson.content.WordGson
import android.content.Context
import android.util.Log
import android.widget.Toast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.core.net.toUri

object ContentProviderUtil {

    private const val TAG = "ContentProviderUtil"

    /**
     * This method is only meant to be used for testing purposes during development. For production,
     * use [.getAvailableLetterGsons] instead.
     */
    @Deprecated("Use getAllLetterSoundGsons instead")
    fun getAllLetterGsons(
        context: Context,
        contentProviderApplicationId: String
    ): List<LetterGson> {
        Log.i(TAG, "getAllLetterGsons")

        val letterGsons: MutableList<LetterGson> = ArrayList()

        val uri =
            "content://$contentProviderApplicationId.provider.letter_provider/letters".toUri()
        Log.i(TAG, "uri: $uri")
        val cursor = context.contentResolver.query(uri, null, null, null, null)
        Log.i(TAG, "cursor: $cursor")
        if (cursor == null) {
            Log.e(TAG, "cursor == null")
            Toast.makeText(context, "cursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "cursor.getCount(): " + cursor.count)
            if (cursor.count == 0) {
                Log.e(TAG, "cursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    cursor.moveToNext()

                    // Convert from Room to Gson
                    val letterGson = CursorToLetterGsonConverter.getLetterGson(cursor)

                    letterGsons.add(letterGson)

                    isLast = cursor.isLast
                }
                cursor.close()
                Log.i(TAG, "cursor.isClosed(): " + cursor.isClosed)
            }
        }

        return letterGsons
    }

    /**
     * This method is only meant to be used for testing purposes during development. For production,
     * use [.getAvailableLetterSoundGsons] instead.
     */
    fun getAllLetterSoundGsons(
        context: Context,
        contentProviderApplicationId: String
    ): List<LetterSoundGson> {
        Log.i(TAG, "getAllLetterSoundGsons")

        val letterSoundGsons: MutableList<LetterSoundGson> = ArrayList()

        val uri =
            "content://$contentProviderApplicationId.provider.letter_sound_provider/letter_sounds".toUri()
        Log.i(TAG, "uri: $uri")
        val cursor = context.contentResolver.query(uri, null, null, null, null)
        Log.i(TAG, "cursor: $cursor")
        if (cursor == null) {
            Log.e(TAG, "cursor == null")
            Toast.makeText(context, "cursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "cursor.getCount(): " + cursor.count)
            if (cursor.count == 0) {
                Log.e(TAG, "cursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    cursor.moveToNext()

                    // Convert from Room to Gson
                    val letterSoundGson = CursorToLetterSoundGsonConverter.getLetterSoundGson(
                        cursor,
                        context,
                        contentProviderApplicationId
                    )

                    letterSoundGsons.add(letterSoundGson)

                    isLast = cursor.isLast
                }
                cursor.close()
                Log.i(TAG, "cursor.isClosed(): " + cursor.isClosed)
            }
        }

        return letterSoundGsons
    }

    /**
     * Returns the letter-sounds associated with the given word.
     *
     * Matches are looked up in the `Word_LetterSound` table. Returns an empty list if the word
     * has no letter-sounds.
     */
    fun getLetterSoundGsons(
        wordId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): List<LetterSoundGson> {
        Log.i(TAG, "getLetterSoundGsons")

        val letterSoundGsons: MutableList<LetterSoundGson> = ArrayList()

        val letterSoundsUri =
            "content://$contentProviderApplicationId.provider.letter_sound_provider/letter_sounds/by-word-id/$wordId".toUri()
        Log.i(TAG, "letterSoundsUri: $letterSoundsUri")

        val letterSoundsCursor =
            context.contentResolver.query(letterSoundsUri, null, null, null, null)
        Log.i(TAG, "letterSoundsCursor: $letterSoundsCursor")

        if (letterSoundsCursor == null) {
            Log.e(TAG, "letterSoundsCursor == null")
            Toast.makeText(context, "letterSoundsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "letterSoundsCursor.getCount(): ${letterSoundsCursor.count}")

            letterSoundsCursor.use {
                while (it.moveToNext()) {
                    val letterSoundGson = CursorToLetterSoundGsonConverter.getLetterSoundGson(
                        it,
                        context,
                        contentProviderApplicationId
                    )
                    letterSoundGsons.add(letterSoundGson)
                }
            }
            Log.i(TAG, "letterSoundsCursor.isClosed(): ${letterSoundsCursor.isClosed}")
        }
        Log.i(TAG, "letterSoundGsons.size(): ${letterSoundGsons.size}")

        return letterSoundGsons
    }

    /**
     * Returns all numbers, ordered by their numeric value.
     */
    fun getAllNumberGsons(
        context: Context,
        contentProviderApplicationId: String
    ): List<NumberGson> {
        Log.i(TAG, "getAllNumberGsons")

        val numberGsons: MutableList<NumberGson> = ArrayList()

        val numbersUri =
            "content://$contentProviderApplicationId.provider.number_provider/numbers".toUri()
        Log.i(TAG, "numbersUri: $numbersUri")

        val numbersCursor = context.contentResolver.query(numbersUri, null, null, null, null)
        Log.i(TAG, "numbersCursor: $numbersCursor")

        if (numbersCursor == null) {
            Log.e(TAG, "numbersCursor == null")
            Toast.makeText(context, "numbersCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "numbersCursor.getCount(): ${numbersCursor.count}")

            numbersCursor.use {
                while (it.moveToNext()) {
                    // Convert from Cursor to Gson
                    val numberGson = CursorToNumberGsonConverter.getNumberGson(it)
                    numberGsons.add(numberGson)
                }
            }
            Log.i(TAG, "numbersCursor.isClosed(): ${numbersCursor.isClosed}")
        }
        Log.i(TAG, "numberGsons.size(): ${numberGsons.size}")

        return numberGsons
    }

    /**
     * This method is only meant to be used for testing purposes during development. For production,
     * use [.getAvailableWordGsons] instead.
     */
    fun getAllWordGsons(context: Context, contentProviderApplicationId: String): List<WordGson> {
        Log.i(TAG, "getAllWordGsons")

        val wordGsons: MutableList<WordGson> = ArrayList()

        val wordsUri =
            "content://$contentProviderApplicationId.provider.word_provider/words".toUri()
        Log.i(TAG, "wordsUri: $wordsUri")
        val wordsCursor = context.contentResolver.query(wordsUri, null, null, null, null)
        Log.i(TAG, "wordsCursor: $wordsCursor")
        if (wordsCursor == null) {
            Log.e(TAG, "wordsCursor == null")
            Toast.makeText(context, "wordsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordsCursor.getCount(): " + wordsCursor.count
            )
            if (wordsCursor.count == 0) {
                Log.e(TAG, "wordsCursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    wordsCursor.moveToNext()

                    // Convert from Room to Gson
                    val wordGson = CursorToWordGsonConverter.getWordGson(wordsCursor)

                    wordGsons.add(wordGson)

                    isLast = wordsCursor.isLast
                }

                wordsCursor.close()
                Log.i(
                    TAG,
                    "wordsCursor.isClosed(): " + wordsCursor.isClosed
                )
            }
        }
        Log.i(TAG, "wordGsons.size(): " + wordGsons.size)

        return wordGsons
    }

    fun getWordGson(
        wordId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): WordGson? {
        Log.i(TAG, "getWordGson")

        var wordGson: WordGson? = null

        val wordUri =
            "content://$contentProviderApplicationId.provider.word_provider/words/$wordId".toUri()
        Log.i(TAG, "wordUri: $wordUri")
        val wordCursor = context.contentResolver.query(wordUri, null, null, null, null)
        Log.i(TAG, "wordCursor: $wordCursor")
        if (wordCursor == null) {
            Log.e(TAG, "wordCursor == null")
            Toast.makeText(context, "wordCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordCursor.getCount(): " + wordCursor.count
            )
            if (wordCursor.count == 0) {
                Log.e(TAG, "wordCursor.getCount() == 0")
            } else {
                wordCursor.moveToFirst()

                // Convert from Room to Gson
                wordGson = CursorToWordGsonConverter.getWordGson(wordCursor)

                wordCursor.close()
                Log.i(
                    TAG,
                    "wordCursor.isClosed(): " + wordCursor.isClosed
                )
            }
        }
        Log.i(TAG, "wordGson: $wordGson")

        return wordGson
    }

    fun getAllEmojiGsons(
        wordId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): List<EmojiGson> {
        Log.i(TAG, "getAllEmojiGsons")

        val emojiGsons: MutableList<EmojiGson> = ArrayList()

        val emojisUri =
            "content://$contentProviderApplicationId.provider.emoji_provider/emojis/by-word-label-id/$wordId".toUri()
        Log.i(TAG, "emojisUri: $emojisUri")
        val emojisCursor = context.contentResolver.query(emojisUri, null, null, null, null)
        Log.i(TAG, "emojisCursor: $emojisCursor")
        if (emojisCursor == null) {
            Log.e(TAG, "emojisCursor == null")
            Toast.makeText(context, "emojisCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "emojisCursor.getCount(): " + emojisCursor.count
            )
            if (emojisCursor.count == 0) {
                Log.e(TAG, "emojisCursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    emojisCursor.moveToNext()

                    // Convert from Room to Gson
                    val emojiGson = CursorToEmojiGsonConverter.getEmojiGson(emojisCursor)

                    emojiGsons.add(emojiGson)

                    isLast = emojisCursor.isLast
                }

                emojisCursor.close()
                Log.i(
                    TAG,
                    "emojisCursor.isClosed(): " + emojisCursor.isClosed
                )
            }
        }
        Log.i(TAG, "emojiGsons.size(): " + emojiGsons.size)

        return emojiGsons
    }

    fun getImageGson(
        imageId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): ImageGson? {
        Log.i(TAG, "getImageGson")

        var imageGson: ImageGson? = null

        val imageUri =
            "content://$contentProviderApplicationId.provider.image_provider/images/$imageId".toUri()
        Log.i(TAG, "imageUri: $imageUri")
        val imageCursor = context.contentResolver.query(imageUri, null, null, null, null)
        Log.i(TAG, "imageCursor: $imageCursor")
        if (imageCursor == null) {
            Log.e(TAG, "imageCursor == null")
            Toast.makeText(context, "imageCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "imageCursor.getCount(): " + imageCursor.count
            )
            if (imageCursor.count == 0) {
                Log.e(TAG, "imageCursor.getCount() == 0")
            } else {
                imageCursor.moveToFirst()

                // Convert from Room to Gson
                imageGson = CursorToImageGsonConverter.getImageGson(imageCursor)

                imageCursor.close()
                Log.i(
                    TAG,
                    "imageCursor.isClosed(): " + imageCursor.isClosed
                )
            }
        }
        Log.i(TAG, "imageGson: $imageGson")

        return imageGson
    }

    fun getAllImageGsons(
        context: Context,
        contentProviderApplicationId: String
    ): List<ImageGson> {
        Log.i(TAG, "getAllImageGsons")

        val imageGsons: MutableList<ImageGson> = ArrayList()

        val imagesUri =
            "content://$contentProviderApplicationId.provider.image_provider/images".toUri()
        Log.i(TAG, "imagesUri: $imagesUri")

        val imagesCursor = context.contentResolver.query(imagesUri, null, null, null, null)
        Log.i(TAG, "imagesCursor: $imagesCursor")

        if (imagesCursor == null) {
            Log.e(TAG, "imagesCursor == null")
            Toast.makeText(context, "imagesCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "imagesCursor.getCount(): ${imagesCursor.count}")

            if (imagesCursor.count == 0) {
                Log.e(TAG, "imagesCursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    imagesCursor.moveToNext()

                    // Convert from Cursor to Gson
                    val imageGson = CursorToImageGsonConverter.getImageGson(imagesCursor)
                    imageGsons.add(imageGson)

                    isLast = imagesCursor.isLast
                }

                imagesCursor.close()
                Log.i(TAG, "imagesCursor.isClosed(): ${imagesCursor.isClosed}")
            }
        }
        Log.i(TAG, "imageGsons.size(): ${imageGsons.size}")

        return imageGsons
    }

    /**
     * Returns the images labelled with the given word, e.g. images of a cat for the word "cat".
     *
     * Matches are looked up in the `Image_Word` table. Returns an empty list if no images are
     * labelled with the word.
     */
    fun getImageGsons(
        wordId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): List<ImageGson> {
        Log.i(TAG, "getImageGsons")

        val imageGsons: MutableList<ImageGson> = ArrayList()

        val imagesUri =
            "content://$contentProviderApplicationId.provider.image_provider/images/by-word-label-id/$wordId".toUri()
        Log.i(TAG, "imagesUri: $imagesUri")

        val imagesCursor = context.contentResolver.query(imagesUri, null, null, null, null)
        Log.i(TAG, "imagesCursor: $imagesCursor")

        if (imagesCursor == null) {
            Log.e(TAG, "imagesCursor == null")
            Toast.makeText(context, "imagesCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "imagesCursor.getCount(): ${imagesCursor.count}")

            imagesCursor.use {
                while (it.moveToNext()) {
                    // Convert from Cursor to Gson
                    val imageGson = CursorToImageGsonConverter.getImageGson(it)
                    imageGsons.add(imageGson)
                }
            }
            Log.i(TAG, "imagesCursor.isClosed(): ${imagesCursor.isClosed}")
        }
        Log.i(TAG, "imageGsons.size(): ${imageGsons.size}")

        return imageGsons
    }

    /**
     * Returns the words (labels) of the given image, e.g. the word "cat" for an image of a cat.
     *
     * Returns an empty list if the image has no words.
     */
    fun getImageWordGsons(
        imageId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): List<WordGson> {
        Log.i(TAG, "getImageWordGsons")

        val wordGsons: MutableList<WordGson> = ArrayList()

        val imageWordsUri =
            "content://$contentProviderApplicationId.provider.image_word_provider/image_words/by-image-id/$imageId".toUri()
        Log.i(TAG, "imageWordsUri: $imageWordsUri")

        val imageWordsCursor = context.contentResolver.query(imageWordsUri, null, null, null, null)
        Log.i(TAG, "imageWordsCursor: $imageWordsCursor")

        if (imageWordsCursor == null) {
            Log.e(TAG, "imageWordsCursor == null")
            Toast.makeText(context, "imageWordsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "imageWordsCursor.getCount(): ${imageWordsCursor.count}")

            imageWordsCursor.use {
                while (it.moveToNext()) {
                    // Convert from Cursor to Gson
                    val wordGson = CursorToWordGsonConverter.getWordGson(it)
                    wordGsons.add(wordGson)
                }
            }
            Log.i(TAG, "imageWordsCursor.isClosed(): ${imageWordsCursor.isClosed}")
        }
        Log.i(TAG, "wordGsons.size(): ${wordGsons.size}")

        return wordGsons
    }

    fun getAllStoryBookGsons(
        context: Context,
        contentProviderApplicationId: String
    ): List<StoryBookGson> {
        Log.i(TAG, "getAllStoryBookGsons")

        val storyBookGsons: MutableList<StoryBookGson> = ArrayList()

        val storyBooksUri =
            "content://$contentProviderApplicationId.provider.storybook_provider/storybooks".toUri()
        Log.i(
            TAG,
            "storyBooksUri: $storyBooksUri"
        )
        val storyBooksCursor = context.contentResolver.query(storyBooksUri, null, null, null, null)
        Log.i(
            TAG,
            "storyBooksCursor: $storyBooksCursor"
        )
        if (storyBooksCursor == null) {
            Log.e(TAG, "storyBooksCursor == null")
            Toast.makeText(context, "storyBooksCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "storyBooksCursor.getCount(): " + storyBooksCursor.count
            )
            if (storyBooksCursor.count == 0) {
                Log.e(TAG, "storyBooksCursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    storyBooksCursor.moveToNext()

                    // Convert from Room to Gson
                    val storyBookGson =
                        CursorToStoryBookGsonConverter.getStoryBookGson(storyBooksCursor)

                    storyBookGsons.add(storyBookGson)

                    isLast = storyBooksCursor.isLast
                }

                storyBooksCursor.close()
                Log.i(
                    TAG,
                    "storyBooksCursor.isClosed(): " + storyBooksCursor.isClosed
                )
            }
        }
        Log.i(TAG, "storyBookGsons.size(): " + storyBookGsons.size)

        return storyBookGsons
    }

    fun getStoryBookGson(
        storyBookId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): StoryBookGson? {
        Log.i(TAG, "getStoryBookGson")

        var storyBookGson: StoryBookGson? = null

        val storyBookUri =
            "content://$contentProviderApplicationId.provider.storybook_provider/storybooks/$storyBookId".toUri()
        Log.i(TAG, "storyBookUri: $storyBookUri")
        val storyBookCursor = context.contentResolver.query(storyBookUri, null, null, null, null)
        Log.i(
            TAG,
            "storyBookCursor: $storyBookCursor"
        )
        if (storyBookCursor == null) {
            Log.e(TAG, "storyBookCursor == null")
            Toast.makeText(context, "storyBookCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "storyBookCursor.getCount(): " + storyBookCursor.count
            )
            if (storyBookCursor.count == 0) {
                Log.e(TAG, "storyBookCursor.getCount() == 0")
            } else {
                storyBookCursor.moveToFirst()

                // Convert from Room to Gson
                storyBookGson = CursorToStoryBookGsonConverter.getStoryBookGson(storyBookCursor)

                storyBookCursor.close()
                Log.i(
                    TAG,
                    "storyBookCursor.isClosed(): " + storyBookCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "storyBookGson: $storyBookGson"
        )

        return storyBookGson
    }

    fun getStoryBookChapterGsons(
        storyBookId: Long,
        context: Context,
        contentProviderApplicationId: String
    ): List<StoryBookChapterGson> {
        Log.i(TAG, "getStoryBookChapterGsons")

        val storyBookChapterGsons: MutableList<StoryBookChapterGson> = ArrayList()

        // Prepend cover image and book title as its own chapter
        val coverChapterGson = StoryBookChapterGson()
        val storyBookGson = getStoryBookGson(storyBookId, context, contentProviderApplicationId)
        if (storyBookGson!!.coverImage != null) {
            val coverImageGson =
                getImageGson(storyBookGson.coverImage.id, context, contentProviderApplicationId)
            coverChapterGson.image = coverImageGson
        }
        val coverParagraphGsons: MutableList<StoryBookParagraphGson> = ArrayList()
        val coverTitleParagraphGson = StoryBookParagraphGson()
        coverTitleParagraphGson.originalText = storyBookGson.title
        coverParagraphGsons.add(coverTitleParagraphGson)
        // TODO: add storybook description (if available)
        coverChapterGson.storyBookParagraphs = coverParagraphGsons
        storyBookChapterGsons.add(coverChapterGson)

        val storyBookChaptersUri =
            "content://$contentProviderApplicationId.provider.storybook_provider/storybooks/$storyBookId/chapters".toUri()
        Log.i(
            TAG,
            "storyBookChaptersUri: $storyBookChaptersUri"
        )
        val storyBookChaptersCursor =
            context.contentResolver.query(storyBookChaptersUri, null, null, null, null)
        Log.i(
            TAG,
            "storyBookChaptersCursor: $storyBookChaptersCursor"
        )
        if (storyBookChaptersCursor == null) {
            Log.e(TAG, "storyBookChaptersCursor == null")
            Toast.makeText(context, "storyBookChaptersCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "storyBookChaptersCursor.getCount(): " + storyBookChaptersCursor.count
            )
            if (storyBookChaptersCursor.count == 0) {
                Log.e(
                    TAG,
                    "storyBookChaptersCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    storyBookChaptersCursor.moveToNext()

                    // Convert from Room to Gson
                    val storyBookChapterGson =
                        CursorToStoryBookChapterGsonConverter.getStoryBookChapterGson(
                            storyBookChaptersCursor,
                            context,
                            contentProviderApplicationId
                        )

                    storyBookChapterGsons.add(storyBookChapterGson)

                    isLast = storyBookChaptersCursor.isLast
                }

                storyBookChaptersCursor.close()
                Log.i(
                    TAG,
                    "storyBookChaptersCursor.isClosed(): " + storyBookChaptersCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "storyBookChapterGsons.size(): " + storyBookChapterGsons.size
        )

        return storyBookChapterGsons
    }

    suspend fun getAllVideoGsons(
        context: Context,
        contentProviderApplicationId: String
    ): List<VideoGson> {
        Log.i(ContentProviderUtil::class.java.name, "getAllVideoGsons")

        val videoGsons: MutableList<VideoGson> = ArrayList()

        val videosUri =
            "content://$contentProviderApplicationId.provider.video_provider/videos".toUri()
        Log.i(
            ContentProviderUtil::class.java.name,
            "videosUri: $videosUri"
        )
        val videosCursor = context.contentResolver.query(videosUri, null, null, null, null)
        Log.i(
            ContentProviderUtil::class.java.name,
            "videosCursor: $videosCursor"
        )
        if (videosCursor == null) {
            Log.e(ContentProviderUtil::class.java.name, "videosCursor == null")
            withContext(Dispatchers.Main) {
                Toast.makeText(context, "videosCursor == null", Toast.LENGTH_LONG).show()
            }
        } else {
            Log.i(
                ContentProviderUtil::class.java.name,
                "videosCursor.getCount(): " + videosCursor.count
            )
            if (videosCursor.count == 0) {
                Log.e(ContentProviderUtil::class.java.name, "videosCursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    videosCursor.moveToNext()

                    // Convert from Room to Gson
                    val videoGson = CursorToVideoGsonConverter.getVideoGson(videosCursor)
                    videoGsons.add(videoGson)

                    isLast = videosCursor.isLast
                }

                videosCursor.close()
                Log.i(
                    ContentProviderUtil::class.java.name,
                    "videosCursor.isClosed(): " + videosCursor.isClosed
                )
            }
        }
        Log.i(ContentProviderUtil::class.java.name, "videoGsons.size(): " + videoGsons.size)

        return videoGsons
    }

    /**
     * Returns the videos that teach the given literacy skill.
     */
    suspend fun getVideoGsonsByLiteracySkill(
        context: Context,
        contentProviderApplicationId: String,
        literacySkill: LiteracySkill
    ): List<VideoGson> {
        Log.i(TAG, "getVideoGsonsByLiteracySkill: $literacySkill")

        return getAllVideoGsons(context, contentProviderApplicationId)
            .filter { it.literacySkills?.contains(literacySkill) == true }
    }

    /**
     * Returns the videos that teach the given numeracy skill.
     */
    suspend fun getVideoGsonsByNumeracySkill(
        context: Context,
        contentProviderApplicationId: String,
        numeracySkill: NumeracySkill
    ): List<VideoGson> {
        Log.i(TAG, "getVideoGsonsByNumeracySkill: $numeracySkill")

        return getAllVideoGsons(context, contentProviderApplicationId)
            .filter { it.numeracySkills?.contains(numeracySkill) == true }
    }

    /**
     * Returns the videos labeled with a number having the given value, e.g. videos about the number 5.
     *
     * Matches are looked up in the `Video_Number` table. Returns an empty list if no videos are
     * labeled with the number.
     */
    suspend fun getVideoGsonsByNumberValue(
        context: Context,
        contentProviderApplicationId: String,
        numberValue: Int
    ): List<VideoGson> {
        Log.i(TAG, "getVideoGsonsByNumberValue: $numberValue")

        val videoGsons: MutableList<VideoGson> = ArrayList()

        val videosUri =
            "content://$contentProviderApplicationId.provider.video_provider/videos/by-number-value/$numberValue".toUri()
        Log.i(TAG, "videosUri: $videosUri")

        val videosCursor = context.contentResolver.query(videosUri, null, null, null, null)
        Log.i(TAG, "videosCursor: $videosCursor")

        if (videosCursor == null) {
            Log.e(TAG, "videosCursor == null")
            withContext(Dispatchers.Main) {
                Toast.makeText(context, "videosCursor == null", Toast.LENGTH_LONG).show()
            }
        } else {
            Log.i(TAG, "videosCursor.getCount(): ${videosCursor.count}")

            videosCursor.use {
                while (it.moveToNext()) {
                    // Convert from Cursor to Gson
                    videoGsons.add(CursorToVideoGsonConverter.getVideoGson(it))
                }
            }
        }
        Log.i(TAG, "videoGsons.size(): ${videoGsons.size}")

        return videoGsons
    }
}
