package com.ugreen.db.room.base.dao.datamanager;

import androidx.room.RoomDatabase;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1513k extends androidx.room.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27942a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1513k(RoomDatabase roomDatabase, int i3) {
        super(roomDatabase);
        this.f27942a = i3;
    }

    @Override // androidx.room.C
    public final String createQuery() {
        switch (this.f27942a) {
            case 0:
                return "DELETE FROM translation WHERE file_id = ?";
            case 1:
                return "UPDATE files SET status = ? WHERE id = ?";
            case 2:
                return "DELETE FROM translation WHERE id = ?";
            case 3:
                return "DELETE FROM files WHERE id = ?";
            case 4:
                return "DELETE FROM files";
            case 5:
                return "UPDATE files SET status = ? WHERE id = ?";
            case 6:
                return "UPDATE files SET device_id = ? WHERE id = ?";
            case 7:
                return "UPDATE files SET name = ? WHERE id = ?";
            case 8:
                return "DELETE FROM files WHERE extra = ?";
            case 9:
                return "UPDATE recordings SET name_index = ? WHERE id = ?";
            case 10:
                return "UPDATE recordings SET ai_type = ? WHERE id = ? AND ai_type IS NULL";
            case 11:
                return "DELETE FROM recordings WHERE extra = ?";
            case 12:
                return "DELETE FROM recordings WHERE id = ?";
            case 13:
                return "DELETE FROM recordings WHERE file_id = ?";
            case 14:
                return "DELETE FROM recordings WHERE uuid = ?";
            case 15:
                return "DELETE FROM recordings";
            case 16:
                return "UPDATE recordings SET start_time = ? WHERE id = ?";
            case 17:
                return "UPDATE recordings SET duration = ? WHERE id = ?";
            case 18:
                return "\n        UPDATE summary_detail\n        SET status = ?, update_time = ?\n        WHERE transcription_id = ? AND summary_template_id = ?\n        AND target_language = ? AND ai_type = ?\n        ";
            case 19:
                return "DELETE FROM summary_detail WHERE transcription_id = ?";
            case 20:
                return "UPDATE summary_detail SET summary = ?, status = ?, update_time = ? WHERE task_id = ?";
            case 21:
                return "\n        UPDATE summary_detail\n        SET summary = ?, status = ?, update_time = ?\n        WHERE transcription_id = ? AND summary_template_id = ?\n        ";
            case 22:
                return "\n        UPDATE summary_detail\n        SET summary = ?, status = ?, update_time = ?\n        WHERE transcription_id = ? AND summary_template_id = ?\n        AND target_language = ? AND ai_type = ?\n        ";
            case 23:
                return "\n        UPDATE summary_detail\n        SET summary = ?, title = ?, status = ?, update_time = ?\n        WHERE transcription_id = ? AND summary_template_id = ?\n        AND target_language = ? AND ai_type = ?\n        ";
            case 24:
                return "\n        UPDATE summary_detail\n        SET status = ?, update_time = ?\n        WHERE transcription_id = ? AND summary_template_id = ?\n        ";
            case 25:
                return "UPDATE transcription SET summary_updateTime = ? WHERE file_id = ?";
            case 26:
                return "UPDATE transcription SET output_language = ? WHERE file_id = ?";
            case 27:
                return "DELETE FROM transcription WHERE extra = ?";
            case 28:
                return "DELETE FROM transcription WHERE id = ?";
            default:
                return "DELETE FROM transcription WHERE file_id = ?";
        }
    }
}
