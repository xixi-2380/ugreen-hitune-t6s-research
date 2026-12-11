package com.jieli.bluetooth_connect.data;

import S0.e;
import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.h;
import androidx.room.p;
import androidx.room.t;
import androidx.room.y;
import androidx.room.z;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.reflect.x;
import com.jieli.bluetooth_connect.data.dao.HistoryRecordDao;
import com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class BtConnectDatabase_Impl extends BtConnectDatabase {
    private volatile HistoryRecordDao _historyRecordDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        T0.a aVarQ = super.getOpenHelper().Q();
        try {
            super.beginTransaction();
            aVarQ.h("DELETE FROM `HistoryRecord`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            aVarQ.S("PRAGMA wal_checkpoint(FULL)").close();
            if (!aVarQ.X()) {
                aVarQ.h("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public p createInvalidationTracker() {
        return new p(this, new HashMap(0), new HashMap(0), "HistoryRecord");
    }

    @Override // androidx.room.RoomDatabase
    public T0.b createOpenHelper(h hVar) {
        Y6.a aVar = new Y6.a(hVar, new y(3) { // from class: com.jieli.bluetooth_connect.data.BtConnectDatabase_Impl.1
            @Override // androidx.room.y
            public void createAllTables(T0.a aVar2) {
                aVar2.h("CREATE TABLE IF NOT EXISTS `HistoryRecord` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `address` TEXT NOT NULL, `mapped_address` TEXT, `dev_type` INTEGER NOT NULL, `connect_type` INTEGER NOT NULL, `sdk_flag` INTEGER NOT NULL, `vid` INTEGER NOT NULL, `uid` INTEGER NOT NULL, `pid` INTEGER NOT NULL, `left_dev_lat` REAL NOT NULL, `left_dev_lon` REAL NOT NULL, `left_dev_update_time` INTEGER NOT NULL, `right_dev_lat` REAL NOT NULL, `right_dev_lon` REAL NOT NULL, `right_dev_update_time` INTEGER NOT NULL, `online_time` INTEGER NOT NULL, `update_address` TEXT)");
                aVar2.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                aVar2.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '37c904c212639270e9bf47ab0db1554c')");
            }

            @Override // androidx.room.y
            public void dropAllTables(T0.a aVar2) {
                aVar2.h("DROP TABLE IF EXISTS `HistoryRecord`");
                if (((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((t) ((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks.get(i3)).b(aVar2);
                    }
                }
            }

            @Override // androidx.room.y
            public void onCreate(T0.a aVar2) {
                if (((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((t) ((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks.get(i3)).a(aVar2);
                    }
                }
            }

            @Override // androidx.room.y
            public void onOpen(T0.a aVar2) {
                ((RoomDatabase) BtConnectDatabase_Impl.this).mDatabase = aVar2;
                BtConnectDatabase_Impl.this.internalInitInvalidationTracker(aVar2);
                if (((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((t) ((RoomDatabase) BtConnectDatabase_Impl.this).mCallbacks.get(i3)).c(aVar2);
                    }
                }
            }

            @Override // androidx.room.y
            public void onPreMigrate(T0.a aVar2) throws IOException {
                p000a.b.A(aVar2);
            }

            @Override // androidx.room.y
            public z onValidateSchema(T0.a aVar2) {
                HashMap map = new HashMap(18);
                map.put("id", new S0.a("id", "INTEGER", null, 1, 1, true));
                map.put("name", new S0.a("name", "TEXT", null, 0, 1, false));
                map.put("address", new S0.a("address", "TEXT", null, 0, 1, true));
                map.put("mapped_address", new S0.a("mapped_address", "TEXT", null, 0, 1, false));
                map.put("dev_type", new S0.a("dev_type", "INTEGER", null, 0, 1, true));
                map.put("connect_type", new S0.a("connect_type", "INTEGER", null, 0, 1, true));
                map.put("sdk_flag", new S0.a("sdk_flag", "INTEGER", null, 0, 1, true));
                map.put("vid", new S0.a("vid", "INTEGER", null, 0, 1, true));
                map.put("uid", new S0.a("uid", "INTEGER", null, 0, 1, true));
                map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, new S0.a(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, "INTEGER", null, 0, 1, true));
                map.put("left_dev_lat", new S0.a("left_dev_lat", "REAL", null, 0, 1, true));
                map.put("left_dev_lon", new S0.a("left_dev_lon", "REAL", null, 0, 1, true));
                map.put("left_dev_update_time", new S0.a("left_dev_update_time", "INTEGER", null, 0, 1, true));
                map.put("right_dev_lat", new S0.a("right_dev_lat", "REAL", null, 0, 1, true));
                map.put("right_dev_lon", new S0.a("right_dev_lon", "REAL", null, 0, 1, true));
                map.put("right_dev_update_time", new S0.a("right_dev_update_time", "INTEGER", null, 0, 1, true));
                map.put("online_time", new S0.a("online_time", "INTEGER", null, 0, 1, true));
                map.put("update_address", new S0.a("update_address", "TEXT", null, 0, 1, false));
                e eVar = new e("HistoryRecord", map, new HashSet(0), new HashSet(0));
                e eVarA = e.a(aVar2, "HistoryRecord");
                if (eVar.equals(eVarA)) {
                    return new z(true, null);
                }
                return new z(false, "HistoryRecord(com.jieli.bluetooth_connect.bean.history.HistoryRecord).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
            }

            @Override // androidx.room.y
            public void onPostMigrate(T0.a aVar2) {
            }
        }, "37c904c212639270e9bf47ab0db1554c", "9eb7cb727e7ddaae57f54c68f427f12d");
        Context context = hVar.f13603a;
        kotlin.jvm.internal.h.g(context, "context");
        return hVar.c.u(new x(context, hVar.f13604b, aVar));
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(HistoryRecordDao.class, HistoryRecordDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.jieli.bluetooth_connect.data.BtConnectDatabase
    public HistoryRecordDao historyRecordDao() {
        HistoryRecordDao historyRecordDao;
        if (this._historyRecordDao != null) {
            return this._historyRecordDao;
        }
        synchronized (this) {
            try {
                if (this._historyRecordDao == null) {
                    this._historyRecordDao = new HistoryRecordDao_Impl(this);
                }
                historyRecordDao = this._historyRecordDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return historyRecordDao;
    }
}
