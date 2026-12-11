package com.ugreen.db.room.base.dao.datamanager;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.collection.C0366b;
import androidx.collection.C0367c;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.InterfaceC2082i;
import p281x9.C2185a;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1514l implements DMDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataManagerDB_Impl f27943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f27944b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f27945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1511i f27946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1513k f27947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1513k f27948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1513k f27949h;

    public C1514l(DataManagerDB_Impl dataManagerDB_Impl) {
        this.f27943a = dataManagerDB_Impl;
        int i3 = 0;
        this.f27944b = new C1510h(dataManagerDB_Impl, i3);
        this.c = new C1511i(dataManagerDB_Impl, i3);
        this.f27945d = new C1511i(dataManagerDB_Impl, 1);
        this.f27946e = new C1511i(dataManagerDB_Impl, 2);
        this.f27947f = new C1513k(dataManagerDB_Impl, 0);
        this.f27948g = new C1513k(dataManagerDB_Impl, 1);
        this.f27949h = new C1513k(dataManagerDB_Impl, 2);
    }

    public final void a(androidx.collection.f fVar) {
        int i3;
        int i10;
        p281x9.w wVar;
        Object obj;
        p281x9.b bVar;
        Object next;
        C0367c c0367c = (C0367c) fVar.keySet();
        androidx.collection.f fVar2 = c0367c.f8041a;
        if (fVar2.isEmpty()) {
            return;
        }
        int i11 = 2;
        if (fVar.c > 999) {
            com.bumptech.glide.c.M(fVar, new C1504b(this, 2));
            return;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w("SELECT `id`,`uuid`,`file_id`,`provider_file_id`,`ai_type`,`type`,`name_index`,`start_time`,`duration`,`extra` FROM `recordings` WHERE `file_id` IN (");
        int i12 = fVar2.c;
        com.bumptech.glide.d.e(sbW, i12);
        sbW.append(")");
        androidx.room.A a2 = androidx.room.A.a(i12, sbW.toString());
        Iterator it = c0367c.iterator();
        int i13 = 1;
        int i14 = 1;
        while (true) {
            C0366b c0366b = (C0366b) it;
            if (!c0366b.hasNext()) {
                break;
            }
            a2.H(i14, (String) c0366b.next());
            i14++;
        }
        int i15 = 0;
        Cursor cursorO = p000a.b.O(this.f27943a, a2, false);
        try {
            int iK = p000a.a.K(cursorO, "file_id");
            if (iK == -1) {
                cursorO.close();
                return;
            }
            while (cursorO.moveToNext()) {
                ArrayList arrayList = (ArrayList) fVar.get(cursorO.getString(iK));
                if (arrayList != null) {
                    long j = cursorO.getLong(i15);
                    String string = cursorO.getString(i13);
                    String string2 = cursorO.getString(i11);
                    Long lValueOf = cursorO.isNull(3) ? null : Long.valueOf(cursorO.getLong(3));
                    Integer numValueOf = cursorO.isNull(4) ? null : Integer.valueOf(cursorO.getInt(4));
                    i3 = i13;
                    Integer numValueOf2 = cursorO.isNull(5) ? null : Integer.valueOf(cursorO.getInt(5));
                    if (numValueOf2 != null) {
                        i10 = i15;
                        int iIntValue = numValueOf2.intValue();
                        p281x9.w[] wVarArr = new p281x9.w[5];
                        wVarArr[i10] = p281x9.u.f38454b;
                        wVarArr[i3] = p281x9.r.f38451b;
                        wVarArr[i11] = p281x9.v.f38455b;
                        wVarArr[3] = p281x9.s.f38452b;
                        wVarArr[4] = p281x9.t.f38453b;
                        Iterator it2 = kotlin.collections.t.b0(wVarArr).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (((p281x9.w) next).f38456a != iIntValue);
                        wVar = (p281x9.w) next;
                    } else {
                        i10 = i15;
                        wVar = null;
                    }
                    if (wVar == null) {
                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.RecordingType', but it was NULL.");
                    }
                    Integer numValueOf3 = cursorO.isNull(6) ? null : Integer.valueOf(cursorO.getInt(6));
                    long j2 = cursorO.getLong(7);
                    long j3 = cursorO.getLong(8);
                    String string3 = cursorO.isNull(9) ? null : cursorO.getString(9);
                    if (string3 == null) {
                        bVar = null;
                    } else {
                        C2185a c2185a = C2185a.c;
                        p281x9.b[] bVarArr = new p281x9.b[i11];
                        bVarArr[i10] = c2185a;
                        bVarArr[i3] = C2185a.f38431b;
                        Iterator it3 = kotlin.collections.t.b0(bVarArr).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                obj = null;
                                break;
                            }
                            Object next2 = it3.next();
                            if (((p281x9.b) next2).f38432a.equals(string3)) {
                                obj = next2;
                                break;
                            }
                        }
                        p281x9.b bVar2 = (p281x9.b) obj;
                        if (bVar2 == null) {
                            bVar2 = c2185a;
                        }
                        bVar = bVar2;
                    }
                    arrayList.add(new RecordingsEntity(j, string, string2, lValueOf, numValueOf, wVar, numValueOf3, j2, j3, bVar));
                } else {
                    i3 = i13;
                    i10 = i15;
                }
                i13 = i3;
                i15 = i10;
                i11 = 2;
            }
            cursorO.close();
        } catch (Throwable th) {
            cursorO.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2, types: [x9.b] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v2 */
    public final void b(androidx.collection.f fVar) {
        int i3;
        int i10;
        androidx.collection.f fVar2 = fVar;
        C0367c c0367c = (C0367c) fVar2.keySet();
        androidx.collection.f fVar3 = c0367c.f8041a;
        if (fVar3.isEmpty()) {
            return;
        }
        int i11 = 1;
        if (fVar2.c > 999) {
            com.bumptech.glide.c.M(fVar2, new C1504b(this, 1));
            return;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w("SELECT `id`,`file_id`,`recording_id`,`uuid`,`text`,`text_list`,`summary`,`mind_map`,`model_code`,`model_name`,`use_key_point_content_summary`,`input_language`,`output_language`,`extra`,`updateTime`,`summary_updateTime`,`cur_is_show_spk`,`create_time` FROM `transcription` WHERE `file_id` IN (");
        int i12 = fVar3.c;
        com.bumptech.glide.d.e(sbW, i12);
        sbW.append(")");
        androidx.room.A a2 = androidx.room.A.a(i12, sbW.toString());
        Iterator it = c0367c.iterator();
        int i13 = 1;
        while (true) {
            C0366b c0366b = (C0366b) it;
            if (!c0366b.hasNext()) {
                break;
            }
            a2.H(i13, (String) c0366b.next());
            i13++;
        }
        int i14 = 0;
        Cursor cursorO = p000a.b.O(this.f27943a, a2, false);
        try {
            int iK = p000a.a.K(cursorO, "file_id");
            if (iK == -1) {
                return;
            }
            while (cursorO.moveToNext()) {
                ArrayList arrayList = (ArrayList) fVar2.get(cursorO.getString(iK));
                if (arrayList != null) {
                    long j = cursorO.getLong(i14);
                    String string = cursorO.getString(i11);
                    long j2 = cursorO.getLong(2);
                    String string2 = cursorO.getString(3);
                    Object obj = null;
                    String string3 = cursorO.isNull(4) ? null : cursorO.getString(4);
                    String string4 = cursorO.isNull(5) ? null : cursorO.getString(5);
                    i3 = i14;
                    String string5 = cursorO.isNull(6) ? null : cursorO.getString(6);
                    i10 = i11;
                    String string6 = cursorO.isNull(7) ? null : cursorO.getString(7);
                    String string7 = cursorO.isNull(8) ? null : cursorO.getString(8);
                    String string8 = cursorO.isNull(9) ? null : cursorO.getString(9);
                    int i15 = cursorO.getInt(10);
                    String string9 = cursorO.isNull(11) ? null : cursorO.getString(11);
                    String string10 = cursorO.isNull(12) ? null : cursorO.getString(12);
                    String string11 = cursorO.isNull(13) ? null : cursorO.getString(13);
                    if (string11 != null) {
                        C2185a c2185a = C2185a.c;
                        p281x9.b[] bVarArr = new p281x9.b[2];
                        bVarArr[i3] = c2185a;
                        bVarArr[i10] = C2185a.f38431b;
                        for (Object obj2 : kotlin.collections.t.b0(bVarArr)) {
                            if (((p281x9.b) obj2).f38432a.equals(string11)) {
                                obj = obj2;
                                break;
                            }
                        }
                        obj = (p281x9.b) obj;
                        if (obj == null) {
                            obj = c2185a;
                        }
                    }
                    arrayList.add(new TranscriptionEntity(j, string, j2, string2, string3, string4, string5, string6, string7, string8, i15, string9, string10, obj, cursorO.getLong(14), cursorO.getLong(15), cursorO.getInt(16) != 0 ? i10 : i3, cursorO.getLong(17)));
                } else {
                    i3 = i14;
                    i10 = i11;
                }
                fVar2 = fVar;
                i14 = i3;
                i11 = i10;
            }
        } finally {
            cursorO.close();
        }
    }

    public final void c(androidx.collection.f fVar) {
        int i3;
        C0367c c0367c = (C0367c) fVar.keySet();
        androidx.collection.f fVar2 = c0367c.f8041a;
        if (fVar2.isEmpty()) {
            return;
        }
        int i10 = 0;
        if (fVar.c > 999) {
            com.bumptech.glide.c.M(fVar, new C1504b(this, 0));
            return;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w("SELECT `id`,`file_id`,`uuid`,`transcription_id`,`language`,`text`,`text_list`,`extra`,`create_time`,`update_time` FROM `translation` WHERE `file_id` IN (");
        int i11 = fVar2.c;
        com.bumptech.glide.d.e(sbW, i11);
        sbW.append(")");
        androidx.room.A a2 = androidx.room.A.a(i11, sbW.toString());
        Iterator it = c0367c.iterator();
        int i12 = 1;
        int i13 = 1;
        while (true) {
            C0366b c0366b = (C0366b) it;
            if (!c0366b.hasNext()) {
                break;
            }
            a2.H(i13, (String) c0366b.next());
            i13++;
        }
        Cursor cursorO = p000a.b.O(this.f27943a, a2, false);
        try {
            int iK = p000a.a.K(cursorO, "file_id");
            if (iK == -1) {
                return;
            }
            while (cursorO.moveToNext()) {
                ArrayList arrayList = (ArrayList) fVar.get(cursorO.getString(iK));
                if (arrayList != null) {
                    long j = cursorO.getLong(i10);
                    String string = cursorO.getString(i12);
                    String string2 = cursorO.getString(2);
                    long j2 = cursorO.getLong(3);
                    String string3 = cursorO.getString(4);
                    Object obj = null;
                    p281x9.b bVar = null;
                    String string4 = cursorO.isNull(5) ? null : cursorO.getString(5);
                    i3 = i12;
                    String string5 = cursorO.isNull(6) ? null : cursorO.getString(6);
                    String string6 = cursorO.isNull(7) ? null : cursorO.getString(7);
                    if (string6 != null) {
                        C2185a c2185a = C2185a.c;
                        p281x9.b[] bVarArr = new p281x9.b[2];
                        bVarArr[i10] = c2185a;
                        bVarArr[i3] = C2185a.f38431b;
                        for (Object obj2 : kotlin.collections.t.b0(bVarArr)) {
                            if (((p281x9.b) obj2).f38432a.equals(string6)) {
                                obj = obj2;
                                break;
                            }
                        }
                        bVar = (p281x9.b) obj;
                        if (bVar == null) {
                            bVar = c2185a;
                        }
                    }
                    arrayList.add(new TranslationEntity(j, string, string2, j2, string3, string4, string5, bVar, cursorO.getLong(8), cursorO.getLong(9)));
                } else {
                    i3 = i12;
                }
                i12 = i3;
                i10 = 0;
            }
        } finally {
            cursorO.close();
        }
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object countByDeviceId(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT COUNT(*) FROM files WHERE device_id = ?");
        return androidx.room.g.d(this.f27943a, false, AbstractC1141j.d(a2, 1, j), new CallableC1509g(this, a2, 12), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object countGroupByDeviceId(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "\n        SELECT device_id, COUNT(*) as count FROM files\n        GROUP BY device_id\n    ");
        return androidx.room.g.d(this.f27943a, false, new CancellationSignal(), new CallableC1509g(this, a2, 15), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object deleteTranslationAndUpdateFileStatus(final long j, Continuation continuation) {
        return androidx.room.g.h(this.f27943a, new Function1() { // from class: com.ugreen.db.room.base.dao.datamanager.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1514l c1514l = this.f27928a;
                c1514l.getClass();
                return AbstractC1503a.a(c1514l, j, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object deleteTranslationByIdInternal(long j, Continuation continuation) {
        return androidx.room.g.c(this.f27943a, new CallableC1508f(j, 0, this), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object deleteTranslationsByFileId(String str, Continuation continuation) {
        return androidx.room.g.c(this.f27943a, new Z5.r(3, this, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getAll(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "SELECT * FROM files ORDER BY created_time DESC");
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final InterfaceC2082i getAllFlow() {
        CallableC1509g callableC1509g = new CallableC1509g(this, androidx.room.A.a(0, "SELECT * FROM files ORDER BY created_time DESC"), 3);
        return androidx.room.g.a(this.f27943a, true, new String[]{"recordings", "transcription", "translation", "files"}, callableC1509g);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final InterfaceC2082i getAllLocalRecordCount() {
        CallableC1509g callableC1509g = new CallableC1509g(this, androidx.room.A.a(0, "\n        SELECT \n            COUNT(DISTINCT r.id) as totalCount\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        WHERE f.file_path IS NOT NULL\n    "), 28);
        return androidx.room.g.a(this.f27943a, false, new String[]{"recordings", "files"}, callableC1509g);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getAllRecordTypesAndFileExist(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "\n        SELECT DISTINCT\n            r.type\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        WHERE file_path IS NOT NULL\n    ");
        return androidx.room.g.d(this.f27943a, false, new CancellationSignal(), new CallableC1512j(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final InterfaceC2082i getAllRecordTypesAndFileExistFlow() {
        CallableC1512j callableC1512j = new CallableC1512j(this, androidx.room.A.a(0, "\n        SELECT DISTINCT\n            r.type\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        WHERE file_path IS NOT NULL\n    "), 0);
        return androidx.room.g.a(this.f27943a, false, new String[]{"recordings", "files"}, callableC1512j);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getByDeviceId(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE device_id = ? ORDER BY created_time DESC");
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 1, j), new CallableC1509g(this, a2, 7), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getById(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE id = ?");
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.e(a2, 1, str), new CallableC1509g(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getByName(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE name = ?");
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.e(a2, 1, str), new CallableC1509g(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getByTimeRange(long j, long j2, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(2, "\n        SELECT * FROM files \n        WHERE created_time BETWEEN ? AND ?\n        ORDER BY created_time DESC\n    ");
        a2.L(1, j);
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 2, j2), new CallableC1509g(this, a2, 14), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getByType(p281x9.q qVar, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE type = ? ORDER BY created_time DESC");
        Integer num = qVar != null ? 1 : null;
        if (num == null) {
            a2.W(1);
        } else {
            a2.L(1, num.intValue());
        }
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getByTypesAndDevices(List list, List list2, int i3, int i10, List list3, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("\n        SELECT DISTINCT f.* FROM files f\n        INNER JOIN recordings r ON f.id = r.file_id\n        WHERE f.sub_type IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(")");
        sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sbW.append("        AND f.device_id IN (");
        int size2 = list2.size();
        com.bumptech.glide.d.e(sbW, size2);
        sbW.append(")");
        sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sbW.append("        AND f.sub_type IS NOT NULL");
        D0.c.C(sbW, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "        AND f.device_id IS NOT NULL", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "        AND f.file_path IS NOT NULL");
        sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sbW.append("        AND f.status NOT IN (");
        int size3 = list3.size();
        com.bumptech.glide.d.e(sbW, size3);
        D0.c.C(sbW, ")", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "        AND r.id != 0", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        D0.c.C(sbW, "        ORDER BY f.created_time DESC", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "        LIMIT ", "?");
        String strK = androidx.media3.common.d.k(sbW, " OFFSET ", "?", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "    ");
        int iA = D0.c.a(size, 2, size2, size3);
        androidx.room.A a2 = androidx.room.A.a(iA, strK);
        Iterator it = list.iterator();
        int i11 = 1;
        while (it.hasNext()) {
            p281x9.A a10 = (p281x9.A) it.next();
            Integer numValueOf = a10 != null ? Integer.valueOf(a10.getValue()) : null;
            if (numValueOf == null) {
                a2.W(i11);
            } else {
                a2.L(i11, numValueOf.intValue());
            }
            i11++;
        }
        int i12 = size + 1;
        Iterator it2 = list2.iterator();
        int i13 = i12;
        while (it2.hasNext()) {
            a2.H(i13, (String) it2.next());
            i13++;
        }
        int i14 = i12 + size2;
        Iterator it3 = list3.iterator();
        int i15 = i14;
        while (it3.hasNext()) {
            a2.L(i15, ((Integer) it3.next()).intValue());
            i15++;
        }
        a2.L(i14 + size3, i10);
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, iA, i3), new CallableC1509g(this, a2, 5), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final FilesEntity getFileById(String str) throws IOException {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE id = ?");
        a2.H(1, str);
        DataManagerDB_Impl dataManagerDB_Impl = this.f27943a;
        dataManagerDB_Impl.assertNotSuspendingTransaction();
        Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, "name");
            int iL3 = p000a.a.L(cursorO, "type");
            int iL4 = p000a.a.L(cursorO, "sub_type");
            int iL5 = p000a.a.L(cursorO, "file_path");
            int iL6 = p000a.a.L(cursorO, "file_size");
            int iL7 = p000a.a.L(cursorO, "device_id");
            int iL8 = p000a.a.L(cursorO, "origin_id");
            int iL9 = p000a.a.L(cursorO, "created_time");
            int iL10 = p000a.a.L(cursorO, "status");
            int iL11 = p000a.a.L(cursorO, "extra");
            FilesEntity filesEntity = null;
            Object obj = null;
            p281x9.b bVar = null;
            if (cursorO.moveToFirst()) {
                String string = cursorO.getString(iL);
                String string2 = cursorO.getString(iL2);
                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                if (pVarU == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                }
                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                if (aV == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                }
                String string3 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                long j = cursorO.getLong(iL6);
                long j2 = cursorO.getLong(iL7);
                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                long j3 = cursorO.getLong(iL9);
                p281x9.o oVarT = G2.a.T(cursorO.isNull(iL10) ? null : Integer.valueOf(cursorO.getInt(iL10)));
                String string4 = cursorO.isNull(iL11) ? null : cursorO.getString(iL11);
                if (string4 != null) {
                    C2185a c2185a = C2185a.c;
                    for (Object obj2 : kotlin.collections.t.b0(c2185a, C2185a.f38431b)) {
                        if (((p281x9.b) obj2).f38432a.equals(string4)) {
                            obj = obj2;
                            break;
                        }
                    }
                    bVar = (p281x9.b) obj;
                    if (bVar == null) {
                        bVar = c2185a;
                    }
                }
                filesEntity = new FilesEntity(string, string2, pVarU, aV, string3, j, j2, lValueOf, j3, oVarT, bVar);
            }
            cursorO.close();
            a2.c();
            return filesEntity;
        } catch (Throwable th) {
            cursorO.close();
            a2.c();
            throw th;
        }
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getRecentFiles(int i3, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files ORDER BY created_time DESC LIMIT ?");
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 1, i3), new CallableC1509g(this, a2, 13), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getRecordingDetail(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "\n        SELECT \n            r.id,\n            f.name,\n            r.type as appType,\n            r.name_index as nameIndex,\n            r.start_time as startTime,\n            r.duration,\n            t.text,\n            t.text_list as originTextList,\n            t.summary,\n            f.file_path as filePath,\n            f.file_size as fileSize,\n            t.input_language as inputLanguage,\n            t.output_language as outputLanguage\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        LEFT JOIN transcription t ON f.id = t.file_id AND t.id = (\n            SELECT id FROM transcription WHERE file_id = f.id ORDER BY id DESC LIMIT 1\n        )\n        WHERE r.id = ?\n    ");
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 1, j), new CallableC1509g(this, a2, 16), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final RecordingsEntity getRecordingEntityByUUID(String str) throws IOException {
        p281x9.w wVar;
        Object next;
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM recordings WHERE uuid = ?");
        a2.H(1, str);
        DataManagerDB_Impl dataManagerDB_Impl = this.f27943a;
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

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getRecordingStatsByTypeList(List list, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("\n        SELECT \n            COUNT(DISTINCT r.id) as totalCount,\n            COALESCE(SUM(f.file_size), 0) as totalSize\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        WHERE r.type IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(")");
        sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sbW.append("    ");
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
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 18), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getTranscriptionByFileId(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM transcription WHERE file_id = ? ORDER BY id DESC LIMIT 1");
        return androidx.room.g.d(this.f27943a, false, AbstractC1141j.e(a2, 1, str), new CallableC1509g(this, a2, 27), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final TranscriptionEntity getTranscriptionByRecordId(long j) throws Throwable {
        androidx.room.A a2;
        androidx.room.A a10 = androidx.room.A.a(1, "SELECT * FROM transcription WHERE recording_id = ?");
        a10.L(1, j);
        DataManagerDB_Impl dataManagerDB_Impl = this.f27943a;
        dataManagerDB_Impl.assertNotSuspendingTransaction();
        Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, "file_id");
            int iL3 = p000a.a.L(cursorO, "recording_id");
            int iL4 = p000a.a.L(cursorO, com.quick.qt.analytics.pro.j.f24301Q);
            int iL5 = p000a.a.L(cursorO, "text");
            int iL6 = p000a.a.L(cursorO, "text_list");
            int iL7 = p000a.a.L(cursorO, "summary");
            int iL8 = p000a.a.L(cursorO, "mind_map");
            int iL9 = p000a.a.L(cursorO, "model_code");
            int iL10 = p000a.a.L(cursorO, "model_name");
            int iL11 = p000a.a.L(cursorO, "use_key_point_content_summary");
            int iL12 = p000a.a.L(cursorO, "input_language");
            int iL13 = p000a.a.L(cursorO, "output_language");
            a2 = a10;
            try {
                int iL14 = p000a.a.L(cursorO, "extra");
                int iL15 = p000a.a.L(cursorO, "updateTime");
                int iL16 = p000a.a.L(cursorO, "summary_updateTime");
                int iL17 = p000a.a.L(cursorO, "cur_is_show_spk");
                int iL18 = p000a.a.L(cursorO, "create_time");
                TranscriptionEntity transcriptionEntity = null;
                Object obj = null;
                p281x9.b bVar = null;
                if (cursorO.moveToFirst()) {
                    long j2 = cursorO.getLong(iL);
                    String string = cursorO.getString(iL2);
                    long j3 = cursorO.getLong(iL3);
                    String string2 = cursorO.getString(iL4);
                    String string3 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                    String string4 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                    String string5 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                    String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                    String string7 = cursorO.isNull(iL9) ? null : cursorO.getString(iL9);
                    String string8 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                    int i3 = cursorO.getInt(iL11);
                    String string9 = cursorO.isNull(iL12) ? null : cursorO.getString(iL12);
                    String string10 = cursorO.isNull(iL13) ? null : cursorO.getString(iL13);
                    String string11 = cursorO.isNull(iL14) ? null : cursorO.getString(iL14);
                    if (string11 != null) {
                        C2185a c2185a = C2185a.c;
                        for (Object obj2 : kotlin.collections.t.b0(c2185a, C2185a.f38431b)) {
                            if (((p281x9.b) obj2).f38432a.equals(string11)) {
                                obj = obj2;
                                break;
                            }
                        }
                        bVar = (p281x9.b) obj;
                        if (bVar == null) {
                            bVar = c2185a;
                        }
                    }
                    transcriptionEntity = new TranscriptionEntity(j2, string, j3, string2, string3, string4, string5, string6, string7, string8, i3, string9, string10, bVar, cursorO.getLong(iL15), cursorO.getLong(iL16), cursorO.getInt(iL17) != 0, cursorO.getLong(iL18));
                }
                cursorO.close();
                a2.c();
                return transcriptionEntity;
            } catch (Throwable th) {
                th = th;
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            a2 = a10;
        }
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getTranslationByIdInternal(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM translation WHERE id = ?");
        return androidx.room.g.d(this.f27943a, false, AbstractC1141j.d(a2, 1, j), new CallableC1509g(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getTranslationDetail(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "\n        SELECT \n            tl.id,\n            f.name,\n            tl.language,\n            tl.text,\n            tl.text_list as textList,\n            f.file_path as filePath,\n            f.file_size as fileSize,\n            tl.transcription_id as transcriptionId\n        FROM translation tl\n        LEFT JOIN files f ON tl.file_id = f.id\n        WHERE tl.id = ?\n    ");
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 1, j), new CallableC1509g(this, a2, 19), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getWithAssociatedData(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "\n        SELECT DISTINCT f.* FROM files f\n        LEFT JOIN recordings r ON f.id = r.file_id\n        LEFT JOIN transcription t ON f.id = t.file_id\n        LEFT JOIN translation tl ON f.id = tl.file_id\n        WHERE r.id IS NOT NULL OR t.id IS NOT NULL OR tl.id IS NOT NULL\n        ORDER BY f.created_time DESC\n    ");
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 11), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getWithRecordings(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "\n        SELECT DISTINCT f.* FROM files f\n        INNER JOIN recordings r ON f.id = r.file_id\n        ORDER BY f.created_time DESC\n    ");
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 8), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getWithTranscriptions(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "\n        SELECT DISTINCT f.* FROM files f\n        INNER JOIN transcription t ON f.id = t.file_id\n        ORDER BY f.created_time DESC\n    ");
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 9), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object getWithTranslations(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "\n        SELECT DISTINCT f.* FROM files f\n        INNER JOIN translation tl ON f.id = tl.file_id\n        ORDER BY f.created_time DESC\n    ");
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 10), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object insertRNTranslation(String str, String str2, String str3, Continuation continuation) {
        return androidx.room.g.h(this.f27943a, new C1505c(this, str, str2, str3, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object insertTranslationInternal(TranslationEntity translationEntity, Continuation continuation) {
        return androidx.room.g.c(this.f27943a, new Z5.r(4, this, translationEntity), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object internalInsertRNTranslation(String str, String str2, String str3, Continuation continuation) {
        return androidx.room.g.h(this.f27943a, new C1505c(this, str, str2, str3, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryByTextList(String str, int i3, int i10, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(5, "\n        SELECT DISTINCT f.* FROM files f\n        LEFT JOIN transcription t ON f.id = t.file_id\n        LEFT JOIN translation tl ON f.id = tl.file_id\n        WHERE \n            (t.text_list LIKE '%' || ? || '%')\n            OR (tl.text_list LIKE '%' || ? || '%')\n            OR (t.summary LIKE '%' || ? || '%')\n        ORDER BY f.created_time DESC\n        LIMIT ? OFFSET ?\n    ");
        a2.H(1, str);
        a2.H(2, str);
        a2.H(3, str);
        a2.L(4, i3);
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 5, i10), new CallableC1509g(this, a2, 22), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryRNAudioRecord(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "\n        SELECT \n            r.uuid as recordId,\n            r.provider_file_id as providerFileId,\n            r.ai_type as aiType,\n            f.name,\n            r.type as type,\n            r.name_index as nameIndex,\n            r.start_time as clientAudioRecordCreateTime,\n            r.duration as fileDuration,\n            f.file_path as filePath,\n            f.file_size as fileSize,\n            f.device_id as deviceId,\n            t.text_list as textList,\n            t.summary as summary,\n            t.input_language as inputLanguage,\n            t.output_language as outputLanguage,\n            t.create_time as createTime\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        LEFT JOIN transcription t ON f.id = t.file_id AND t.id = (\n            SELECT id FROM transcription WHERE file_id = f.id ORDER BY id DESC LIMIT 1\n        )\n        WHERE r.uuid = ?\n        LIMIT 1\n    ");
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.e(a2, 1, str), new CallableC1509g(this, a2, 25), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryRNAudioRecordCount(p281x9.w wVar, String str, List list, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("\n        SELECT COUNT(DISTINCT r.id)\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        LEFT JOIN transcription t ON f.id = t.file_id AND t.id = (\n            SELECT id FROM transcription WHERE file_id = f.id ORDER BY id DESC LIMIT 1\n        )\n        WHERE \n            ((? IS NULL) OR (r.type = ?))\n            AND ((? IS NULL) OR (f.name LIKE '%' || ? || '%') OR (t.text LIKE '%' || ? || '%'))\n            AND f.status IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(")");
        sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sbW.append("    ");
        androidx.room.A a2 = androidx.room.A.a(size + 5, sbW.toString());
        Integer numValueOf = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        Integer numValueOf2 = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf2 == null) {
            a2.W(2);
        } else {
            a2.L(2, numValueOf2.intValue());
        }
        if (str == null) {
            a2.W(3);
        } else {
            a2.H(3, str);
        }
        if (str == null) {
            a2.W(4);
        } else {
            a2.H(4, str);
        }
        if (str == null) {
            a2.W(5);
        } else {
            a2.H(5, str);
        }
        Iterator it = list.iterator();
        int i3 = 6;
        while (it.hasNext()) {
            a2.L(i3, ((Integer) it.next()).intValue());
            i3++;
        }
        return androidx.room.g.d(this.f27943a, false, new CancellationSignal(), new CallableC1509g(this, a2, 24), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryRNAudioRecordList(final p281x9.w wVar, final String str, final int i3, final int i10, Continuation continuation) {
        return androidx.room.g.h(this.f27943a, new Function1() { // from class: com.ugreen.db.room.base.dao.datamanager.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1514l c1514l = this.f27930a;
                c1514l.getClass();
                return AbstractC1503a.l(c1514l, wVar, str, i3, i10, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryRNAudioRecordListInternal(p281x9.w wVar, String str, int i3, int i10, List list, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("\n        SELECT \n            r.uuid as recordId,\n            r.provider_file_id as providerFileId,\n            r.ai_type as aiType,\n            f.name,\n            r.type as type,\n            r.name_index as nameIndex,\n            r.start_time as clientAudioRecordCreateTime,\n            r.duration as fileDuration,\n            f.file_path as filePath,\n            f.file_size as fileSize,\n            f.device_id as deviceId,\n            t.text_list as textList,\n            t.summary as summary,\n            t.input_language as inputLanguage,\n            t.output_language as outputLanguage,\n            t.create_time as createTime\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        LEFT JOIN transcription t ON f.id = t.file_id AND t.id = (\n            SELECT id FROM transcription WHERE file_id = f.id ORDER BY id DESC LIMIT 1\n        )\n        WHERE \n            ((? IS NULL) OR (r.type = ?))\n            AND ((? IS NULL) OR (f.name LIKE '%' || ? || '%') OR (t.text LIKE '%' || ? || '%'))\n            AND f.status  IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(")");
        sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sbW.append("        ORDER BY r.start_time DESC");
        D0.c.C(sbW, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "        LIMIT ", "?", " OFFSET ");
        int i11 = size + 7;
        androidx.room.A a2 = androidx.room.A.a(i11, androidx.compose.foundation.text.o.u(sbW, "?", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "    "));
        Integer numValueOf = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        Integer numValueOf2 = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf2 == null) {
            a2.W(2);
        } else {
            a2.L(2, numValueOf2.intValue());
        }
        if (str == null) {
            a2.W(3);
        } else {
            a2.H(3, str);
        }
        if (str == null) {
            a2.W(4);
        } else {
            a2.H(4, str);
        }
        if (str == null) {
            a2.W(5);
        } else {
            a2.H(5, str);
        }
        Iterator it = list.iterator();
        int i12 = 6;
        while (it.hasNext()) {
            a2.L(i12, ((Integer) it.next()).intValue());
            i12++;
        }
        a2.L(size + 6, i3);
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, i11, i10), new CallableC1509g(this, a2, 23), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryRecordingList(p281x9.w wVar, String str, int i3, int i10, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(7, "\n        SELECT \n            r.id,\n            f.name,\n            r.type as appType,\n            r.name_index as nameIndex,\n            r.start_time as startTime,\n            r.duration,\n            t.text,\n            t.text_list as originTextList,\n            t.summary,\n            f.file_path as filePath,\n            f.file_size as fileSize,\n            t.input_language as inputLanguage,\n            t.output_language as outputLanguage\n        FROM recordings r\n        LEFT JOIN files f ON r.file_id = f.id\n        LEFT JOIN transcription t ON f.id = t.file_id AND t.id = (\n            SELECT id FROM transcription WHERE file_id = f.id ORDER BY id DESC LIMIT 1\n        )\n        WHERE \n            ((? IS NULL) OR (r.type = ?))\n            AND ((? IS NULL) OR (f.name LIKE '%' || ? || '%') OR (t.text LIKE '%' || ? || '%'))\n        ORDER BY r.start_time DESC\n        LIMIT ? OFFSET ?\n    ");
        Integer numValueOf = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        Integer numValueOf2 = wVar != null ? Integer.valueOf(wVar.f38456a) : null;
        if (numValueOf2 == null) {
            a2.W(2);
        } else {
            a2.L(2, numValueOf2.intValue());
        }
        if (str == null) {
            a2.W(3);
        } else {
            a2.H(3, str);
        }
        if (str == null) {
            a2.W(4);
        } else {
            a2.H(4, str);
        }
        if (str == null) {
            a2.W(5);
        } else {
            a2.H(5, str);
        }
        a2.L(6, i3);
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 7, i10), new CallableC1509g(this, a2, 17), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryTranslationByRecordIdAndLanguage(String str, String str2, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(3, "\n        SELECT \n            tl.uuid as id,\n            r.uuid as recordId,\n            tl.language,\n            tl.text_list as textList,\n            tl.create_time as createTime\n        FROM recordings r\n        INNER JOIN translation tl ON r.file_id = tl.file_id\n        WHERE r.uuid = ?\n        AND (tl.language = ? OR ? IS NULL)\n        ORDER BY tl.update_time DESC \n        LIMIT 1\n        ");
        a2.H(1, str);
        if (str2 == null) {
            a2.W(2);
        } else {
            a2.H(2, str2);
        }
        if (str2 == null) {
            a2.W(3);
        } else {
            a2.H(3, str2);
        }
        return androidx.room.g.d(this.f27943a, false, new CancellationSignal(), new CallableC1509g(this, a2, 26), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryTranslationDetail(String str, String str2, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(4, "\n        SELECT \n            tl.id,\n            f.name,\n            tl.language,\n            tl.text,\n            tl.text_list as textList,\n            f.file_path as filePath,\n            f.file_size as fileSize,\n            tl.transcription_id as transcriptionId\n        FROM translation tl\n        LEFT JOIN files f ON tl.file_id = f.id\n        WHERE \n            ((? IS NULL) OR (tl.file_id = ?))\n            AND ((? IS NULL) OR (tl.language = ?))\n        ORDER BY tl.id DESC\n        LIMIT 1\n    ");
        if (str == null) {
            a2.W(1);
        } else {
            a2.H(1, str);
        }
        if (str == null) {
            a2.W(2);
        } else {
            a2.H(2, str);
        }
        if (str2 == null) {
            a2.W(3);
        } else {
            a2.H(3, str2);
        }
        if (str2 == null) {
            a2.W(4);
        } else {
            a2.H(4, str2);
        }
        return androidx.room.g.d(this.f27943a, true, new CancellationSignal(), new CallableC1509g(this, a2, 21), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object queryTranslationList(String str, String str2, int i3, int i10, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(6, "\n        SELECT \n            tl.id,\n            f.name,\n            tl.language,\n            tl.text,\n            tl.text_list as textList,\n            f.file_path as filePath,\n            f.file_size as fileSize,\n            tl.transcription_id as transcriptionId\n        FROM translation tl\n        LEFT JOIN files f ON tl.file_id = f.id\n        WHERE \n            ((? IS NULL) OR (tl.file_id = ?))\n            AND ((? IS NULL) OR (tl.language = ?))\n        ORDER BY tl.id DESC\n        LIMIT ? OFFSET ?\n    ");
        if (str == null) {
            a2.W(1);
        } else {
            a2.H(1, str);
        }
        if (str == null) {
            a2.W(2);
        } else {
            a2.H(2, str);
        }
        if (str2 == null) {
            a2.W(3);
        } else {
            a2.H(3, str2);
        }
        if (str2 == null) {
            a2.W(4);
        } else {
            a2.H(4, str2);
        }
        a2.L(5, i3);
        return androidx.room.g.d(this.f27943a, true, AbstractC1141j.d(a2, 6, i10), new CallableC1509g(this, a2, 20), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object updateFileInternal(FilesEntity filesEntity, Continuation continuation) {
        return androidx.room.g.c(this.f27943a, new Z5.r(2, this, filesEntity), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object updateFileNameAndSummary(String str, String str2, String str3, Continuation continuation) {
        return androidx.room.g.h(this.f27943a, new C1505c(this, str, str2, str3, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object updateFileStatusInternal(String str, p281x9.o oVar, Continuation continuation) {
        return androidx.room.g.c(this.f27943a, new T5.r(1, this, oVar, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object updateRecordingInternal(RecordingsEntity recordingsEntity, Continuation continuation) {
        return androidx.room.g.c(this.f27943a, new Z5.r(5, this, recordingsEntity), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object updateRecordingWithTranscription(RecordingsEntity recordingsEntity, TranscriptionEntity transcriptionEntity, FilesEntity filesEntity, Continuation continuation) {
        return androidx.room.g.h(this.f27943a, new com.ugreen.aiaudio.core.f(this, recordingsEntity, transcriptionEntity, filesEntity, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.DMDao
    public final Object updateTranscriptionInternal(TranscriptionEntity transcriptionEntity, Continuation continuation) {
        return androidx.room.g.c(this.f27943a, new Z5.r(1, this, transcriptionEntity), continuation);
    }
}
