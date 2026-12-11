package com.ugreen.db.room.base.dao.datamanager;

import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends androidx.room.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27886a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(RoomDatabase roomDatabase, int i3) {
        super(roomDatabase);
        this.f27886a = i3;
    }

    @Override // androidx.room.C
    public final String createQuery() {
        switch (this.f27886a) {
            case 0:
                return "DELETE FROM transcription";
            case 1:
                return "UPDATE transcription SET text = ? WHERE file_id = ?";
            case 2:
                return "UPDATE transcription SET text_list = ? WHERE file_id = ?";
            case 3:
                return "UPDATE transcription SET summary = ? WHERE file_id = ?";
            case 4:
                return "DELETE FROM translation WHERE id = ?";
            case 5:
                return "DELETE FROM translation WHERE file_id = ?";
            case 6:
                return "DELETE FROM translation";
            case 7:
                return "UPDATE translation SET text = ? WHERE file_id = ? AND language = ?";
            case 8:
                return "UPDATE translation SET text_list = ? WHERE file_id = ? AND language = ?";
            case 9:
                return "DELETE FROM translation WHERE extra = ?";
            case 10:
                return "DELETE FROM devices WHERE id = ?";
            case 11:
                return "DELETE FROM devices WHERE extra = ?";
            case 12:
                return "DELETE FROM ug_language_resource_ref WHERE id = ?";
            case 13:
                return "DELETE FROM ug_language_resource_ref WHERE language_pack_id = ?";
            case 14:
                return "DELETE FROM ug_language_resource_ref WHERE language_software_id = ?";
            case 15:
                return "DELETE FROM ug_language_resource_ref WHERE language_pack_id = ? AND language_software_id = ?";
            case 16:
                return "DELETE FROM ug_language_resource_ref";
            case 17:
                return "UPDATE ug_language_software SET resource_path = ?, update_time = ? WHERE id = ?";
            case 18:
                return "UPDATE ug_language_software SET resource_files = ?, update_time = ? WHERE id = ?";
            case 19:
                return "UPDATE ug_language_software SET version_code = ?, update_time = ? WHERE id = ?";
            case 20:
                return "\n        UPDATE ug_language_software \n        SET resource_url = ?,\n            resource_type = ?,\n            resource_size = ?,\n            e_tag = ?,\n            resource_md5 = ?,\n            version_code = ?,\n            downloaded_size = 0,\n            state = ?,\n            resource_path = ?,\n            resource_files = NULL,\n            update_time = ?\n        WHERE id = ?\n    ";
            case 21:
                return "\n        UPDATE ug_language_software \n        SET resource_url = ?,\n            resource_type = ?,\n            resource_size = ?,\n            e_tag = ?,\n            resource_md5 = ?,\n            update_time = ?\n        WHERE id = ?\n    ";
            case 22:
                return "UPDATE ug_language_software SET reference_count = reference_count + 1, update_time = ? WHERE id = ?";
            case 23:
                return "UPDATE ug_language_software SET reference_count = reference_count - 1, update_time = ? WHERE id = ? AND reference_count > 0";
            case 24:
                return "DELETE FROM ug_language_software WHERE id = ?";
            case 25:
                return "DELETE FROM ug_language_software WHERE software_serial_no = ?";
            case 26:
                return "DELETE FROM ug_language_software";
            case 27:
                return "UPDATE ug_language_software SET state = ?, update_time = ? WHERE id = ?";
            case 28:
                return "UPDATE ug_language_software SET downloaded_size = ?, update_time = ? WHERE id = ?";
            default:
                return "UPDATE ug_language_software SET e_tag = ?, update_time = ? WHERE id = ?";
        }
    }
}
