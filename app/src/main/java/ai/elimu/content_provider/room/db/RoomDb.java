package ai.elimu.content_provider.room.db;

import android.content.Context;
import android.util.Log;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import ai.elimu.content_provider.room.dao.LetterSoundDao;
import ai.elimu.content_provider.room.dao.LetterSoundLetterDao;
import ai.elimu.content_provider.room.dao.LetterSoundSoundDao;
import ai.elimu.content_provider.room.dao.SoundDao;
import ai.elimu.content_provider.room.dao.EmojiDao;
import ai.elimu.content_provider.room.dao.EmojiWordDao;
import ai.elimu.content_provider.room.dao.ImageDao;
import ai.elimu.content_provider.room.dao.ImageWordDao;
import ai.elimu.content_provider.room.dao.LetterDao;
import ai.elimu.content_provider.room.dao.NumberDao;
import ai.elimu.content_provider.room.dao.StoryBookChapterDao;
import ai.elimu.content_provider.room.dao.StoryBookDao;
import ai.elimu.content_provider.room.dao.StoryBookParagraphDao;
import ai.elimu.content_provider.room.dao.StoryBookParagraphWordDao;
import ai.elimu.content_provider.room.dao.VideoDao;
import ai.elimu.content_provider.room.dao.VideoNumberDao;
import ai.elimu.content_provider.room.dao.WordDao;
import ai.elimu.content_provider.room.dao.Word_LetterSoundDao;
import ai.elimu.content_provider.room.entity.LetterSound;
import ai.elimu.content_provider.room.entity.LetterSound_Letter;
import ai.elimu.content_provider.room.entity.LetterSound_Sound;
import ai.elimu.content_provider.room.entity.Sound;
import ai.elimu.content_provider.room.entity.Emoji;
import ai.elimu.content_provider.room.entity.Emoji_Word;
import ai.elimu.content_provider.room.entity.Image;
import ai.elimu.content_provider.room.entity.Image_Word;
import ai.elimu.content_provider.room.entity.Letter;
import ai.elimu.content_provider.room.entity.Number;
import ai.elimu.content_provider.room.entity.StoryBook;
import ai.elimu.content_provider.room.entity.StoryBookChapter;
import ai.elimu.content_provider.room.entity.StoryBookParagraph;
import ai.elimu.content_provider.room.entity.StoryBookParagraph_Word;
import ai.elimu.content_provider.room.entity.Video;
import ai.elimu.content_provider.room.entity.Video_Number;
import ai.elimu.content_provider.room.entity.Word;
import ai.elimu.content_provider.room.entity.Word_LetterSound;

@Database(version = 37, entities = {Letter.class, Sound.class, LetterSound.class, LetterSound_Letter.class, LetterSound_Sound.class, Word.class, Word_LetterSound.class, Number.class, Emoji.class, Emoji_Word.class, Image.class, Image_Word.class, StoryBook.class, StoryBookChapter.class, StoryBookParagraph.class, StoryBookParagraph_Word.class, Video.class, Video_Number.class})
@TypeConverters({Converters.class})
public abstract class RoomDb extends RoomDatabase {

    public abstract LetterDao letterDao();

    public abstract SoundDao soundDao();

    public abstract LetterSoundDao letterSoundDao();
    public abstract LetterSoundLetterDao letterSound_LetterDao();
    public abstract LetterSoundSoundDao letterSound_SoundDao();

    public abstract WordDao wordDao();
    public abstract Word_LetterSoundDao word_letterSoundDao();

    public abstract NumberDao numberDao();

    public abstract EmojiDao emojiDao();
    public abstract EmojiWordDao emojiWordDao();

    public abstract ImageDao imageDao();
    public abstract ImageWordDao image_WordDao();

    public abstract StoryBookDao storyBookDao();
    public abstract StoryBookChapterDao storyBookChapterDao();
    public abstract StoryBookParagraphDao storyBookParagraphDao();
    public abstract StoryBookParagraphWordDao storyBookParagraph_WordDao();

    public abstract VideoDao videoDao();
    public abstract VideoNumberDao video_NumberDao();

    private static volatile RoomDb INSTANCE;

    public static RoomDb getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (RoomDb.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room
                            .databaseBuilder(
                                    context.getApplicationContext(),
                                    RoomDb.class,
                                    "content_provider_db"
                            )
                            .addMigrations(
                                    MIGRATION_1_2,
                                    MIGRATION_2_3,
                                    MIGRATION_3_4,
                                    MIGRATION_8_9,
                                    MIGRATION_9_10,
                                    MIGRATION_11_12,
                                    MIGRATION_12_13,
                                    MIGRATION_13_14,
                                    MIGRATION_14_15,
                                    MIGRATION_15_16,
                                    MIGRATION_16_17,
                                    MIGRATION_17_18,
                                    MIGRATION_18_19,
                                    MIGRATION_19_20,
                                    MIGRATION_20_21,
                                    MIGRATION_21_22,
                                    MIGRATION_22_23,
                                    MIGRATION_23_24,
                                    MIGRATION_24_25,
                                    MIGRATION_25_26,
                                    MIGRATION_26_27,
                                    MIGRATION_27_28,
                                    MIGRATION_28_29,
                                    MIGRATION_29_30,
                                    MIGRATION_30_31,
                                    MIGRATION_31_32,
                                    MIGRATION_32_33,
                                    MIGRATION_33_34,
                                    MIGRATION_34_35,
                                    MIGRATION_35_36,
                                    MIGRATION_36_37
                            )
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (1 --> 2)");
            String sql = "ALTER TABLE Image ADD COLUMN `imageFormat` TEXT NOT NULL DEFAULT 'PNG'";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (2 --> 3)");
            String sql = "ALTER TABLE StoryBook ADD COLUMN `coverImageId` INTEGER NOT NULL DEFAULT 0";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (3 --> 4)");
            String sql = "DELETE FROM StoryBook";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_8_9 = new Migration(8, 9) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (8 --> 9)");
            String sql = "CREATE TABLE IF NOT EXISTS `Word` (`text` TEXT NOT NULL, `revisionNumber` INTEGER NOT NULL, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_9_10 = new Migration(9, 10) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (9 --> 10)");
            String sql = "CREATE TABLE IF NOT EXISTS `StoryBookParagraph_Word` (`StoryBookParagraph_id` INTEGER NOT NULL, `words_id` INTEGER NOT NULL, `words_ORDER` INTEGER NOT NULL, PRIMARY KEY(`StoryBookParagraph_id`, `words_id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_11_12 = new Migration(11, 12) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (11 --> 12)");
            String sql = "ALTER TABLE `Word` ADD COLUMN `wordType` TEXT";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_12_13 = new Migration(12, 13) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (12 --> 13)");

            String sql = "ALTER TABLE `Image` ADD COLUMN `usageCount` INTEGER";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);

            sql = "ALTER TABLE `StoryBook` ADD COLUMN `usageCount` INTEGER";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);

            sql = "ALTER TABLE `Word` ADD COLUMN `usageCount` INTEGER";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_13_14 = new Migration(13, 14) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (13 --> 14)");

            String sql = "CREATE TABLE IF NOT EXISTS `Image_Word` (`Image_id` INTEGER NOT NULL, `words_id` INTEGER NOT NULL, PRIMARY KEY(`Image_id`, `words_id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_14_15 = new Migration(14, 15) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (14 --> 15)");

            String sql = "CREATE TABLE IF NOT EXISTS `Emoji` (`glyph` TEXT NOT NULL, `unicodeVersion` REAL NOT NULL, `unicodeEmojiVersion` REAL NOT NULL, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);

            sql = "CREATE TABLE IF NOT EXISTS `Emoji_Word` (`Emoji_id` INTEGER NOT NULL, `words_id` INTEGER NOT NULL, PRIMARY KEY(`Emoji_id`, `words_id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_15_16 = new Migration(15, 16) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (15 --> 16)");

            String sql = "CREATE TABLE IF NOT EXISTS `Letter` (`text` TEXT, `diacritic` INTEGER, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_16_17 = new Migration(16, 17) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (16 --> 17)");

            String sql = "ALTER TABLE `StoryBook` ADD COLUMN `readingLevel` TEXT";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_17_18 = new Migration(17, 18) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (17 --> 18)");

            String sql = "CREATE TABLE IF NOT EXISTS `Number` (`value` INTEGER NOT NULL, `symbol` TEXT, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_18_19 = new Migration(18, 19) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (18 --> 19)");

            String sql = "CREATE TABLE IF NOT EXISTS `Video` (`title` TEXT NOT NULL, `videoFormat` TEXT NOT NULL, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_19_20 = new Migration(19, 20) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (19 --> 20)");

            String sql = "DROP TABLE Image";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);

            sql = "CREATE TABLE IF NOT EXISTS `Image` (`title` TEXT NOT NULL, `imageFormat` TEXT NOT NULL, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_20_21 = new Migration(20, 21) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (20 --> 21)");

            String sql = "CREATE TABLE IF NOT EXISTS `Audio` (`title` TEXT NOT NULL, `transcription` TEXT NOT NULL, `audioFormat` TEXT NOT NULL, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_21_22 = new Migration(21, 22) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (21 --> 22)");

            String sql = "CREATE TABLE IF NOT EXISTS `Allophone` (`valueIpa` TEXT, `diacritic` INTEGER, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_22_23 = new Migration(22, 23) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (22 --> 23)");

            String sql = "DROP TABLE Allophone";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);

            sql = "CREATE TABLE IF NOT EXISTS `Sound` (`valueIpa` TEXT, `diacritic` INTEGER, `revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_23_24 = new Migration(23, 24) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (23 --> 24)");

            String sql = "CREATE TABLE IF NOT EXISTS `LetterSound` (`revisionNumber` INTEGER NOT NULL, `usageCount` INTEGER, `id` INTEGER, PRIMARY KEY(`id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_24_25 = new Migration(24, 25) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (24 --> 25)");

            String sql = "CREATE TABLE IF NOT EXISTS `LetterSound_Letter` (`LetterSound_id` INTEGER NOT NULL, `letters_id` INTEGER NOT NULL, PRIMARY KEY(`LetterSound_id`, `letters_id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_25_26 = new Migration(25, 26) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (25 --> 26)");

            String sql = "CREATE TABLE IF NOT EXISTS `LetterSound_Sound` (`LetterSound_id` INTEGER NOT NULL, `sounds_id` INTEGER NOT NULL, PRIMARY KEY(`LetterSound_id`, `sounds_id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_26_27 = new Migration(26, 27) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (26 --> 27)");

            String sql = "DROP TABLE `Audio`";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_27_28 = new Migration(27, 28) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (27 --> 28)");

            String sql = "DROP TABLE `LetterSound_Letter`";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);

            sql = "CREATE TABLE IF NOT EXISTS `LetterSound_Letter` (`LetterSound_id` INTEGER NOT NULL, `letters_id` INTEGER NOT NULL, `letters_ORDER` INTEGER NOT NULL, PRIMARY KEY(`LetterSound_id`, `letters_ORDER`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_28_29 = new Migration(28, 29) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (28 --> 29)");

            String sql = "DROP TABLE `LetterSound_Sound`";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);

            sql = "CREATE TABLE IF NOT EXISTS `LetterSound_Sound` (`LetterSound_id` INTEGER NOT NULL, `sounds_id` INTEGER NOT NULL, `sounds_ORDER` INTEGER NOT NULL, PRIMARY KEY(`LetterSound_id`, `sounds_ORDER`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_29_30 = new Migration(29, 30) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (29 --> 30)");

            String sql = "ALTER TABLE Image ADD COLUMN `checksumMd5` TEXT NOT NULL DEFAULT ''";
            Log.i("migrate sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_30_31 = new Migration(30, 31) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getSimpleName(), "migrate (30 --> 31)");

            String sql = "CREATE TABLE IF NOT EXISTS `Word_LetterSound` (`Word_id` INTEGER NOT NULL, `letterSounds_id` INTEGER NOT NULL, `letterSounds_ORDER` INTEGER NOT NULL, PRIMARY KEY(`Word_id`, `letterSounds_ORDER`))";
            Log.i(getClass().getSimpleName(), "migrate sql: ${sql}");
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_31_32 = new Migration(31, 32) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getSimpleName(), "migrate (31 --> 32)");

            String sql = "ALTER TABLE Sound ADD COLUMN `visemes` TEXT";
            Log.i(getClass().getSimpleName(), "migrate sql: ${sql}");
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_32_33 = new Migration(32, 33) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getSimpleName(), "migrate (32 --> 33)");

            String sql = "ALTER TABLE Video ADD COLUMN `literacySkills` TEXT";
            Log.i(getClass().getSimpleName(), "migrate sql: " + sql);
            database.execSQL(sql);

            sql = "ALTER TABLE Video ADD COLUMN `numeracySkills` TEXT";
            Log.i(getClass().getSimpleName(), "migrate sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_33_34 = new Migration(33, 34) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (33 --> 34)");
            String sql = "ALTER TABLE `Video` ADD COLUMN `posterImageId` INTEGER NOT NULL DEFAULT 0";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_34_35 = new Migration(34, 35) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (34 --> 35)");
            String sql = "ALTER TABLE `Video` ADD COLUMN `subtitles` TEXT";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_35_36 = new Migration(35, 36) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (35 --> 36)");
            String sql = "CREATE TABLE IF NOT EXISTS `Video_Number` (`Video_id` INTEGER NOT NULL, `numbers_id` INTEGER NOT NULL, PRIMARY KEY(`Video_id`, `numbers_id`))";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_36_37 = new Migration(36, 37) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            Log.i(getClass().getName(), "migrate (36 --> 37)");
            String sql = "ALTER TABLE `Image` ADD COLUMN `dominantColor` TEXT";
            Log.i(getClass().getName(), "sql: " + sql);
            database.execSQL(sql);
        }
    };
}
