package com.jieli.bluetooth_connect.data.dao;

import T0.e;
import android.database.Cursor;
import androidx.room.A;
import androidx.room.RoomDatabase;
import androidx.room.j;
import androidx.room.k;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.h;
import p000a.a;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class HistoryRecordDao_Impl implements HistoryRecordDao {
    private final RoomDatabase __db;
    private final j __deletionAdapterOfHistoryRecord;
    private final k __insertionAdapterOfHistoryRecord;
    private final j __updateAdapterOfHistoryRecord;

    public HistoryRecordDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfHistoryRecord = new k(roomDatabase) { // from class: com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(roomDatabase);
                h.g(roomDatabase, "database");
            }

            @Override // androidx.room.C
            public String createQuery() {
                return "INSERT OR ABORT INTO `HistoryRecord` (`id`,`name`,`address`,`mapped_address`,`dev_type`,`connect_type`,`sdk_flag`,`vid`,`uid`,`pid`,`left_dev_lat`,`left_dev_lon`,`left_dev_update_time`,`right_dev_lat`,`right_dev_lon`,`right_dev_update_time`,`online_time`,`update_address`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.k
            public void bind(e eVar, HistoryRecord historyRecord) {
                eVar.L(1, historyRecord.getId());
                if (historyRecord.getName() == null) {
                    eVar.W(2);
                } else {
                    eVar.H(2, historyRecord.getName());
                }
                if (historyRecord.getAddress() == null) {
                    eVar.W(3);
                } else {
                    eVar.H(3, historyRecord.getAddress());
                }
                if (historyRecord.getMappedAddress() == null) {
                    eVar.W(4);
                } else {
                    eVar.H(4, historyRecord.getMappedAddress());
                }
                eVar.L(5, historyRecord.getDevType());
                eVar.L(6, historyRecord.getConnectType());
                eVar.L(7, historyRecord.getSdkFlag());
                eVar.L(8, historyRecord.getVid());
                eVar.L(9, historyRecord.getUid());
                eVar.L(10, historyRecord.getPid());
                eVar.V(historyRecord.getLeftDevLatitude(), 11);
                eVar.V(historyRecord.getLeftDevLongitude(), 12);
                eVar.L(13, historyRecord.getLeftDevUpdateTime());
                eVar.V(historyRecord.getRightDevLatitude(), 14);
                eVar.V(historyRecord.getRightDevLongitude(), 15);
                eVar.L(16, historyRecord.getRightDevUpdateTime());
                eVar.L(17, historyRecord.getOnlineTime());
                if (historyRecord.getUpdateAddress() == null) {
                    eVar.W(18);
                } else {
                    eVar.H(18, historyRecord.getUpdateAddress());
                }
            }
        };
        this.__deletionAdapterOfHistoryRecord = new j(roomDatabase) { // from class: com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl.2
            @Override // androidx.room.C
            public String createQuery() {
                return "DELETE FROM `HistoryRecord` WHERE `id` = ?";
            }

            @Override // androidx.room.j
            public void bind(e eVar, HistoryRecord historyRecord) {
                eVar.L(1, historyRecord.getId());
            }
        };
        this.__updateAdapterOfHistoryRecord = new j(roomDatabase) { // from class: com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl.3
            @Override // androidx.room.C
            public String createQuery() {
                return "UPDATE OR ABORT `HistoryRecord` SET `id` = ?,`name` = ?,`address` = ?,`mapped_address` = ?,`dev_type` = ?,`connect_type` = ?,`sdk_flag` = ?,`vid` = ?,`uid` = ?,`pid` = ?,`left_dev_lat` = ?,`left_dev_lon` = ?,`left_dev_update_time` = ?,`right_dev_lat` = ?,`right_dev_lon` = ?,`right_dev_update_time` = ?,`online_time` = ?,`update_address` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.j
            public void bind(e eVar, HistoryRecord historyRecord) {
                eVar.L(1, historyRecord.getId());
                if (historyRecord.getName() == null) {
                    eVar.W(2);
                } else {
                    eVar.H(2, historyRecord.getName());
                }
                if (historyRecord.getAddress() == null) {
                    eVar.W(3);
                } else {
                    eVar.H(3, historyRecord.getAddress());
                }
                if (historyRecord.getMappedAddress() == null) {
                    eVar.W(4);
                } else {
                    eVar.H(4, historyRecord.getMappedAddress());
                }
                eVar.L(5, historyRecord.getDevType());
                eVar.L(6, historyRecord.getConnectType());
                eVar.L(7, historyRecord.getSdkFlag());
                eVar.L(8, historyRecord.getVid());
                eVar.L(9, historyRecord.getUid());
                eVar.L(10, historyRecord.getPid());
                eVar.V(historyRecord.getLeftDevLatitude(), 11);
                eVar.V(historyRecord.getLeftDevLongitude(), 12);
                eVar.L(13, historyRecord.getLeftDevUpdateTime());
                eVar.V(historyRecord.getRightDevLatitude(), 14);
                eVar.V(historyRecord.getRightDevLongitude(), 15);
                eVar.L(16, historyRecord.getRightDevUpdateTime());
                eVar.L(17, historyRecord.getOnlineTime());
                if (historyRecord.getUpdateAddress() == null) {
                    eVar.W(18);
                } else {
                    eVar.H(18, historyRecord.getUpdateAddress());
                }
                eVar.L(19, historyRecord.getId());
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void addHistoryRecord(HistoryRecord historyRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfHistoryRecord.insert(historyRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public HistoryRecord getHistoryRecord(String str) {
        A a2;
        A a10 = A.a(3, "SELECT * FROM HistoryRecord WHERE address LIKE ? OR mapped_address LIKE ? OR update_address LIKE ? ORDER BY online_time DESC LIMIT 1");
        if (str == null) {
            a10.W(1);
        } else {
            a10.H(1, str);
        }
        if (str == null) {
            a10.W(2);
        } else {
            a10.H(2, str);
        }
        if (str == null) {
            a10.W(3);
        } else {
            a10.H(3, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorO = b.O(this.__db, a10, false);
            try {
                int iL = a.L(cursorO, "id");
                int iL2 = a.L(cursorO, "name");
                int iL3 = a.L(cursorO, "address");
                int iL4 = a.L(cursorO, "mapped_address");
                int iL5 = a.L(cursorO, "dev_type");
                int iL6 = a.L(cursorO, "connect_type");
                int iL7 = a.L(cursorO, "sdk_flag");
                int iL8 = a.L(cursorO, "vid");
                int iL9 = a.L(cursorO, "uid");
                int iL10 = a.L(cursorO, MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                int iL11 = a.L(cursorO, "left_dev_lat");
                int iL12 = a.L(cursorO, "left_dev_lon");
                int iL13 = a.L(cursorO, "left_dev_update_time");
                a2 = a10;
                try {
                    int iL14 = a.L(cursorO, "right_dev_lat");
                    try {
                        int iL15 = a.L(cursorO, "right_dev_lon");
                        int iL16 = a.L(cursorO, "right_dev_update_time");
                        int iL17 = a.L(cursorO, "online_time");
                        int iL18 = a.L(cursorO, "update_address");
                        HistoryRecord historyRecord = null;
                        if (cursorO.moveToFirst()) {
                            HistoryRecord historyRecord2 = new HistoryRecord();
                            historyRecord2.setId(cursorO.getInt(iL));
                            historyRecord2.setName(cursorO.isNull(iL2) ? null : cursorO.getString(iL2));
                            historyRecord2.setAddress(cursorO.isNull(iL3) ? null : cursorO.getString(iL3));
                            historyRecord2.setMappedAddress(cursorO.isNull(iL4) ? null : cursorO.getString(iL4));
                            historyRecord2.setDevType(cursorO.getInt(iL5));
                            historyRecord2.setConnectType(cursorO.getInt(iL6));
                            historyRecord2.setSdkFlag(cursorO.getInt(iL7));
                            historyRecord2.setVid(cursorO.getInt(iL8));
                            historyRecord2.setUid(cursorO.getInt(iL9));
                            historyRecord2.setPid(cursorO.getInt(iL10));
                            historyRecord2.setLeftDevLatitude(cursorO.getDouble(iL11));
                            historyRecord2.setLeftDevLongitude(cursorO.getDouble(iL12));
                            historyRecord2.setLeftDevUpdateTime(cursorO.getLong(iL13));
                            historyRecord2.setRightDevLatitude(cursorO.getDouble(iL14));
                            historyRecord2.setRightDevLongitude(cursorO.getDouble(iL15));
                            historyRecord2.setRightDevUpdateTime(cursorO.getLong(iL16));
                            historyRecord2.setOnlineTime(cursorO.getLong(iL17));
                            historyRecord2.setUpdateAddress(cursorO.isNull(iL18) ? null : cursorO.getString(iL18));
                            historyRecord = historyRecord2;
                        }
                        this.__db.setTransactionSuccessful();
                        cursorO.close();
                        a2.c();
                        this.__db.endTransaction();
                        return historyRecord;
                    } catch (Throwable th) {
                        th = th;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                a2 = a10;
            }
        } catch (Throwable th4) {
            this.__db.endTransaction();
            throw th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T0.d, androidx.room.A] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public List<HistoryRecord> getHistoryRecordList() throws Throwable {
        A a2;
        HistoryRecordDao_Impl historyRecordDao_ImplA = A.a(0, "SELECT * FROM HistoryRecord ORDER BY online_time DESC");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            try {
                Cursor cursorO = b.O(this.__db, historyRecordDao_ImplA, false);
                try {
                    int iL = a.L(cursorO, "id");
                    int iL2 = a.L(cursorO, "name");
                    int iL3 = a.L(cursorO, "address");
                    int iL4 = a.L(cursorO, "mapped_address");
                    int iL5 = a.L(cursorO, "dev_type");
                    int iL6 = a.L(cursorO, "connect_type");
                    int iL7 = a.L(cursorO, "sdk_flag");
                    int iL8 = a.L(cursorO, "vid");
                    int iL9 = a.L(cursorO, "uid");
                    int iL10 = a.L(cursorO, MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                    int iL11 = a.L(cursorO, "left_dev_lat");
                    int iL12 = a.L(cursorO, "left_dev_lon");
                    int iL13 = a.L(cursorO, "left_dev_update_time");
                    a2 = historyRecordDao_ImplA;
                    try {
                        int iL14 = a.L(cursorO, "right_dev_lat");
                        try {
                            int iL15 = a.L(cursorO, "right_dev_lon");
                            int iL16 = a.L(cursorO, "right_dev_update_time");
                            int iL17 = a.L(cursorO, "online_time");
                            int iL18 = a.L(cursorO, "update_address");
                            int i3 = iL14;
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                HistoryRecord historyRecord = new HistoryRecord();
                                ArrayList arrayList2 = arrayList;
                                historyRecord.setId(cursorO.getInt(iL));
                                historyRecord.setName(cursorO.isNull(iL2) ? null : cursorO.getString(iL2));
                                historyRecord.setAddress(cursorO.isNull(iL3) ? null : cursorO.getString(iL3));
                                historyRecord.setMappedAddress(cursorO.isNull(iL4) ? null : cursorO.getString(iL4));
                                historyRecord.setDevType(cursorO.getInt(iL5));
                                historyRecord.setConnectType(cursorO.getInt(iL6));
                                historyRecord.setSdkFlag(cursorO.getInt(iL7));
                                historyRecord.setVid(cursorO.getInt(iL8));
                                historyRecord.setUid(cursorO.getInt(iL9));
                                historyRecord.setPid(cursorO.getInt(iL10));
                                int i10 = iL;
                                historyRecord.setLeftDevLatitude(cursorO.getDouble(iL11));
                                historyRecord.setLeftDevLongitude(cursorO.getDouble(iL12));
                                historyRecord.setLeftDevUpdateTime(cursorO.getLong(iL13));
                                int i11 = iL2;
                                int i12 = i3;
                                int i13 = iL3;
                                historyRecord.setRightDevLatitude(cursorO.getDouble(i12));
                                int i14 = iL15;
                                historyRecord.setRightDevLongitude(cursorO.getDouble(i14));
                                int i15 = iL16;
                                historyRecord.setRightDevUpdateTime(cursorO.getLong(i15));
                                int i16 = iL17;
                                historyRecord.setOnlineTime(cursorO.getLong(i16));
                                int i17 = iL18;
                                historyRecord.setUpdateAddress(cursorO.isNull(i17) ? null : cursorO.getString(i17));
                                arrayList = arrayList2;
                                arrayList.add(historyRecord);
                                iL17 = i16;
                                iL2 = i11;
                                iL15 = i14;
                                iL16 = i15;
                                iL3 = i13;
                                i3 = i12;
                                iL18 = i17;
                                iL = i10;
                            }
                            try {
                                this.__db.setTransactionSuccessful();
                                cursorO.close();
                                a2.c();
                                this.__db.endTransaction();
                                return arrayList;
                            } catch (Throwable th) {
                                th = th;
                                cursorO.close();
                                a2.c();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    a2 = historyRecordDao_ImplA;
                }
            } catch (Throwable th5) {
                th = th5;
                historyRecordDao_ImplA.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            historyRecordDao_ImplA = this;
            historyRecordDao_ImplA.__db.endTransaction();
            throw th;
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void removeHistoryRecord(HistoryRecord historyRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfHistoryRecord.handle(historyRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void removeHistoryRecords(List<HistoryRecord> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfHistoryRecord.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void updateHistoryRecord(HistoryRecord historyRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfHistoryRecord.handle(historyRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.jieli.bluetooth_connect.data.dao.HistoryRecordDao
    public void updateHistoryRecords(List<HistoryRecord> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfHistoryRecord.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
