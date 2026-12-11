package com.ugreen.db.room.base.db;

import androidx.room.RoomDatabase;
import androidx.room.t;
import androidx.room.y;
import androidx.room.z;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RoomDatabase f28157b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(RoomDatabase roomDatabase, int i3) {
        super(1);
        this.f28156a = i3;
        this.f28157b = roomDatabase;
    }

    private final z e(T0.a aVar) {
        HashMap map = new HashMap(9);
        map.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
        map.put("software_package_serial_no", new S0.a("software_package_serial_no", "TEXT", null, 0, 1, true));
        map.put("name", new S0.a("name", "TEXT", null, 0, 1, true));
        map.put("total_size", new S0.a("total_size", "INTEGER", null, 0, 1, true));
        map.put("state", new S0.a("state", "INTEGER", null, 0, 1, true));
        map.put(ReactProgressBarViewManager.PROP_PROGRESS, new S0.a(ReactProgressBarViewManager.PROP_PROGRESS, "INTEGER", null, 0, 1, true));
        map.put("is_update", new S0.a("is_update", "INTEGER", null, 0, 1, true));
        map.put("create_time", new S0.a("create_time", "REAL", null, 0, 1, true));
        map.put("update_time", new S0.a("update_time", "REAL", null, 0, 1, true));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(1);
        hashSet2.add(new S0.d("index_ug_language_software_packs_software_package_serial_no", true, Arrays.asList("software_package_serial_no"), Arrays.asList("ASC")));
        S0.e eVar = new S0.e("ug_language_software_packs", map, hashSet, hashSet2);
        S0.e eVarA = S0.e.a(aVar, "ug_language_software_packs");
        if (!eVar.equals(eVarA)) {
            return new z(false, "ug_language_software_packs(com.ugreen.db.room.base.model.languagepack.LanguageSoftwarePackEntity).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
        }
        HashMap map2 = new HashMap(16);
        map2.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
        map2.put("software_serial_no", new S0.a("software_serial_no", "TEXT", null, 0, 1, true));
        map2.put("resource_url", new S0.a("resource_url", "TEXT", null, 0, 1, true));
        map2.put("resource_type", new S0.a("resource_type", "TEXT", null, 0, 1, true));
        map2.put("resource_language", new S0.a("resource_language", "TEXT", null, 0, 1, true));
        map2.put("resource_path", new S0.a("resource_path", "TEXT", null, 0, 1, false));
        map2.put("resource_size", new S0.a("resource_size", "INTEGER", null, 0, 1, true));
        map2.put("e_tag", new S0.a("e_tag", "TEXT", null, 0, 1, false));
        map2.put("resource_md5", new S0.a("resource_md5", "TEXT", null, 0, 1, false));
        map2.put("version_code", new S0.a("version_code", "INTEGER", null, 0, 1, true));
        map2.put("reference_count", new S0.a("reference_count", "INTEGER", null, 0, 1, true));
        map2.put("downloaded_size", new S0.a("downloaded_size", "INTEGER", null, 0, 1, true));
        map2.put("state", new S0.a("state", "INTEGER", null, 0, 1, true));
        map2.put("resource_files", new S0.a("resource_files", "TEXT", null, 0, 1, false));
        map2.put("create_time", new S0.a("create_time", "REAL", null, 0, 1, true));
        map2.put("update_time", new S0.a("update_time", "REAL", null, 0, 1, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(1);
        hashSet4.add(new S0.d("index_ug_language_software_software_serial_no", true, Arrays.asList("software_serial_no"), Arrays.asList("ASC")));
        S0.e eVar2 = new S0.e("ug_language_software", map2, hashSet3, hashSet4);
        S0.e eVarA2 = S0.e.a(aVar, "ug_language_software");
        if (!eVar2.equals(eVarA2)) {
            return new z(false, "ug_language_software(com.ugreen.db.room.base.model.languagepack.LanguageSoftwareEntity).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2);
        }
        HashMap map3 = new HashMap(5);
        map3.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
        map3.put("language_pack_id", new S0.a("language_pack_id", "INTEGER", null, 0, 1, true));
        map3.put("language_software_id", new S0.a("language_software_id", "INTEGER", null, 0, 1, true));
        map3.put("create_time", new S0.a("create_time", "REAL", null, 0, 1, true));
        map3.put("update_time", new S0.a("update_time", "REAL", null, 0, 1, true));
        HashSet hashSet5 = new HashSet(2);
        hashSet5.add(new S0.b("ug_language_software_packs", "CASCADE", "NO ACTION", Arrays.asList("language_pack_id"), Arrays.asList("id")));
        hashSet5.add(new S0.b("ug_language_software", "CASCADE", "NO ACTION", Arrays.asList("language_software_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(3);
        hashSet6.add(new S0.d("index_ug_language_resource_ref_language_pack_id", false, Arrays.asList("language_pack_id"), Arrays.asList("ASC")));
        hashSet6.add(new S0.d("index_ug_language_resource_ref_language_software_id", false, Arrays.asList("language_software_id"), Arrays.asList("ASC")));
        hashSet6.add(new S0.d("index_ug_language_resource_ref_language_pack_id_language_software_id", true, Arrays.asList("language_pack_id", "language_software_id"), Arrays.asList("ASC", "ASC")));
        S0.e eVar3 = new S0.e("ug_language_resource_ref", map3, hashSet5, hashSet6);
        S0.e eVarA3 = S0.e.a(aVar, "ug_language_resource_ref");
        if (eVar3.equals(eVarA3)) {
            return new z(true, null);
        }
        return new z(false, "ug_language_resource_ref(com.ugreen.db.room.base.model.languagepack.LanguageResourceRefEntity).\n Expected:\n" + eVar3 + "\n Found:\n" + eVarA3);
    }

    @Override // androidx.room.y
    public final void createAllTables(T0.a aVar) {
        switch (this.f28156a) {
            case 0:
                androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
                bVar.h("CREATE TABLE IF NOT EXISTS `files` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `type` INTEGER NOT NULL, `sub_type` INTEGER NOT NULL, `file_path` TEXT, `file_size` INTEGER NOT NULL, `device_id` INTEGER NOT NULL, `origin_id` INTEGER, `created_time` INTEGER NOT NULL, `status` INTEGER, `extra` TEXT, PRIMARY KEY(`id`))");
                bVar.h("CREATE TABLE IF NOT EXISTS `transcription` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `file_id` TEXT NOT NULL, `recording_id` INTEGER NOT NULL, `uuid` TEXT NOT NULL, `text` TEXT, `text_list` TEXT, `summary` TEXT, `mind_map` TEXT, `model_code` TEXT, `model_name` TEXT, `use_key_point_content_summary` INTEGER NOT NULL, `input_language` TEXT, `output_language` TEXT, `extra` TEXT, `updateTime` INTEGER NOT NULL, `summary_updateTime` INTEGER NOT NULL, `cur_is_show_spk` INTEGER NOT NULL, `create_time` INTEGER NOT NULL, FOREIGN KEY(`file_id`) REFERENCES `files`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`recording_id`) REFERENCES `recordings`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                bVar.h("CREATE TABLE IF NOT EXISTS `recordings` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uuid` TEXT NOT NULL, `file_id` TEXT NOT NULL, `provider_file_id` INTEGER, `ai_type` INTEGER, `type` INTEGER NOT NULL, `name_index` INTEGER, `start_time` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `extra` TEXT, FOREIGN KEY(`file_id`) REFERENCES `files`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                bVar.h("CREATE TABLE IF NOT EXISTS `translation` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `file_id` TEXT NOT NULL, `uuid` TEXT NOT NULL, `transcription_id` INTEGER NOT NULL, `language` TEXT NOT NULL, `text` TEXT, `text_list` TEXT, `extra` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, FOREIGN KEY(`file_id`) REFERENCES `files`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`transcription_id`) REFERENCES `transcription`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                bVar.h("CREATE TABLE IF NOT EXISTS `summary_detail` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uuid` TEXT NOT NULL, `transcription_id` INTEGER NOT NULL, `summary_template_id` TEXT NOT NULL, `target_language` TEXT NOT NULL DEFAULT '', `ai_type` INTEGER NOT NULL DEFAULT -1, `task_id` TEXT NOT NULL, `summary` TEXT, `title` TEXT, `status` INTEGER NOT NULL, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, FOREIGN KEY(`transcription_id`) REFERENCES `transcription`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                bVar.h("CREATE INDEX IF NOT EXISTS `index_summary_detail_transcription_id` ON `summary_detail` (`transcription_id`)");
                bVar.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_task_id` ON `summary_detail` (`task_id`)");
                bVar.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_summary_detail_transcription_id_summary_template_id_target_language_ai_type` ON `summary_detail` (`transcription_id`, `summary_template_id`, `target_language`, `ai_type`)");
                bVar.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '916098fdaa379309d4b794d6e20e638e')");
                break;
            case 1:
                androidx.sqlite.db.framework.b bVar2 = (androidx.sqlite.db.framework.b) aVar;
                bVar2.h("CREATE TABLE IF NOT EXISTS `devices` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uuid` TEXT NOT NULL, `userId` TEXT NOT NULL, `name` TEXT NOT NULL, `mac` TEXT, `productSerialNo` TEXT, `deviceUniqueCode` TEXT, `status` INTEGER NOT NULL, `type` INTEGER NOT NULL, `extra` TEXT)");
                bVar2.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar2.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cb5222193162b14b07eb6a945d906efd')");
                break;
            case 2:
                androidx.sqlite.db.framework.b bVar3 = (androidx.sqlite.db.framework.b) aVar;
                bVar3.h("CREATE TABLE IF NOT EXISTS `ug_language_software_packs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `software_package_serial_no` TEXT NOT NULL, `name` TEXT NOT NULL, `total_size` INTEGER NOT NULL, `state` INTEGER NOT NULL, `progress` INTEGER NOT NULL, `is_update` INTEGER NOT NULL, `create_time` REAL NOT NULL, `update_time` REAL NOT NULL)");
                bVar3.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_ug_language_software_packs_software_package_serial_no` ON `ug_language_software_packs` (`software_package_serial_no`)");
                bVar3.h("CREATE TABLE IF NOT EXISTS `ug_language_software` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `software_serial_no` TEXT NOT NULL, `resource_url` TEXT NOT NULL, `resource_type` TEXT NOT NULL, `resource_language` TEXT NOT NULL, `resource_path` TEXT, `resource_size` INTEGER NOT NULL, `e_tag` TEXT, `resource_md5` TEXT, `version_code` INTEGER NOT NULL, `reference_count` INTEGER NOT NULL, `downloaded_size` INTEGER NOT NULL, `state` INTEGER NOT NULL, `resource_files` TEXT, `create_time` REAL NOT NULL, `update_time` REAL NOT NULL)");
                bVar3.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_ug_language_software_software_serial_no` ON `ug_language_software` (`software_serial_no`)");
                bVar3.h("CREATE TABLE IF NOT EXISTS `ug_language_resource_ref` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `language_pack_id` INTEGER NOT NULL, `language_software_id` INTEGER NOT NULL, `create_time` REAL NOT NULL, `update_time` REAL NOT NULL, FOREIGN KEY(`language_pack_id`) REFERENCES `ug_language_software_packs`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`language_software_id`) REFERENCES `ug_language_software`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                bVar3.h("CREATE INDEX IF NOT EXISTS `index_ug_language_resource_ref_language_pack_id` ON `ug_language_resource_ref` (`language_pack_id`)");
                bVar3.h("CREATE INDEX IF NOT EXISTS `index_ug_language_resource_ref_language_software_id` ON `ug_language_resource_ref` (`language_software_id`)");
                bVar3.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_ug_language_resource_ref_language_pack_id_language_software_id` ON `ug_language_resource_ref` (`language_pack_id`, `language_software_id`)");
                bVar3.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar3.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ebc500e0c211df99b628fdb652467c90')");
                break;
            default:
                androidx.sqlite.db.framework.b bVar4 = (androidx.sqlite.db.framework.b) aVar;
                bVar4.h("CREATE TABLE IF NOT EXISTS `ug_white_noise` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `serialNo` TEXT NOT NULL, `name` TEXT NOT NULL, `remark` TEXT NOT NULL, `status` INTEGER NOT NULL, `sort` INTEGER NOT NULL, `type` INTEGER NOT NULL, `audioFile` TEXT NOT NULL, `isRecommend` INTEGER NOT NULL, `recommendSort` INTEGER NOT NULL, `languagesJson` TEXT NOT NULL DEFAULT '[]', `imagesJson` TEXT NOT NULL DEFAULT '[]', `audioPath` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
                bVar4.h("CREATE UNIQUE INDEX IF NOT EXISTS `index_ug_white_noise_serialNo` ON `ug_white_noise` (`serialNo`)");
                bVar4.h("CREATE INDEX IF NOT EXISTS `index_ug_white_noise_type` ON `ug_white_noise` (`type`)");
                bVar4.h("CREATE INDEX IF NOT EXISTS `index_ug_white_noise_sort` ON `ug_white_noise` (`sort`)");
                bVar4.h("CREATE INDEX IF NOT EXISTS `idx_ug_white_noise_recommend` ON `ug_white_noise` (`isRecommend`, `recommendSort`)");
                bVar4.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar4.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '37ea7448ed9169e8916c85176a2da0f7')");
                break;
        }
    }

    @Override // androidx.room.y
    public final void dropAllTables(T0.a aVar) {
        switch (this.f28156a) {
            case 0:
                androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
                bVar.h("DROP TABLE IF EXISTS `files`");
                bVar.h("DROP TABLE IF EXISTS `transcription`");
                bVar.h("DROP TABLE IF EXISTS `recordings`");
                bVar.h("DROP TABLE IF EXISTS `translation`");
                bVar.h("DROP TABLE IF EXISTS `summary_detail`");
                List list = ((RoomDatabase) ((DataManagerDB_Impl) this.f28157b)).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((t) it.next()).b(aVar);
                    }
                }
                break;
            case 1:
                ((androidx.sqlite.db.framework.b) aVar).h("DROP TABLE IF EXISTS `devices`");
                List list2 = ((RoomDatabase) ((DeviceManagerDB_Impl) this.f28157b)).mCallbacks;
                if (list2 != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((t) it2.next()).b(aVar);
                    }
                }
                break;
            case 2:
                androidx.sqlite.db.framework.b bVar2 = (androidx.sqlite.db.framework.b) aVar;
                bVar2.h("DROP TABLE IF EXISTS `ug_language_software_packs`");
                bVar2.h("DROP TABLE IF EXISTS `ug_language_software`");
                bVar2.h("DROP TABLE IF EXISTS `ug_language_resource_ref`");
                List list3 = ((RoomDatabase) ((LanguagePackDB_Impl) this.f28157b)).mCallbacks;
                if (list3 != null) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        ((t) it3.next()).b(aVar);
                    }
                }
                break;
            default:
                ((androidx.sqlite.db.framework.b) aVar).h("DROP TABLE IF EXISTS `ug_white_noise`");
                List list4 = ((RoomDatabase) ((WhiteNoiseDB_Impl) this.f28157b)).mCallbacks;
                if (list4 != null) {
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        ((t) it4.next()).b(aVar);
                    }
                }
                break;
        }
    }

    @Override // androidx.room.y
    public final void onCreate(T0.a aVar) {
        switch (this.f28156a) {
            case 0:
                List list = ((RoomDatabase) ((DataManagerDB_Impl) this.f28157b)).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((t) it.next()).a(aVar);
                    }
                }
                break;
            case 1:
                List list2 = ((RoomDatabase) ((DeviceManagerDB_Impl) this.f28157b)).mCallbacks;
                if (list2 != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((t) it2.next()).a(aVar);
                    }
                }
                break;
            case 2:
                List list3 = ((RoomDatabase) ((LanguagePackDB_Impl) this.f28157b)).mCallbacks;
                if (list3 != null) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        ((t) it3.next()).a(aVar);
                    }
                }
                break;
            default:
                List list4 = ((RoomDatabase) ((WhiteNoiseDB_Impl) this.f28157b)).mCallbacks;
                if (list4 != null) {
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        ((t) it4.next()).a(aVar);
                    }
                }
                break;
        }
    }

    @Override // androidx.room.y
    public final void onOpen(T0.a aVar) {
        switch (this.f28156a) {
            case 0:
                DataManagerDB_Impl dataManagerDB_Impl = (DataManagerDB_Impl) this.f28157b;
                androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
                ((RoomDatabase) dataManagerDB_Impl).mDatabase = bVar;
                bVar.h("PRAGMA foreign_keys = ON");
                dataManagerDB_Impl.internalInitInvalidationTracker(aVar);
                List list = ((RoomDatabase) dataManagerDB_Impl).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((t) it.next()).c(aVar);
                    }
                }
                break;
            case 1:
                DeviceManagerDB_Impl deviceManagerDB_Impl = (DeviceManagerDB_Impl) this.f28157b;
                ((RoomDatabase) deviceManagerDB_Impl).mDatabase = (androidx.sqlite.db.framework.b) aVar;
                deviceManagerDB_Impl.internalInitInvalidationTracker(aVar);
                List list2 = ((RoomDatabase) deviceManagerDB_Impl).mCallbacks;
                if (list2 != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((t) it2.next()).c(aVar);
                    }
                }
                break;
            case 2:
                LanguagePackDB_Impl languagePackDB_Impl = (LanguagePackDB_Impl) this.f28157b;
                androidx.sqlite.db.framework.b bVar2 = (androidx.sqlite.db.framework.b) aVar;
                ((RoomDatabase) languagePackDB_Impl).mDatabase = bVar2;
                bVar2.h("PRAGMA foreign_keys = ON");
                languagePackDB_Impl.internalInitInvalidationTracker(aVar);
                List list3 = ((RoomDatabase) languagePackDB_Impl).mCallbacks;
                if (list3 != null) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        ((t) it3.next()).c(aVar);
                    }
                }
                break;
            default:
                WhiteNoiseDB_Impl whiteNoiseDB_Impl = (WhiteNoiseDB_Impl) this.f28157b;
                ((RoomDatabase) whiteNoiseDB_Impl).mDatabase = (androidx.sqlite.db.framework.b) aVar;
                whiteNoiseDB_Impl.internalInitInvalidationTracker(aVar);
                List list4 = ((RoomDatabase) whiteNoiseDB_Impl).mCallbacks;
                if (list4 != null) {
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        ((t) it4.next()).c(aVar);
                    }
                }
                break;
        }
    }

    @Override // androidx.room.y
    public final void onPostMigrate(T0.a aVar) {
        int i3 = this.f28156a;
    }

    @Override // androidx.room.y
    public final void onPreMigrate(T0.a aVar) throws IOException {
        switch (this.f28156a) {
            case 0:
                p000a.b.A(aVar);
                break;
            case 1:
                p000a.b.A(aVar);
                break;
            case 2:
                p000a.b.A(aVar);
                break;
            default:
                p000a.b.A(aVar);
                break;
        }
    }

    @Override // androidx.room.y
    public final z onValidateSchema(T0.a aVar) {
        switch (this.f28156a) {
            case 0:
                HashMap map = new HashMap(11);
                map.put("id", new S0.a("id", "TEXT", null, 1, 1, true));
                map.put("name", new S0.a("name", "TEXT", null, 0, 1, true));
                map.put("type", new S0.a("type", "INTEGER", null, 0, 1, true));
                map.put("sub_type", new S0.a("sub_type", "INTEGER", null, 0, 1, true));
                map.put("file_path", new S0.a("file_path", "TEXT", null, 0, 1, false));
                map.put("file_size", new S0.a("file_size", "INTEGER", null, 0, 1, true));
                map.put("device_id", new S0.a("device_id", "INTEGER", null, 0, 1, true));
                map.put("origin_id", new S0.a("origin_id", "INTEGER", null, 0, 1, false));
                map.put("created_time", new S0.a("created_time", "INTEGER", null, 0, 1, true));
                map.put("status", new S0.a("status", "INTEGER", null, 0, 1, false));
                map.put("extra", new S0.a("extra", "TEXT", null, 0, 1, false));
                S0.e eVar = new S0.e("files", map, new HashSet(0), new HashSet(0));
                S0.e eVarA = S0.e.a(aVar, "files");
                if (!eVar.equals(eVarA)) {
                    return new z(false, "files(com.ugreen.db.room.base.model.datamanager.FilesEntity).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
                }
                HashMap map2 = new HashMap(18);
                map2.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
                map2.put("file_id", new S0.a("file_id", "TEXT", null, 0, 1, true));
                map2.put("recording_id", new S0.a("recording_id", "INTEGER", null, 0, 1, true));
                map2.put(j.f24301Q, new S0.a(j.f24301Q, "TEXT", null, 0, 1, true));
                map2.put("text", new S0.a("text", "TEXT", null, 0, 1, false));
                map2.put("text_list", new S0.a("text_list", "TEXT", null, 0, 1, false));
                map2.put("summary", new S0.a("summary", "TEXT", null, 0, 1, false));
                map2.put("mind_map", new S0.a("mind_map", "TEXT", null, 0, 1, false));
                map2.put("model_code", new S0.a("model_code", "TEXT", null, 0, 1, false));
                map2.put("model_name", new S0.a("model_name", "TEXT", null, 0, 1, false));
                map2.put("use_key_point_content_summary", new S0.a("use_key_point_content_summary", "INTEGER", null, 0, 1, true));
                map2.put("input_language", new S0.a("input_language", "TEXT", null, 0, 1, false));
                map2.put("output_language", new S0.a("output_language", "TEXT", null, 0, 1, false));
                map2.put("extra", new S0.a("extra", "TEXT", null, 0, 1, false));
                map2.put("updateTime", new S0.a("updateTime", "INTEGER", null, 0, 1, true));
                map2.put("summary_updateTime", new S0.a("summary_updateTime", "INTEGER", null, 0, 1, true));
                map2.put("cur_is_show_spk", new S0.a("cur_is_show_spk", "INTEGER", null, 0, 1, true));
                map2.put("create_time", new S0.a("create_time", "INTEGER", null, 0, 1, true));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new S0.b("files", "CASCADE", "NO ACTION", Arrays.asList("file_id"), Arrays.asList("id")));
                hashSet.add(new S0.b("recordings", "CASCADE", "NO ACTION", Arrays.asList("recording_id"), Arrays.asList("id")));
                S0.e eVar2 = new S0.e("transcription", map2, hashSet, new HashSet(0));
                S0.e eVarA2 = S0.e.a(aVar, "transcription");
                if (!eVar2.equals(eVarA2)) {
                    return new z(false, "transcription(com.ugreen.db.room.base.model.datamanager.TranscriptionEntity).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2);
                }
                HashMap map3 = new HashMap(10);
                map3.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
                map3.put(j.f24301Q, new S0.a(j.f24301Q, "TEXT", null, 0, 1, true));
                map3.put("file_id", new S0.a("file_id", "TEXT", null, 0, 1, true));
                map3.put("provider_file_id", new S0.a("provider_file_id", "INTEGER", null, 0, 1, false));
                map3.put("ai_type", new S0.a("ai_type", "INTEGER", null, 0, 1, false));
                map3.put("type", new S0.a("type", "INTEGER", null, 0, 1, true));
                map3.put("name_index", new S0.a("name_index", "INTEGER", null, 0, 1, false));
                map3.put(j.f24328p, new S0.a(j.f24328p, "INTEGER", null, 0, 1, true));
                map3.put("duration", new S0.a("duration", "INTEGER", null, 0, 1, true));
                map3.put("extra", new S0.a("extra", "TEXT", null, 0, 1, false));
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new S0.b("files", "CASCADE", "NO ACTION", Arrays.asList("file_id"), Arrays.asList("id")));
                S0.e eVar3 = new S0.e("recordings", map3, hashSet2, new HashSet(0));
                S0.e eVarA3 = S0.e.a(aVar, "recordings");
                if (!eVar3.equals(eVarA3)) {
                    return new z(false, "recordings(com.ugreen.db.room.base.model.datamanager.RecordingsEntity).\n Expected:\n" + eVar3 + "\n Found:\n" + eVarA3);
                }
                HashMap map4 = new HashMap(10);
                map4.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
                map4.put("file_id", new S0.a("file_id", "TEXT", null, 0, 1, true));
                map4.put(j.f24301Q, new S0.a(j.f24301Q, "TEXT", null, 0, 1, true));
                map4.put("transcription_id", new S0.a("transcription_id", "INTEGER", null, 0, 1, true));
                map4.put(az.f24034N, new S0.a(az.f24034N, "TEXT", null, 0, 1, true));
                map4.put("text", new S0.a("text", "TEXT", null, 0, 1, false));
                map4.put("text_list", new S0.a("text_list", "TEXT", null, 0, 1, false));
                map4.put("extra", new S0.a("extra", "TEXT", null, 0, 1, false));
                map4.put("create_time", new S0.a("create_time", "INTEGER", null, 0, 1, true));
                map4.put("update_time", new S0.a("update_time", "INTEGER", null, 0, 1, true));
                HashSet hashSet3 = new HashSet(2);
                hashSet3.add(new S0.b("files", "CASCADE", "NO ACTION", Arrays.asList("file_id"), Arrays.asList("id")));
                hashSet3.add(new S0.b("transcription", "CASCADE", "NO ACTION", Arrays.asList("transcription_id"), Arrays.asList("id")));
                S0.e eVar4 = new S0.e("translation", map4, hashSet3, new HashSet(0));
                S0.e eVarA4 = S0.e.a(aVar, "translation");
                if (!eVar4.equals(eVarA4)) {
                    return new z(false, "translation(com.ugreen.db.room.base.model.datamanager.TranslationEntity).\n Expected:\n" + eVar4 + "\n Found:\n" + eVarA4);
                }
                HashMap map5 = new HashMap(12);
                map5.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
                map5.put(j.f24301Q, new S0.a(j.f24301Q, "TEXT", null, 0, 1, true));
                map5.put("transcription_id", new S0.a("transcription_id", "INTEGER", null, 0, 1, true));
                map5.put("summary_template_id", new S0.a("summary_template_id", "TEXT", null, 0, 1, true));
                map5.put("target_language", new S0.a("target_language", "TEXT", "''", 0, 1, true));
                map5.put("ai_type", new S0.a("ai_type", "INTEGER", "-1", 0, 1, true));
                map5.put("task_id", new S0.a("task_id", "TEXT", null, 0, 1, true));
                map5.put("summary", new S0.a("summary", "TEXT", null, 0, 1, false));
                map5.put("title", new S0.a("title", "TEXT", null, 0, 1, false));
                map5.put("status", new S0.a("status", "INTEGER", null, 0, 1, true));
                map5.put("create_time", new S0.a("create_time", "INTEGER", null, 0, 1, true));
                map5.put("update_time", new S0.a("update_time", "INTEGER", null, 0, 1, true));
                HashSet hashSet4 = new HashSet(1);
                hashSet4.add(new S0.b("transcription", "CASCADE", "NO ACTION", Arrays.asList("transcription_id"), Arrays.asList("id")));
                HashSet hashSet5 = new HashSet(3);
                hashSet5.add(new S0.d("index_summary_detail_transcription_id", false, Arrays.asList("transcription_id"), Arrays.asList("ASC")));
                hashSet5.add(new S0.d("index_summary_detail_task_id", true, Arrays.asList("task_id"), Arrays.asList("ASC")));
                hashSet5.add(new S0.d("index_summary_detail_transcription_id_summary_template_id_target_language_ai_type", true, Arrays.asList("transcription_id", "summary_template_id", "target_language", "ai_type"), Arrays.asList("ASC", "ASC", "ASC", "ASC")));
                S0.e eVar5 = new S0.e("summary_detail", map5, hashSet4, hashSet5);
                S0.e eVarA5 = S0.e.a(aVar, "summary_detail");
                if (eVar5.equals(eVarA5)) {
                    return new z(true, null);
                }
                return new z(false, "summary_detail(com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity).\n Expected:\n" + eVar5 + "\n Found:\n" + eVarA5);
            case 1:
                HashMap map6 = new HashMap(10);
                map6.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
                map6.put(j.f24301Q, new S0.a(j.f24301Q, "TEXT", null, 0, 1, true));
                map6.put("userId", new S0.a("userId", "TEXT", null, 0, 1, true));
                map6.put("name", new S0.a("name", "TEXT", null, 0, 1, true));
                map6.put("mac", new S0.a("mac", "TEXT", null, 0, 1, false));
                map6.put("productSerialNo", new S0.a("productSerialNo", "TEXT", null, 0, 1, false));
                map6.put("deviceUniqueCode", new S0.a("deviceUniqueCode", "TEXT", null, 0, 1, false));
                map6.put("status", new S0.a("status", "INTEGER", null, 0, 1, true));
                map6.put("type", new S0.a("type", "INTEGER", null, 0, 1, true));
                map6.put("extra", new S0.a("extra", "TEXT", null, 0, 1, false));
                S0.e eVar6 = new S0.e(TmpConstant.DEVICES, map6, new HashSet(0), new HashSet(0));
                S0.e eVarA6 = S0.e.a(aVar, TmpConstant.DEVICES);
                if (eVar6.equals(eVarA6)) {
                    return new z(true, null);
                }
                return new z(false, "devices(com.ugreen.db.room.base.model.devicemanager.DevicesEntity).\n Expected:\n" + eVar6 + "\n Found:\n" + eVarA6);
            case 2:
                return e(aVar);
            default:
                HashMap map7 = new HashMap(15);
                map7.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
                map7.put("serialNo", new S0.a("serialNo", "TEXT", null, 0, 1, true));
                map7.put("name", new S0.a("name", "TEXT", null, 0, 1, true));
                map7.put("remark", new S0.a("remark", "TEXT", null, 0, 1, true));
                map7.put("status", new S0.a("status", "INTEGER", null, 0, 1, true));
                map7.put(Constants.SORT, new S0.a(Constants.SORT, "INTEGER", null, 0, 1, true));
                map7.put("type", new S0.a("type", "INTEGER", null, 0, 1, true));
                map7.put("audioFile", new S0.a("audioFile", "TEXT", null, 0, 1, true));
                map7.put("isRecommend", new S0.a("isRecommend", "INTEGER", null, 0, 1, true));
                map7.put("recommendSort", new S0.a("recommendSort", "INTEGER", null, 0, 1, true));
                map7.put("languagesJson", new S0.a("languagesJson", "TEXT", "'[]'", 0, 1, true));
                map7.put("imagesJson", new S0.a("imagesJson", "TEXT", "'[]'", 0, 1, true));
                map7.put("audioPath", new S0.a("audioPath", "TEXT", null, 0, 1, false));
                map7.put("createTime", new S0.a("createTime", "INTEGER", null, 0, 1, true));
                map7.put("updateTime", new S0.a("updateTime", "INTEGER", null, 0, 1, true));
                HashSet hashSet6 = new HashSet(0);
                HashSet hashSet7 = new HashSet(4);
                hashSet7.add(new S0.d("index_ug_white_noise_serialNo", true, Arrays.asList("serialNo"), Arrays.asList("ASC")));
                hashSet7.add(new S0.d("index_ug_white_noise_type", false, Arrays.asList("type"), Arrays.asList("ASC")));
                hashSet7.add(new S0.d("index_ug_white_noise_sort", false, Arrays.asList(Constants.SORT), Arrays.asList("ASC")));
                hashSet7.add(new S0.d("idx_ug_white_noise_recommend", false, Arrays.asList("isRecommend", "recommendSort"), Arrays.asList("ASC", "ASC")));
                S0.e eVar7 = new S0.e("ug_white_noise", map7, hashSet6, hashSet7);
                S0.e eVarA7 = S0.e.a(aVar, "ug_white_noise");
                if (eVar7.equals(eVarA7)) {
                    return new z(true, null);
                }
                return new z(false, "ug_white_noise(com.ugreen.db.room.base.model.whitenoise.WhiteNoiseEntity).\n Expected:\n" + eVar7 + "\n Found:\n" + eVarA7);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LanguagePackDB_Impl languagePackDB_Impl) {
        super(2);
        this.f28156a = 2;
        this.f28157b = languagePackDB_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(DataManagerDB_Impl dataManagerDB_Impl) {
        super(7);
        this.f28156a = 0;
        this.f28157b = dataManagerDB_Impl;
    }

    private final void a(T0.a aVar) {
    }

    private final void b(T0.a aVar) {
    }

    private final void c(T0.a aVar) {
    }

    private final void d(T0.a aVar) {
    }
}
