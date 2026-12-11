package com.ugreen.db.room.base.dao.languagepack;

import androidx.room.C;
import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28092a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(RoomDatabase roomDatabase, int i3) {
        super(roomDatabase);
        this.f28092a = i3;
    }

    @Override // androidx.room.C
    public final String createQuery() {
        switch (this.f28092a) {
            case 0:
                return "UPDATE ug_language_software_packs SET state = ?, progress = ?, is_update = ?, update_time = ? WHERE software_package_serial_no = ?";
            case 1:
                return "UPDATE ug_language_software_packs SET total_size = ?, update_time = ? WHERE software_package_serial_no = ?";
            case 2:
                return "DELETE FROM ug_language_software_packs WHERE id = ?";
            case 3:
                return "DELETE FROM ug_language_software_packs";
            case 4:
                return "UPDATE ug_language_software_packs SET state = ?, update_time = ? WHERE software_package_serial_no = ?";
            case 5:
                return "UPDATE ug_language_software_packs SET state = ?, progress = ?, update_time = ? WHERE software_package_serial_no = ?";
            case 6:
                return "UPDATE ug_language_software_packs SET progress = ?, update_time = ? WHERE software_package_serial_no = ?";
            case 7:
                return "UPDATE ug_language_software_packs SET is_update = ?, update_time = ? WHERE software_package_serial_no = ?";
            case 8:
                return "UPDATE ug_white_noise SET audioPath = ?, updateTime = ? WHERE serialNo = ?";
            case 9:
                return "UPDATE ug_white_noise SET audioPath = NULL, updateTime = ? WHERE serialNo = ?";
            default:
                return "DELETE FROM ug_white_noise";
        }
    }
}
