package com.ugreen.db.room.base.db;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends R0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28154a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i3, int i10, int i11) {
        super(i3, i10);
        this.f28154a = i11;
    }

    @Override // R0.a
    public final void migrate(T0.a aVar) {
        switch (this.f28154a) {
            case 0:
                ((androidx.sqlite.db.framework.b) aVar).h("ALTER TABLE `recordings` ADD COLUMN `provider_file_id` INTEGER");
                break;
            case 1:
                androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
                bVar.h("CREATE TEMP TABLE `_transcription_v3_backup` AS SELECT * FROM `transcription`");
                bVar.h("CREATE TEMP TABLE `_translation_v3_backup` AS SELECT * FROM `translation`");
                bVar.h("CREATE TEMP TABLE `_summary_detail_v3_backup` AS SELECT * FROM `summary_detail`");
                bVar.h("DROP TABLE `summary_detail`");
                bVar.h("DROP TABLE `translation`");
                bVar.h("DROP TABLE `transcription`");
                bVar.h("ALTER TABLE `recordings` RENAME TO `_recordings_v3`");
                bVar.h("CREATE TABLE IF NOT EXISTS `recordings` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `uuid` TEXT NOT NULL,\n    `file_id` TEXT NOT NULL,\n    `provider_file_id` INTEGER,\n    `type` INTEGER NOT NULL,\n    `name_index` INTEGER,\n    `start_time` INTEGER NOT NULL,\n    `duration` INTEGER NOT NULL,\n    `extra` TEXT,\n    FOREIGN KEY(`file_id`) REFERENCES `files`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                bVar.h("INSERT INTO `recordings` (\n    `id`, `uuid`, `file_id`, `provider_file_id`, `type`, `name_index`,\n    `start_time`, `duration`, `extra`\n)\nSELECT\n    `id`, `uuid`, `file_id`, `provider_file_id`, `type`, `name_index`,\n    `start_time`, `duration`, `extra`\nFROM `_recordings_v3`");
                bVar.h("DROP TABLE `_recordings_v3`");
                bVar.h("CREATE TABLE IF NOT EXISTS `transcription` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `file_id` TEXT NOT NULL,\n    `recording_id` INTEGER NOT NULL,\n    `uuid` TEXT NOT NULL,\n    `text` TEXT,\n    `text_list` TEXT,\n    `summary` TEXT,\n    `mind_map` TEXT,\n    `model_code` TEXT,\n    `model_name` TEXT,\n    `use_key_point_content_summary` INTEGER NOT NULL,\n    `input_language` TEXT,\n    `output_language` TEXT,\n    `extra` TEXT,\n    `updateTime` INTEGER NOT NULL,\n    `summary_updateTime` INTEGER NOT NULL,\n    `cur_is_show_spk` INTEGER NOT NULL,\n    `create_time` INTEGER NOT NULL,\n    FOREIGN KEY(`file_id`) REFERENCES `files`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,\n    FOREIGN KEY(`recording_id`) REFERENCES `recordings`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                bVar.h("CREATE TABLE IF NOT EXISTS `translation` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `file_id` TEXT NOT NULL,\n    `uuid` TEXT NOT NULL,\n    `transcription_id` INTEGER NOT NULL,\n    `language` TEXT NOT NULL,\n    `text` TEXT,\n    `text_list` TEXT,\n    `extra` TEXT,\n    `create_time` INTEGER NOT NULL,\n    `update_time` INTEGER NOT NULL,\n    FOREIGN KEY(`file_id`) REFERENCES `files`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,\n    FOREIGN KEY(`transcription_id`) REFERENCES `transcription`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                bVar.h("CREATE TABLE IF NOT EXISTS `summary_detail` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `uuid` TEXT NOT NULL,\n    `transcription_id` INTEGER NOT NULL,\n    `summary_template_id` TEXT NOT NULL,\n    `task_id` TEXT NOT NULL,\n    `summary` TEXT,\n    `status` INTEGER NOT NULL,\n    `create_time` INTEGER NOT NULL,\n    `update_time` INTEGER NOT NULL,\n    FOREIGN KEY(`transcription_id`) REFERENCES `transcription`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                bVar.h("CREATE INDEX IF NOT EXISTS `index_summary_detail_transcription_id` ON `summary_detail` (`transcription_id`)");
                bVar.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_task_id` ON `summary_detail` (`task_id`)");
                bVar.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_transcription_id_summary_template_id` ON `summary_detail` (`transcription_id`, `summary_template_id`)");
                bVar.h("INSERT INTO `transcription` SELECT * FROM `_transcription_v3_backup`");
                bVar.h("INSERT INTO `translation` SELECT * FROM `_translation_v3_backup`");
                bVar.h("INSERT INTO `summary_detail` SELECT * FROM `_summary_detail_v3_backup`");
                bVar.h("DROP TABLE `_transcription_v3_backup`");
                bVar.h("DROP TABLE `_translation_v3_backup`");
                bVar.h("DROP TABLE `_summary_detail_v3_backup`");
                break;
            case 2:
                androidx.sqlite.db.framework.b bVar2 = (androidx.sqlite.db.framework.b) aVar;
                bVar2.h("ALTER TABLE `summary_detail` RENAME TO `_summary_detail_v4`");
                bVar2.h("CREATE TABLE IF NOT EXISTS `summary_detail` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `uuid` TEXT NOT NULL,\n    `transcription_id` INTEGER NOT NULL,\n    `summary_template_id` TEXT NOT NULL,\n    `target_language` TEXT NOT NULL DEFAULT '',\n    `ai_type` INTEGER NOT NULL DEFAULT -1,\n    `task_id` TEXT NOT NULL,\n    `summary` TEXT,\n    `status` INTEGER NOT NULL,\n    `create_time` INTEGER NOT NULL,\n    `update_time` INTEGER NOT NULL,\n    FOREIGN KEY(`transcription_id`) REFERENCES `transcription`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                bVar2.h("INSERT INTO `summary_detail` (\n    `id`, `uuid`, `transcription_id`, `summary_template_id`, `target_language`,\n    `ai_type`, `task_id`, `summary`, `status`, `create_time`, `update_time`\n)\nSELECT\n    `id`, `uuid`, `transcription_id`, `summary_template_id`, '', -1,\n    `task_id`, `summary`, `status`, `create_time`, `update_time`\nFROM `_summary_detail_v4`");
                bVar2.h("DROP TABLE `_summary_detail_v4`");
                bVar2.h("CREATE INDEX IF NOT EXISTS `index_summary_detail_transcription_id` ON `summary_detail` (`transcription_id`)");
                bVar2.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_task_id` ON `summary_detail` (`task_id`)");
                bVar2.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_transcription_id_summary_template_id_target_language_ai_type` ON `summary_detail` (`transcription_id`, `summary_template_id`, `target_language`, `ai_type`)");
                break;
            case 3:
                ((androidx.sqlite.db.framework.b) aVar).h("ALTER TABLE `recordings` ADD COLUMN `ai_type` INTEGER");
                break;
            default:
                ((androidx.sqlite.db.framework.b) aVar).h("ALTER TABLE `summary_detail` ADD COLUMN `title` TEXT");
                break;
        }
    }
}
