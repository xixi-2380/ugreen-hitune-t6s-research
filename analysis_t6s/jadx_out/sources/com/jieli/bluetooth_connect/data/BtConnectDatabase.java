package com.jieli.bluetooth_connect.data;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.g;
import androidx.room.s;
import com.jieli.bluetooth_connect.data.dao.HistoryRecordDao;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BtConnectDatabase extends RoomDatabase {
    public static final String DATABASE_NAME = "bt_data.db";
    static final R0.a MIGRATION_1_2;
    static final R0.a MIGRATION_2_3;

    static {
        int i3 = 2;
        MIGRATION_1_2 = new R0.a(1, i3) { // from class: com.jieli.bluetooth_connect.data.BtConnectDatabase.1
            @Override // R0.a
            public void migrate(T0.a aVar) {
                aVar.h("ALTER TABLE HistoryRecord RENAME TO __HistoryRecord_old");
                aVar.h("CREATE TABLE IF NOT EXISTS `HistoryRecord` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `address` TEXT NOT NULL, `mapped_address` TEXT, `dev_type` INTEGER NOT NULL, `connect_type` INTEGER NOT NULL, `sdk_flag` INTEGER NOT NULL, `vid` INTEGER NOT NULL, `uid` INTEGER NOT NULL, `pid` INTEGER NOT NULL, `left_dev_lat` REAL NOT NULL, `left_dev_lon` REAL NOT NULL, `left_dev_update_time` INTEGER NOT NULL, `right_dev_lat` REAL NOT NULL, `right_dev_lon` REAL NOT NULL, `right_dev_update_time` INTEGER NOT NULL, `online_time` INTEGER NOT NULL)");
                aVar.h("INSERT INTO `HistoryRecord`(`name`, `address`, `mapped_address`, `dev_type`, `connect_type`, `sdk_flag`, `vid`, `uid`, `pid`, `left_dev_lat`, `left_dev_lon`, `left_dev_update_time`, `right_dev_lat`, `right_dev_lon`, `right_dev_update_time`, `online_time`) SELECT `name`, `address`, `mapped_address`, `dev_type`, `connect_type`, `sdk_flag`, `vid`, `uid`, `pid`, `left_dev_lat`, `left_dev_lon`, `left_dev_update_time`, `right_dev_lat`, `right_dev_lon`, `right_dev_update_time`, `online_time` FROM __HistoryRecord_old");
                aVar.h("DROP TABLE __HistoryRecord_old;");
            }
        };
        MIGRATION_2_3 = new R0.a(i3, 3) { // from class: com.jieli.bluetooth_connect.data.BtConnectDatabase.2
            @Override // R0.a
            public void migrate(T0.a aVar) {
                aVar.h("ALTER TABLE HistoryRecord ADD COLUMN `update_address` TEXT DEFAULT \"\"");
            }
        };
    }

    public static BtConnectDatabase buildDatabase(Context context) {
        s sVarB = g.b(context, BtConnectDatabase.class, DATABASE_NAME);
        sVarB.f13640i = true;
        sVarB.a(MIGRATION_1_2, MIGRATION_2_3);
        return (BtConnectDatabase) sVarB.b();
    }

    public abstract HistoryRecordDao historyRecordDao();
}
