package com.ugreen.db.room.base.dao.datamanager;

import android.database.Cursor;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import p281x9.C2185a;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1519q implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.A f27960b;
    public final /* synthetic */ r c;

    public /* synthetic */ CallableC1519q(r rVar, androidx.room.A a2, int i3) {
        this.f27959a = i3;
        this.c = rVar;
        this.f27960b = a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v1, types: [x9.b] */
    private final Object a() throws IOException {
        int i3;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27961a;
        androidx.room.A a2 = this.f27960b;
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
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                String string = cursorO.getString(iL);
                String string2 = cursorO.getString(iL2);
                Object obj = null;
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
                if (string4 == null) {
                    i3 = iL;
                } else {
                    C2185a c2185a = C2185a.c;
                    i3 = iL;
                    Iterator it = kotlin.collections.t.b0(c2185a, C2185a.f38431b).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Iterator it2 = it;
                        if (((p281x9.b) next).f38432a.equals(string4)) {
                            obj = next;
                            break;
                        }
                        it = it2;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                arrayList.add(new FilesEntity(string, string2, pVarU, aV, string3, j, j2, lValueOf, j3, oVarT, obj));
                iL = i3;
            }
            cursorO.close();
            a2.c();
            return arrayList;
        } catch (Throwable th) {
            cursorO.close();
            a2.c();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:254:0x0547  */
    /* JADX WARN: Code duplicated, block: B:307:0x0666  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v0, types: [x9.b] */
    /* JADX WARN: Type inference failed for: r34v1, types: [x9.b] */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        Object next;
        p281x9.b bVar;
        Object next2;
        p281x9.b bVar2;
        Object next3;
        p281x9.b bVar3;
        int i3 = this.f27959a;
        Object filesEntity = null;
        androidx.room.A a2 = this.f27960b;
        r rVar = this.c;
        switch (i3) {
            case 0:
                Cursor cursorO = p000a.b.O(rVar.f27961a, a2, false);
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
                            for (Object obj : kotlin.collections.t.b0(c2185a, C2185a.f38431b)) {
                                if (((p281x9.b) obj).f38432a.equals(string4)) {
                                    filesEntity = obj;
                                    filesEntity = (p281x9.b) filesEntity;
                                    if (filesEntity == null) {
                                        filesEntity = c2185a;
                                    }
                                }
                            }
                            filesEntity = (p281x9.b) filesEntity;
                            if (filesEntity == null) {
                                filesEntity = c2185a;
                            }
                        }
                        filesEntity = new FilesEntity(string, string2, pVarU, aV, string3, j, j2, lValueOf, j3, oVarT, filesEntity);
                    }
                    cursorO.close();
                    a2.c();
                    return filesEntity;
                } catch (Throwable th) {
                    cursorO.close();
                    a2.c();
                    throw th;
                }
            case 1:
                Cursor cursorO2 = p000a.b.O(rVar.f27961a, a2, false);
                try {
                    int iL12 = p000a.a.L(cursorO2, "id");
                    int iL13 = p000a.a.L(cursorO2, "name");
                    int iL14 = p000a.a.L(cursorO2, "type");
                    int iL15 = p000a.a.L(cursorO2, "sub_type");
                    int iL16 = p000a.a.L(cursorO2, "file_path");
                    int iL17 = p000a.a.L(cursorO2, "file_size");
                    int iL18 = p000a.a.L(cursorO2, "device_id");
                    int iL19 = p000a.a.L(cursorO2, "origin_id");
                    int iL20 = p000a.a.L(cursorO2, "created_time");
                    int iL21 = p000a.a.L(cursorO2, "status");
                    int iL22 = p000a.a.L(cursorO2, "extra");
                    if (cursorO2.moveToFirst()) {
                        String string5 = cursorO2.getString(iL12);
                        String string6 = cursorO2.getString(iL13);
                        p281x9.p pVarU2 = G2.a.U(cursorO2.isNull(iL14) ? null : Integer.valueOf(cursorO2.getInt(iL14)));
                        if (pVarU2 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                        }
                        p281x9.A aV2 = G2.a.V(cursorO2.isNull(iL15) ? null : Integer.valueOf(cursorO2.getInt(iL15)));
                        if (aV2 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                        }
                        String string7 = cursorO2.isNull(iL16) ? null : cursorO2.getString(iL16);
                        long j9 = cursorO2.getLong(iL17);
                        long j10 = cursorO2.getLong(iL18);
                        Long lValueOf2 = cursorO2.isNull(iL19) ? null : Long.valueOf(cursorO2.getLong(iL19));
                        long j11 = cursorO2.getLong(iL20);
                        p281x9.o oVarT2 = G2.a.T(cursorO2.isNull(iL21) ? null : Integer.valueOf(cursorO2.getInt(iL21)));
                        String string8 = cursorO2.isNull(iL22) ? null : cursorO2.getString(iL22);
                        if (string8 != null) {
                            C2185a c2185a2 = C2185a.c;
                            for (Object obj2 : kotlin.collections.t.b0(c2185a2, C2185a.f38431b)) {
                                if (((p281x9.b) obj2).f38432a.equals(string8)) {
                                    filesEntity = obj2;
                                    filesEntity = (p281x9.b) filesEntity;
                                    if (filesEntity == null) {
                                        filesEntity = c2185a2;
                                    }
                                }
                            }
                            filesEntity = (p281x9.b) filesEntity;
                            if (filesEntity == null) {
                                filesEntity = c2185a2;
                            }
                        }
                        filesEntity = new FilesEntity(string5, string6, pVarU2, aV2, string7, j9, j10, lValueOf2, j11, oVarT2, filesEntity);
                    }
                    cursorO2.close();
                    a2.c();
                    return filesEntity;
                } catch (Throwable th2) {
                    cursorO2.close();
                    a2.c();
                    throw th2;
                }
            case 2:
                Cursor cursorO3 = p000a.b.O(rVar.f27961a, a2, false);
                try {
                    int iL23 = p000a.a.L(cursorO3, "id");
                    int iL24 = p000a.a.L(cursorO3, "name");
                    int iL25 = p000a.a.L(cursorO3, "type");
                    int iL26 = p000a.a.L(cursorO3, "sub_type");
                    int iL27 = p000a.a.L(cursorO3, "file_path");
                    int iL28 = p000a.a.L(cursorO3, "file_size");
                    int iL29 = p000a.a.L(cursorO3, "device_id");
                    int iL30 = p000a.a.L(cursorO3, "origin_id");
                    int iL31 = p000a.a.L(cursorO3, "created_time");
                    int iL32 = p000a.a.L(cursorO3, "status");
                    int iL33 = p000a.a.L(cursorO3, "extra");
                    ArrayList arrayList = new ArrayList(cursorO3.getCount());
                    while (cursorO3.moveToNext()) {
                        String string9 = cursorO3.getString(iL23);
                        String string10 = cursorO3.getString(iL24);
                        p281x9.p pVarU3 = G2.a.U(cursorO3.isNull(iL25) ? null : Integer.valueOf(cursorO3.getInt(iL25)));
                        if (pVarU3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                        }
                        p281x9.A aV3 = G2.a.V(cursorO3.isNull(iL26) ? null : Integer.valueOf(cursorO3.getInt(iL26)));
                        if (aV3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                        }
                        String string11 = cursorO3.isNull(iL27) ? null : cursorO3.getString(iL27);
                        long j12 = cursorO3.getLong(iL28);
                        long j13 = cursorO3.getLong(iL29);
                        Long lValueOf3 = cursorO3.isNull(iL30) ? null : Long.valueOf(cursorO3.getLong(iL30));
                        long j14 = cursorO3.getLong(iL31);
                        p281x9.o oVarT3 = G2.a.T(cursorO3.isNull(iL32) ? null : Integer.valueOf(cursorO3.getInt(iL32)));
                        String string12 = cursorO3.isNull(iL33) ? null : cursorO3.getString(iL33);
                        if (string12 == null) {
                            bVar = null;
                        } else {
                            p281x9.b bVar4 = C2185a.c;
                            Iterator it = kotlin.collections.t.b0(bVar4, C2185a.f38431b).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    Iterator it2 = it;
                                    if (!((p281x9.b) next).f38432a.equals(string12)) {
                                        it = it2;
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            p281x9.b bVar5 = (p281x9.b) next;
                            if (bVar5 != null) {
                                bVar4 = bVar5;
                            }
                            bVar = bVar4;
                        }
                        arrayList.add(new FilesEntity(string9, string10, pVarU3, aV3, string11, j12, j13, lValueOf3, j14, oVarT3, bVar));
                        iL23 = iL23;
                        iL24 = iL24;
                    }
                    cursorO3.close();
                    return arrayList;
                } catch (Throwable th3) {
                    cursorO3.close();
                    throw th3;
                }
            case 3:
                Cursor cursorO4 = p000a.b.O(rVar.f27961a, a2, false);
                try {
                    int iL34 = p000a.a.L(cursorO4, "id");
                    int iL35 = p000a.a.L(cursorO4, "name");
                    int iL36 = p000a.a.L(cursorO4, "type");
                    int iL37 = p000a.a.L(cursorO4, "sub_type");
                    int iL38 = p000a.a.L(cursorO4, "file_path");
                    int iL39 = p000a.a.L(cursorO4, "file_size");
                    int iL40 = p000a.a.L(cursorO4, "device_id");
                    int iL41 = p000a.a.L(cursorO4, "origin_id");
                    int iL42 = p000a.a.L(cursorO4, "created_time");
                    int iL43 = p000a.a.L(cursorO4, "status");
                    int iL44 = p000a.a.L(cursorO4, "extra");
                    ArrayList arrayList2 = new ArrayList(cursorO4.getCount());
                    while (cursorO4.moveToNext()) {
                        String string13 = cursorO4.getString(iL34);
                        String string14 = cursorO4.getString(iL35);
                        p281x9.p pVarU4 = G2.a.U(cursorO4.isNull(iL36) ? null : Integer.valueOf(cursorO4.getInt(iL36)));
                        if (pVarU4 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                        }
                        p281x9.A aV4 = G2.a.V(cursorO4.isNull(iL37) ? null : Integer.valueOf(cursorO4.getInt(iL37)));
                        if (aV4 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                        }
                        String string15 = cursorO4.isNull(iL38) ? null : cursorO4.getString(iL38);
                        long j15 = cursorO4.getLong(iL39);
                        long j16 = cursorO4.getLong(iL40);
                        Long lValueOf4 = cursorO4.isNull(iL41) ? null : Long.valueOf(cursorO4.getLong(iL41));
                        long j17 = cursorO4.getLong(iL42);
                        p281x9.o oVarT4 = G2.a.T(cursorO4.isNull(iL43) ? null : Integer.valueOf(cursorO4.getInt(iL43)));
                        String string16 = cursorO4.isNull(iL44) ? null : cursorO4.getString(iL44);
                        if (string16 == null) {
                            bVar2 = null;
                        } else {
                            p281x9.b bVar6 = C2185a.c;
                            Iterator it3 = kotlin.collections.t.b0(bVar6, C2185a.f38431b).iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next2 = it3.next();
                                    Iterator it4 = it3;
                                    if (!((p281x9.b) next2).f38432a.equals(string16)) {
                                        it3 = it4;
                                    }
                                } else {
                                    next2 = null;
                                }
                            }
                            p281x9.b bVar7 = (p281x9.b) next2;
                            if (bVar7 != null) {
                                bVar6 = bVar7;
                            }
                            bVar2 = bVar6;
                        }
                        try {
                            arrayList2.add(new FilesEntity(string13, string14, pVarU4, aV4, string15, j15, j16, lValueOf4, j17, oVarT4, bVar2));
                            iL34 = iL34;
                            cursorO4 = cursorO4;
                        } catch (Throwable th4) {
                            th = th4;
                            cursorO4.close();
                            a2.c();
                            throw th;
                        }
                        break;
                    }
                    cursorO4.close();
                    a2.c();
                    return arrayList2;
                } catch (Throwable th5) {
                    th = th5;
                    cursorO4 = cursorO4;
                }
                break;
            case 4:
                Cursor cursorO5 = p000a.b.O(rVar.f27961a, a2, false);
                try {
                    int iL45 = p000a.a.L(cursorO5, "id");
                    int iL46 = p000a.a.L(cursorO5, "name");
                    int iL47 = p000a.a.L(cursorO5, "type");
                    int iL48 = p000a.a.L(cursorO5, "sub_type");
                    int iL49 = p000a.a.L(cursorO5, "file_path");
                    int iL50 = p000a.a.L(cursorO5, "file_size");
                    int iL51 = p000a.a.L(cursorO5, "device_id");
                    int iL52 = p000a.a.L(cursorO5, "origin_id");
                    int iL53 = p000a.a.L(cursorO5, "created_time");
                    int iL54 = p000a.a.L(cursorO5, "status");
                    int iL55 = p000a.a.L(cursorO5, "extra");
                    ArrayList arrayList3 = new ArrayList(cursorO5.getCount());
                    while (cursorO5.moveToNext()) {
                        String string17 = cursorO5.getString(iL45);
                        String string18 = cursorO5.getString(iL46);
                        p281x9.p pVarU5 = G2.a.U(cursorO5.isNull(iL47) ? null : Integer.valueOf(cursorO5.getInt(iL47)));
                        if (pVarU5 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                        }
                        p281x9.A aV5 = G2.a.V(cursorO5.isNull(iL48) ? null : Integer.valueOf(cursorO5.getInt(iL48)));
                        if (aV5 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                        }
                        String string19 = cursorO5.isNull(iL49) ? null : cursorO5.getString(iL49);
                        long j18 = cursorO5.getLong(iL50);
                        long j19 = cursorO5.getLong(iL51);
                        Long lValueOf5 = cursorO5.isNull(iL52) ? null : Long.valueOf(cursorO5.getLong(iL52));
                        long j20 = cursorO5.getLong(iL53);
                        p281x9.o oVarT5 = G2.a.T(cursorO5.isNull(iL54) ? null : Integer.valueOf(cursorO5.getInt(iL54)));
                        String string20 = cursorO5.isNull(iL55) ? null : cursorO5.getString(iL55);
                        if (string20 == null) {
                            bVar3 = null;
                        } else {
                            p281x9.b bVar8 = C2185a.c;
                            Iterator it5 = kotlin.collections.t.b0(bVar8, C2185a.f38431b).iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next3 = it5.next();
                                    Iterator it6 = it5;
                                    if (!((p281x9.b) next3).f38432a.equals(string20)) {
                                        it5 = it6;
                                    }
                                } else {
                                    next3 = null;
                                }
                            }
                            p281x9.b bVar9 = (p281x9.b) next3;
                            if (bVar9 != null) {
                                bVar8 = bVar9;
                            }
                            bVar3 = bVar8;
                        }
                        try {
                            arrayList3.add(new FilesEntity(string17, string18, pVarU5, aV5, string19, j18, j19, lValueOf5, j20, oVarT5, bVar3));
                            iL45 = iL45;
                            cursorO5 = cursorO5;
                        } catch (Throwable th6) {
                            th = th6;
                            cursorO5.close();
                            a2.c();
                            throw th;
                        }
                        break;
                    }
                    cursorO5.close();
                    a2.c();
                    return arrayList3;
                } catch (Throwable th7) {
                    th = th7;
                    cursorO5 = cursorO5;
                }
                break;
            case 5:
                Cursor cursorO6 = p000a.b.O(rVar.f27961a, a2, false);
                try {
                    return cursorO6.moveToFirst() ? Integer.valueOf(cursorO6.getInt(0)) : 0;
                } finally {
                    cursorO6.close();
                    a2.c();
                }
            case 6:
                return a();
            default:
                Cursor cursorO7 = p000a.b.O(rVar.f27961a, a2, false);
                try {
                    if (cursorO7.moveToFirst() && !cursorO7.isNull(0)) {
                        filesEntity = cursorO7.getString(0);
                        break;
                    }
                    return filesEntity;
                } finally {
                    cursorO7.close();
                    a2.c();
                }
        }
    }

    public void finalize() throws Throwable {
        switch (this.f27959a) {
            case 2:
                this.f27960b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
