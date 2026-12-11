package com.ugreen.db.room.base.dao.datamanager;

import android.database.Cursor;
import android.os.CancellationSignal;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2082i;
import p281x9.C2185a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements RecordingsDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataManagerDB_Impl f27819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f27820b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f27821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1513k f27822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1513k f27823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1513k f27824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1513k f27825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1513k f27826i;
    public final C1513k j;
    public final C1513k k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C1513k f27827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1513k f27828m;

    public E(DataManagerDB_Impl dataManagerDB_Impl) {
        this.f27819a = dataManagerDB_Impl;
        this.f27820b = new C1510h(dataManagerDB_Impl, 2);
        this.c = new C1511i(dataManagerDB_Impl, 5);
        this.f27821d = new C1511i(dataManagerDB_Impl, 6);
        this.f27822e = new C1513k(dataManagerDB_Impl, 12);
        this.f27823f = new C1513k(dataManagerDB_Impl, 13);
        this.f27824g = new C1513k(dataManagerDB_Impl, 14);
        this.f27825h = new C1513k(dataManagerDB_Impl, 15);
        this.f27826i = new C1513k(dataManagerDB_Impl, 16);
        this.j = new C1513k(dataManagerDB_Impl, 17);
        this.k = new C1513k(dataManagerDB_Impl, 9);
        this.f27827l = new C1513k(dataManagerDB_Impl, 10);
        this.f27828m = new C1513k(dataManagerDB_Impl, 11);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new CallableC1527z(this, (RecordingsEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new L1.a(this, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object deleteByFileId(long j, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new A(this, j, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object deleteById(long j, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new A(this, j, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object deleteByUUId(String str, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new Z5.r(9, this, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return AbstractC1503a.c(this, (RecordingsEntity) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getAll(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "SELECT * FROM recordings");
        return androidx.room.g.d(this.f27819a, false, new CancellationSignal(), new D(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getAllByTypeList(List list, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("SELECT * FROM recordings WHERE type IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(")");
        androidx.room.A a2 = androidx.room.A.a(size, sbW.toString());
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            p281x9.w wVar = (p281x9.w) it.next();
            Integer numValueOf = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
            if (numValueOf == null) {
                a2.W(i3);
            } else {
                a2.L(i3, numValueOf.intValue());
            }
            i3++;
        }
        return androidx.room.g.d(this.f27819a, false, new CancellationSignal(), new D(this, a2, 5), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final InterfaceC2082i getAllFlow() {
        D d10 = new D(this, androidx.room.A.a(0, "SELECT * FROM recordings"), 3);
        return androidx.room.g.a(this.f27819a, false, new String[]{"recordings"}, d10);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getByFileId(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM recordings WHERE file_id = ?");
        return androidx.room.g.d(this.f27819a, false, AbstractC1141j.e(a2, 1, str), new D(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getByFileIdAndType(String str, p281x9.w wVar, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(2, "SELECT * FROM recordings WHERE file_id = ? AND type = ?");
        a2.H(1, str);
        Integer numValueOf = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf == null) {
            a2.W(2);
        } else {
            a2.L(2, numValueOf.intValue());
        }
        return androidx.room.g.d(this.f27819a, false, new CancellationSignal(), new D(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getById(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM recordings WHERE id = ?");
        return androidx.room.g.d(this.f27819a, false, AbstractC1141j.d(a2, 1, j), new D(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getByType(p281x9.w wVar, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM recordings WHERE type = ?");
        Integer numValueOf = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        return androidx.room.g.d(this.f27819a, false, new CancellationSignal(), new D(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final RecordingsEntity getByUUId(String str) throws IOException {
        p281x9.w wVar;
        Object next;
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM recordings WHERE uuid = ?");
        a2.H(1, str);
        DataManagerDB_Impl dataManagerDB_Impl = this.f27819a;
        dataManagerDB_Impl.assertNotSuspendingTransaction();
        Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, com.quick.qt.analytics.pro.j.f24301Q);
            int iL3 = p000a.a.L(cursorO, "file_id");
            int iL4 = p000a.a.L(cursorO, "provider_file_id");
            int iL5 = p000a.a.L(cursorO, "ai_type");
            int iL6 = p000a.a.L(cursorO, "type");
            int iL7 = p000a.a.L(cursorO, "name_index");
            int iL8 = p000a.a.L(cursorO, com.quick.qt.analytics.pro.j.f24328p);
            int iL9 = p000a.a.L(cursorO, "duration");
            int iL10 = p000a.a.L(cursorO, "extra");
            RecordingsEntity recordingsEntity = null;
            Object obj = null;
            p281x9.b bVar = null;
            if (cursorO.moveToFirst()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                Long lValueOf = cursorO.isNull(iL4) ? null : Long.valueOf(cursorO.getLong(iL4));
                Integer numValueOf = cursorO.isNull(iL5) ? null : Integer.valueOf(cursorO.getInt(iL5));
                Integer numValueOf2 = cursorO.isNull(iL6) ? null : Integer.valueOf(cursorO.getInt(iL6));
                if (numValueOf2 != null) {
                    int iIntValue = numValueOf2.intValue();
                    Iterator it = kotlin.collections.t.b0(p281x9.u.f38454b, p281x9.r.f38451b, p281x9.v.f38455b, p281x9.s.f38452b, p281x9.t.f38453b).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((p281x9.w) next).f38456a != iIntValue);
                    wVar = (p281x9.w) next;
                } else {
                    wVar = null;
                }
                if (wVar == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.RecordingType', but it was NULL.");
                }
                Integer numValueOf3 = cursorO.isNull(iL7) ? null : Integer.valueOf(cursorO.getInt(iL7));
                long j2 = cursorO.getLong(iL8);
                long j3 = cursorO.getLong(iL9);
                String string3 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string3 != null) {
                    C2185a c2185a = C2185a.c;
                    for (Object obj2 : kotlin.collections.t.b0(c2185a, C2185a.f38431b)) {
                        if (((p281x9.b) obj2).f38432a.equals(string3)) {
                            obj = obj2;
                            break;
                        }
                    }
                    bVar = (p281x9.b) obj;
                    if (bVar == null) {
                        bVar = c2185a;
                    }
                }
                recordingsEntity = new RecordingsEntity(j, string, string2, lValueOf, numValueOf, wVar, numValueOf3, j2, j3, bVar);
            }
            cursorO.close();
            a2.c();
            return recordingsEntity;
        } catch (Throwable th) {
            cursorO.close();
            a2.c();
            throw th;
        }
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getLegacyAiTypeCandidates(long j, int i3, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(2, "\n        SELECT DISTINCT r.id AS recordingId, f.device_id AS deviceId\n        FROM transcription t\n        INNER JOIN recordings r ON r.id = t.recording_id\n        INNER JOIN files f ON f.id = r.file_id\n        WHERE r.ai_type IS NULL\n        AND r.id > ?\n        ORDER BY r.id ASC\n        LIMIT ?\n        ");
        a2.L(1, j);
        return androidx.room.g.d(this.f27819a, false, AbstractC1141j.d(a2, 2, i3), new D(this, a2, 7), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object getMaxNameIndexOfDataType(p281x9.w wVar, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT COALESCE(MAX(name_index), 0) FROM recordings WHERE type = ? AND name_index IS NOT NULL");
        Integer numValueOf = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        return androidx.room.g.d(this.f27819a, false, new CancellationSignal(), new D(this, a2, 8), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new CallableC1527z(this, (RecordingsEntity) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object insertAndReturn(RecordingsEntity recordingsEntity, Continuation continuation) {
        return androidx.room.g.h(this.f27819a, new C1526y(this, recordingsEntity, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f27819a, new C1526y(this, (RecordingsEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object removeAllOfDataType(p281x9.b bVar, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new Z5.r(10, this, bVar), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new CallableC1527z(this, (RecordingsEntity) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object updateAiTypeIfMissing(long j, int i3, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new C(this, i3, j, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object updateDuration(long j, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new B(this, j2, j, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object updateNameIndex(long j, int i3, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new C(this, i3, j, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object updateStartTime(long j, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new B(this, j2, j, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao, com.ugreen.db.room.base.b
    public final Object getItemId(RecordingsEntity recordingsEntity, Continuation continuation) {
        Long l3 = new Long(recordingsEntity.getId());
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object exists(RecordingsEntity recordingsEntity, Continuation continuation) {
        return AbstractC1503a.c(this, recordingsEntity, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.RecordingsDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f27819a, new Z5.r(8, this, list), continuation);
    }
}
