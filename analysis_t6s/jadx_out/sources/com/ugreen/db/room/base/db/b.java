package com.ugreen.db.room.base.db;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends R0.a {
    @Override // R0.a
    public final void migrate(T0.a aVar) {
        androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
        bVar.h("CREATE TABLE IF NOT EXISTS `summary_detail` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `uuid` TEXT NOT NULL,\n    `transcription_id` INTEGER NOT NULL,\n    `summary_template_id` TEXT NOT NULL,\n    `task_id` TEXT NOT NULL,\n    `summary` TEXT,\n    `status` INTEGER NOT NULL,\n    `create_time` INTEGER NOT NULL,\n    `update_time` INTEGER NOT NULL,\n    FOREIGN KEY(`transcription_id`) REFERENCES `transcription`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
        bVar.h("CREATE INDEX IF NOT EXISTS `index_summary_detail_transcription_id` ON `summary_detail` (`transcription_id`)");
        bVar.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_task_id` ON `summary_detail` (`task_id`)");
        bVar.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_transcription_id_summary_template_id` ON `summary_detail` (`transcription_id`, `summary_template_id`)");
    }
}
