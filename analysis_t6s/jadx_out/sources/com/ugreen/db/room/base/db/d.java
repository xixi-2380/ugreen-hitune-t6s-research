package com.ugreen.db.room.base.db;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends R0.a {
    @Override // R0.a
    public final void migrate(T0.a aVar) {
        androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
        bVar.h("ALTER TABLE `ug_language_software_packs` ADD COLUMN `progress` INTEGER NOT NULL DEFAULT 0");
        bVar.h("ALTER TABLE `ug_language_software_packs` ADD COLUMN `is_update` INTEGER NOT NULL DEFAULT 0");
        bVar.h("UPDATE `ug_language_software_packs` SET `progress` = 100 WHERE `state` = 3");
    }
}
