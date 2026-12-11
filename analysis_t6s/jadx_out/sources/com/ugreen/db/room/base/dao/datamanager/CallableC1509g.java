package com.ugreen.db.room.base.dao.datamanager;

import android.database.Cursor;
import com.quick.qt.analytics.pro.az;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import p281x9.C2185a;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1509g implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.A f27937b;
    public final /* synthetic */ C1514l c;

    public /* synthetic */ CallableC1509g(C1514l c1514l, androidx.room.A a2, int i3) {
        this.f27936a = i3;
        this.c = c1514l;
        this.f27937b = a2;
    }

    private final Object a() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object b() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r36v0, types: [x9.b] */
    private final Object c() throws Throwable {
        androidx.room.A a2;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i3 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            Object dMFile = null;
                            if (cursorO.moveToFirst()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i3) ? null : Integer.valueOf(cursorO.getInt(i3)));
                                String string7 = cursorO.isNull(iL11) ? null : cursorO.getString(iL11);
                                if (string7 != null) {
                                    C2185a c2185a = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = c2185a;
                                    bVarArr[1] = C2185a.f38431b;
                                    for (Object obj : kotlin.collections.t.b0(bVarArr)) {
                                        if (((p281x9.b) obj).f38432a.equals(string7)) {
                                            dMFile = obj;
                                            break;
                                        }
                                    }
                                    dMFile = (p281x9.b) dMFile;
                                    if (dMFile == null) {
                                        dMFile = c2185a;
                                    }
                                }
                                dMFile = new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, dMFile), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL)));
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return dMFile;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object d() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object e() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object f() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object g() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object h() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object i() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object j() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object k() throws IOException {
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        androidx.room.A a2 = this.f27937b;
        Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(new C1515m(cursorO.getLong(0), cursorO.getInt(1)));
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

    /* JADX WARN: Multi-variable type inference failed */
    private final Object l() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                Object c1524w = null;
                if (cursorO.moveToFirst()) {
                    c1524w = new C1524w(cursorO.getLong(0), cursorO.isNull(1) ? null : cursorO.getString(1), cursorO.getInt(2), cursorO.isNull(3) ? null : Integer.valueOf(cursorO.getInt(3)), cursorO.isNull(4) ? null : Long.valueOf(cursorO.getLong(4)), cursorO.isNull(5) ? null : Long.valueOf(cursorO.getLong(5)), cursorO.isNull(6) ? null : cursorO.getString(6), cursorO.isNull(7) ? null : cursorO.getString(7), cursorO.isNull(8) ? null : cursorO.getString(8), cursorO.isNull(9) ? null : cursorO.getString(9), cursorO.isNull(10) ? null : Long.valueOf(cursorO.getLong(10)), cursorO.isNull(11) ? null : cursorO.getString(11), cursorO.isNull(12) ? null : cursorO.getString(12));
                }
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return c1524w;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    private final Object m() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    arrayList.add(new C1524w(cursorO.getLong(0), cursorO.isNull(1) ? null : cursorO.getString(1), cursorO.getInt(2), cursorO.isNull(3) ? null : Integer.valueOf(cursorO.getInt(3)), cursorO.isNull(4) ? null : Long.valueOf(cursorO.getLong(4)), cursorO.isNull(5) ? null : Long.valueOf(cursorO.getLong(5)), cursorO.isNull(6) ? null : cursorO.getString(6), cursorO.isNull(7) ? null : cursorO.getString(7), cursorO.isNull(8) ? null : cursorO.getString(8), cursorO.isNull(9) ? null : cursorO.getString(9), cursorO.isNull(10) ? null : Long.valueOf(cursorO.getLong(10)), cursorO.isNull(11) ? null : cursorO.getString(11), cursorO.isNull(12) ? null : cursorO.getString(12)));
                }
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    private final Object n() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                C1525x c1525x = cursorO.moveToFirst() ? new C1525x(cursorO.getInt(0), cursorO.getLong(1)) : null;
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return c1525x;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object o() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                Object b0Var = null;
                if (cursorO.moveToFirst()) {
                    b0Var = new b0(cursorO.getLong(0), cursorO.isNull(1) ? null : cursorO.getString(1), cursorO.getString(2), cursorO.isNull(3) ? null : cursorO.getString(3), cursorO.isNull(4) ? null : cursorO.getString(4), cursorO.isNull(5) ? null : cursorO.getString(5), cursorO.isNull(6) ? null : Long.valueOf(cursorO.getLong(6)), cursorO.getLong(7));
                }
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return b0Var;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    private final Object p() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    arrayList.add(new b0(cursorO.getLong(0), cursorO.isNull(1) ? null : cursorO.getString(1), cursorO.getString(2), cursorO.isNull(3) ? null : cursorO.getString(3), cursorO.isNull(4) ? null : cursorO.getString(4), cursorO.isNull(5) ? null : cursorO.getString(5), cursorO.isNull(6) ? null : Long.valueOf(cursorO.getLong(6)), cursorO.getLong(7)));
                }
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object q() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                Object b0Var = null;
                if (cursorO.moveToFirst()) {
                    b0Var = new b0(cursorO.getLong(0), cursorO.isNull(1) ? null : cursorO.getString(1), cursorO.getString(2), cursorO.isNull(3) ? null : cursorO.getString(3), cursorO.isNull(4) ? null : cursorO.getString(4), cursorO.isNull(5) ? null : cursorO.getString(5), cursorO.isNull(6) ? null : Long.valueOf(cursorO.getLong(6)), cursorO.getLong(7));
                }
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return b0Var;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    private final Object r() throws Throwable {
        androidx.room.A a2;
        Object obj;
        p281x9.b bVar;
        androidx.room.A a10 = this.f27937b;
        C1514l c1514l = this.c;
        DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            try {
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a10, true);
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
                    a2 = a10;
                    boolean z10 = false;
                    try {
                        androidx.collection.f fVar = new androidx.collection.f(0);
                        try {
                            androidx.collection.f fVar2 = new androidx.collection.f(0);
                            int i3 = iL11;
                            androidx.collection.f fVar3 = new androidx.collection.f(0);
                            while (cursorO.moveToNext()) {
                                boolean z11 = z10;
                                String string = cursorO.getString(iL);
                                if (!fVar.containsKey(string)) {
                                    fVar.put(string, new ArrayList());
                                }
                                String string2 = cursorO.getString(iL);
                                if (!fVar2.containsKey(string2)) {
                                    fVar2.put(string2, new ArrayList());
                                }
                                String string3 = cursorO.getString(iL);
                                if (!fVar3.containsKey(string3)) {
                                    fVar3.put(string3, new ArrayList());
                                }
                                z10 = z11;
                                iL10 = iL10;
                            }
                            boolean z12 = z10;
                            int i10 = iL10;
                            cursorO.moveToPosition(-1);
                            c1514l.a(fVar);
                            c1514l.b(fVar2);
                            c1514l.c(fVar3);
                            ArrayList arrayList = new ArrayList(cursorO.getCount());
                            while (cursorO.moveToNext()) {
                                String string4 = cursorO.getString(iL);
                                String string5 = cursorO.getString(iL2);
                                p281x9.p pVarU = G2.a.U(cursorO.isNull(iL3) ? null : Integer.valueOf(cursorO.getInt(iL3)));
                                if (pVarU == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                }
                                p281x9.A aV = G2.a.V(cursorO.isNull(iL4) ? null : Integer.valueOf(cursorO.getInt(iL4)));
                                if (aV == null) {
                                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                }
                                String string6 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                                long j = cursorO.getLong(iL6);
                                long j2 = cursorO.getLong(iL7);
                                Long lValueOf = cursorO.isNull(iL8) ? null : Long.valueOf(cursorO.getLong(iL8));
                                long j3 = cursorO.getLong(iL9);
                                int i11 = i10;
                                p281x9.o oVarT = G2.a.T(cursorO.isNull(i11) ? null : Integer.valueOf(cursorO.getInt(i11)));
                                int i12 = i3;
                                String string7 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                                if (string7 == null) {
                                    bVar = null;
                                } else {
                                    p281x9.b bVar2 = C2185a.c;
                                    p281x9.b[] bVarArr = new p281x9.b[2];
                                    bVarArr[z12 ? 1 : 0] = bVar2;
                                    bVarArr[1] = C2185a.f38431b;
                                    Iterator it = kotlin.collections.t.b0(bVarArr).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        if (((p281x9.b) next).f38432a.equals(string7)) {
                                            obj = next;
                                            break;
                                        }
                                        it = it2;
                                    }
                                    p281x9.b bVar3 = (p281x9.b) obj;
                                    if (bVar3 != null) {
                                        bVar2 = bVar3;
                                    }
                                    bVar = bVar2;
                                }
                                arrayList.add(new DMFile(new FilesEntity(string4, string5, pVarU, aV, string6, j, j2, lValueOf, j3, oVarT, bVar), (ArrayList) fVar.get(cursorO.getString(iL)), (ArrayList) fVar2.get(cursorO.getString(iL)), (ArrayList) fVar3.get(cursorO.getString(iL))));
                                fVar = fVar;
                                fVar2 = fVar2;
                                fVar3 = fVar3;
                                i10 = i11;
                                iL2 = iL2;
                                i3 = i12;
                            }
                            dataManagerDB_Impl.setTransactionSuccessful();
                            cursorO.close();
                            a2.c();
                            dataManagerDB_Impl.endTransaction();
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            cursorO.close();
                            a2.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    a2 = a10;
                }
            } catch (Throwable th4) {
                th = th4;
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            dataManagerDB_Impl.endTransaction();
            throw th;
        }
    }

    private final Object s() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    arrayList.add(new C1521t(cursorO.isNull(0) ? null : cursorO.getString(0), cursorO.isNull(1) ? null : Long.valueOf(cursorO.getLong(1)), cursorO.isNull(2) ? null : Integer.valueOf(cursorO.getInt(2)), cursorO.isNull(3) ? null : cursorO.getString(3), cursorO.getInt(4), cursorO.isNull(5) ? null : Integer.valueOf(cursorO.getInt(5)), cursorO.getLong(6), cursorO.getLong(7), cursorO.isNull(8) ? null : cursorO.getString(8), cursorO.isNull(9) ? null : Long.valueOf(cursorO.getLong(9)), cursorO.getLong(10), cursorO.isNull(11) ? null : cursorO.getString(11), cursorO.isNull(12) ? null : cursorO.getString(12), cursorO.isNull(13) ? null : cursorO.getString(13), cursorO.isNull(14) ? null : cursorO.getString(14), cursorO.getLong(15)));
                }
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    private final Object t() throws IOException {
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        androidx.room.A a2 = this.f27937b;
        Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
        try {
            return cursorO.moveToFirst() ? Integer.valueOf(cursorO.getInt(0)) : 0;
        } finally {
            cursorO.close();
            a2.c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object u() {
        androidx.room.A a2 = this.f27937b;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        dataManagerDB_Impl.beginTransaction();
        try {
            Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
            try {
                Object c1521t = null;
                if (cursorO.moveToFirst()) {
                    c1521t = new C1521t(cursorO.isNull(0) ? null : cursorO.getString(0), cursorO.isNull(1) ? null : Long.valueOf(cursorO.getLong(1)), cursorO.isNull(2) ? null : Integer.valueOf(cursorO.getInt(2)), cursorO.isNull(3) ? null : cursorO.getString(3), cursorO.getInt(4), cursorO.isNull(5) ? null : Integer.valueOf(cursorO.getInt(5)), cursorO.getLong(6), cursorO.getLong(7), cursorO.isNull(8) ? null : cursorO.getString(8), cursorO.isNull(9) ? null : Long.valueOf(cursorO.getLong(9)), cursorO.getLong(10), cursorO.isNull(11) ? null : cursorO.getString(11), cursorO.isNull(12) ? null : cursorO.getString(12), cursorO.isNull(13) ? null : cursorO.getString(13), cursorO.isNull(14) ? null : cursorO.getString(14), cursorO.getLong(15));
                }
                dataManagerDB_Impl.setTransactionSuccessful();
                cursorO.close();
                a2.c();
                dataManagerDB_Impl.endTransaction();
                return c1521t;
            } catch (Throwable th) {
                cursorO.close();
                a2.c();
                throw th;
            }
        } catch (Throwable th2) {
            dataManagerDB_Impl.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object v() throws IOException {
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        androidx.room.A a2 = this.f27937b;
        Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
        try {
            Object c1523v = null;
            if (cursorO.moveToFirst()) {
                c1523v = new C1523v(cursorO.getString(0), cursorO.getString(1), cursorO.getString(2), cursorO.isNull(3) ? null : cursorO.getString(3), cursorO.getLong(4));
            }
            return c1523v;
        } finally {
            cursorO.close();
            a2.c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r39v0, types: [x9.b] */
    private final Object w() throws Throwable {
        androidx.room.A a2;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27943a;
        androidx.room.A a10 = this.f27937b;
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
            int iL14 = p000a.a.L(cursorO, "extra");
            a2 = a10;
            try {
                int iL15 = p000a.a.L(cursorO, "updateTime");
                int iL16 = p000a.a.L(cursorO, "summary_updateTime");
                int iL17 = p000a.a.L(cursorO, "cur_is_show_spk");
                int iL18 = p000a.a.L(cursorO, "create_time");
                Object transcriptionEntity = null;
                if (cursorO.moveToFirst()) {
                    long j = cursorO.getLong(iL);
                    String string = cursorO.getString(iL2);
                    long j2 = cursorO.getLong(iL3);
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
                        for (Object obj : kotlin.collections.t.b0(c2185a, C2185a.f38431b)) {
                            if (((p281x9.b) obj).f38432a.equals(string11)) {
                                transcriptionEntity = obj;
                                break;
                            }
                        }
                        transcriptionEntity = (p281x9.b) transcriptionEntity;
                        if (transcriptionEntity == null) {
                            transcriptionEntity = c2185a;
                        }
                    }
                    transcriptionEntity = new TranscriptionEntity(j, string, j2, string2, string3, string4, string5, string6, string7, string8, i3, string9, string10, transcriptionEntity, cursorO.getLong(iL15), cursorO.getLong(iL16), cursorO.getInt(iL17) != 0, cursorO.getLong(iL18));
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

    /* JADX WARN: Code duplicated, block: B:313:0x0655  */
    /* JADX WARN: Code duplicated, block: B:360:0x0777  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [x9.b] */
    /* JADX WARN: Type inference failed for: r40v0, types: [x9.b] */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        androidx.room.A a2;
        androidx.room.A a10;
        Object next;
        p281x9.b bVar;
        Object next2;
        p281x9.b bVar2;
        int i3 = this.f27936a;
        Object translationEntity = null;
        androidx.room.A a11 = this.f27937b;
        C1514l c1514l = this.c;
        switch (i3) {
            case 0:
                Cursor cursorO = p000a.b.O(c1514l.f27943a, a11, false);
                try {
                    int iL = p000a.a.L(cursorO, "id");
                    int iL2 = p000a.a.L(cursorO, "file_id");
                    int iL3 = p000a.a.L(cursorO, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL4 = p000a.a.L(cursorO, "transcription_id");
                    int iL5 = p000a.a.L(cursorO, az.f24034N);
                    int iL6 = p000a.a.L(cursorO, "text");
                    int iL7 = p000a.a.L(cursorO, "text_list");
                    int iL8 = p000a.a.L(cursorO, "extra");
                    int iL9 = p000a.a.L(cursorO, "create_time");
                    int iL10 = p000a.a.L(cursorO, "update_time");
                    if (cursorO.moveToFirst()) {
                        long j = cursorO.getLong(iL);
                        String string = cursorO.getString(iL2);
                        String string2 = cursorO.getString(iL3);
                        long j2 = cursorO.getLong(iL4);
                        String string3 = cursorO.getString(iL5);
                        String string4 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                        String string5 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                        String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                        if (string6 != null) {
                            C2185a c2185a = C2185a.c;
                            for (Object obj : kotlin.collections.t.b0(c2185a, C2185a.f38431b)) {
                                if (((p281x9.b) obj).f38432a.equals(string6)) {
                                    translationEntity = obj;
                                    translationEntity = (p281x9.b) translationEntity;
                                    if (translationEntity == null) {
                                        translationEntity = c2185a;
                                    }
                                }
                            }
                            translationEntity = (p281x9.b) translationEntity;
                            if (translationEntity == null) {
                                translationEntity = c2185a;
                            }
                        }
                        translationEntity = new TranslationEntity(j, string, string2, j2, string3, string4, string5, translationEntity, cursorO.getLong(iL9), cursorO.getLong(iL10));
                    }
                    return translationEntity;
                } finally {
                    cursorO.close();
                    a11.c();
                }
            case 1:
                DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    try {
                        Cursor cursorO2 = p000a.b.O(dataManagerDB_Impl, a11, true);
                        try {
                            int iL11 = p000a.a.L(cursorO2, "id");
                            int iL12 = p000a.a.L(cursorO2, "name");
                            int iL13 = p000a.a.L(cursorO2, "type");
                            int iL14 = p000a.a.L(cursorO2, "sub_type");
                            int iL15 = p000a.a.L(cursorO2, "file_path");
                            int iL16 = p000a.a.L(cursorO2, "file_size");
                            int iL17 = p000a.a.L(cursorO2, "device_id");
                            int iL18 = p000a.a.L(cursorO2, "origin_id");
                            int iL19 = p000a.a.L(cursorO2, "created_time");
                            int iL20 = p000a.a.L(cursorO2, "status");
                            int iL21 = p000a.a.L(cursorO2, "extra");
                            try {
                                androidx.collection.f fVar = new androidx.collection.f(0);
                                a2 = a11;
                                try {
                                    androidx.collection.f fVar2 = new androidx.collection.f(0);
                                    androidx.collection.f fVar3 = new androidx.collection.f(0);
                                    while (cursorO2.moveToNext()) {
                                        String string7 = cursorO2.getString(iL11);
                                        if (!fVar.containsKey(string7)) {
                                            fVar.put(string7, new ArrayList());
                                        }
                                        String string8 = cursorO2.getString(iL11);
                                        if (!fVar2.containsKey(string8)) {
                                            fVar2.put(string8, new ArrayList());
                                        }
                                        String string9 = cursorO2.getString(iL11);
                                        if (!fVar3.containsKey(string9)) {
                                            fVar3.put(string9, new ArrayList());
                                        }
                                        iL20 = iL20;
                                    }
                                    int i10 = iL20;
                                    cursorO2.moveToPosition(-1);
                                    c1514l.a(fVar);
                                    c1514l.b(fVar2);
                                    c1514l.c(fVar3);
                                    if (cursorO2.moveToFirst()) {
                                        String string10 = cursorO2.getString(iL11);
                                        String string11 = cursorO2.getString(iL12);
                                        p281x9.p pVarU = G2.a.U(cursorO2.isNull(iL13) ? null : Integer.valueOf(cursorO2.getInt(iL13)));
                                        if (pVarU == null) {
                                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                        }
                                        p281x9.A aV = G2.a.V(cursorO2.isNull(iL14) ? null : Integer.valueOf(cursorO2.getInt(iL14)));
                                        if (aV == null) {
                                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                        }
                                        String string12 = cursorO2.isNull(iL15) ? null : cursorO2.getString(iL15);
                                        long j3 = cursorO2.getLong(iL16);
                                        long j9 = cursorO2.getLong(iL17);
                                        Long lValueOf = cursorO2.isNull(iL18) ? null : Long.valueOf(cursorO2.getLong(iL18));
                                        long j10 = cursorO2.getLong(iL19);
                                        p281x9.o oVarT = G2.a.T(cursorO2.isNull(i10) ? null : Integer.valueOf(cursorO2.getInt(i10)));
                                        String string13 = cursorO2.isNull(iL21) ? null : cursorO2.getString(iL21);
                                        if (string13 != null) {
                                            C2185a c2185a2 = C2185a.c;
                                            for (Object obj2 : kotlin.collections.t.b0(c2185a2, C2185a.f38431b)) {
                                                if (((p281x9.b) obj2).f38432a.equals(string13)) {
                                                    translationEntity = obj2;
                                                    translationEntity = (p281x9.b) translationEntity;
                                                    if (translationEntity == null) {
                                                        translationEntity = c2185a2;
                                                    }
                                                }
                                            }
                                            translationEntity = (p281x9.b) translationEntity;
                                            if (translationEntity == null) {
                                                translationEntity = c2185a2;
                                            }
                                        }
                                        translationEntity = new DMFile(new FilesEntity(string10, string11, pVarU, aV, string12, j3, j9, lValueOf, j10, oVarT, translationEntity), (ArrayList) fVar.get(cursorO2.getString(iL11)), (ArrayList) fVar2.get(cursorO2.getString(iL11)), (ArrayList) fVar3.get(cursorO2.getString(iL11)));
                                    }
                                    dataManagerDB_Impl.setTransactionSuccessful();
                                    cursorO2.close();
                                    a2.c();
                                    dataManagerDB_Impl.endTransaction();
                                    return translationEntity;
                                } catch (Throwable th) {
                                    th = th;
                                    cursorO2.close();
                                    a2.c();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                a2 = a11;
                                cursorO2.close();
                                a2.c();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        dataManagerDB_Impl.endTransaction();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    dataManagerDB_Impl.endTransaction();
                    throw th;
                }
                break;
            case 2:
                DataManagerDB_Impl dataManagerDB_Impl2 = c1514l.f27943a;
                dataManagerDB_Impl2.beginTransaction();
                try {
                    try {
                        Cursor cursorO3 = p000a.b.O(dataManagerDB_Impl2, a11, true);
                        try {
                            int iL22 = p000a.a.L(cursorO3, "id");
                            int iL23 = p000a.a.L(cursorO3, "name");
                            int iL24 = p000a.a.L(cursorO3, "type");
                            int iL25 = p000a.a.L(cursorO3, "sub_type");
                            int iL26 = p000a.a.L(cursorO3, "file_path");
                            int iL27 = p000a.a.L(cursorO3, "file_size");
                            int iL28 = p000a.a.L(cursorO3, "device_id");
                            int iL29 = p000a.a.L(cursorO3, "origin_id");
                            int iL30 = p000a.a.L(cursorO3, "created_time");
                            int iL31 = p000a.a.L(cursorO3, "status");
                            int iL32 = p000a.a.L(cursorO3, "extra");
                            try {
                                androidx.collection.f fVar4 = new androidx.collection.f(0);
                                a10 = a11;
                                try {
                                    androidx.collection.f fVar5 = new androidx.collection.f(0);
                                    int i11 = iL32;
                                    androidx.collection.f fVar6 = new androidx.collection.f(0);
                                    while (cursorO3.moveToNext()) {
                                        String string14 = cursorO3.getString(iL22);
                                        if (!fVar4.containsKey(string14)) {
                                            fVar4.put(string14, new ArrayList());
                                        }
                                        String string15 = cursorO3.getString(iL22);
                                        if (!fVar5.containsKey(string15)) {
                                            fVar5.put(string15, new ArrayList());
                                        }
                                        String string16 = cursorO3.getString(iL22);
                                        if (!fVar6.containsKey(string16)) {
                                            fVar6.put(string16, new ArrayList());
                                        }
                                        iL31 = iL31;
                                    }
                                    int i12 = iL31;
                                    cursorO3.moveToPosition(-1);
                                    c1514l.a(fVar4);
                                    c1514l.b(fVar5);
                                    c1514l.c(fVar6);
                                    ArrayList arrayList = new ArrayList(cursorO3.getCount());
                                    while (cursorO3.moveToNext()) {
                                        String string17 = cursorO3.getString(iL22);
                                        String string18 = cursorO3.getString(iL23);
                                        p281x9.p pVarU2 = G2.a.U(cursorO3.isNull(iL24) ? null : Integer.valueOf(cursorO3.getInt(iL24)));
                                        if (pVarU2 == null) {
                                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                        }
                                        p281x9.A aV2 = G2.a.V(cursorO3.isNull(iL25) ? null : Integer.valueOf(cursorO3.getInt(iL25)));
                                        if (aV2 == null) {
                                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                        }
                                        String string19 = cursorO3.isNull(iL26) ? null : cursorO3.getString(iL26);
                                        long j11 = cursorO3.getLong(iL27);
                                        long j12 = cursorO3.getLong(iL28);
                                        Long lValueOf2 = cursorO3.isNull(iL29) ? null : Long.valueOf(cursorO3.getLong(iL29));
                                        long j13 = cursorO3.getLong(iL30);
                                        i12 = i12;
                                        p281x9.o oVarT2 = G2.a.T(cursorO3.isNull(i12) ? null : Integer.valueOf(cursorO3.getInt(i12)));
                                        i11 = i11;
                                        String string20 = cursorO3.isNull(i11) ? null : cursorO3.getString(i11);
                                        if (string20 == null) {
                                            bVar = null;
                                        } else {
                                            p281x9.b bVar3 = C2185a.c;
                                            Iterator it = kotlin.collections.t.b0(bVar3, C2185a.f38431b).iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    next = it.next();
                                                    Iterator it2 = it;
                                                    if (!((p281x9.b) next).f38432a.equals(string20)) {
                                                        it = it2;
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            p281x9.b bVar4 = (p281x9.b) next;
                                            if (bVar4 != null) {
                                                bVar3 = bVar4;
                                            }
                                            bVar = bVar3;
                                        }
                                        androidx.collection.f fVar7 = fVar5;
                                        cursorO3 = cursorO3;
                                        try {
                                            arrayList.add(new DMFile(new FilesEntity(string17, string18, pVarU2, aV2, string19, j11, j12, lValueOf2, j13, oVarT2, bVar), (ArrayList) fVar4.get(cursorO3.getString(iL22)), (ArrayList) fVar5.get(cursorO3.getString(iL22)), (ArrayList) fVar6.get(cursorO3.getString(iL22))));
                                            fVar5 = fVar7;
                                            cursorO3 = cursorO3;
                                            iL30 = iL30;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            cursorO3.close();
                                            a10.c();
                                            throw th;
                                        }
                                        break;
                                    }
                                    Cursor cursor = cursorO3;
                                    dataManagerDB_Impl2.setTransactionSuccessful();
                                    cursor.close();
                                    a10.c();
                                    dataManagerDB_Impl2.endTransaction();
                                    return arrayList;
                                } catch (Throwable th7) {
                                    th = th7;
                                    cursorO3 = cursorO3;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                a10 = a11;
                                cursorO3.close();
                                a10.c();
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        dataManagerDB_Impl2.endTransaction();
                        throw th;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    dataManagerDB_Impl2.endTransaction();
                    throw th;
                }
                break;
            case 3:
                DataManagerDB_Impl dataManagerDB_Impl3 = c1514l.f27943a;
                dataManagerDB_Impl3.beginTransaction();
                try {
                    try {
                        Cursor cursorO4 = p000a.b.O(dataManagerDB_Impl3, a11, true);
                        try {
                            int iL33 = p000a.a.L(cursorO4, "id");
                            int iL34 = p000a.a.L(cursorO4, "name");
                            int iL35 = p000a.a.L(cursorO4, "type");
                            int iL36 = p000a.a.L(cursorO4, "sub_type");
                            int iL37 = p000a.a.L(cursorO4, "file_path");
                            int iL38 = p000a.a.L(cursorO4, "file_size");
                            int iL39 = p000a.a.L(cursorO4, "device_id");
                            int iL40 = p000a.a.L(cursorO4, "origin_id");
                            int iL41 = p000a.a.L(cursorO4, "created_time");
                            int iL42 = p000a.a.L(cursorO4, "status");
                            int iL43 = p000a.a.L(cursorO4, "extra");
                            try {
                                androidx.collection.f fVar8 = new androidx.collection.f(0);
                                androidx.collection.f fVar9 = new androidx.collection.f(0);
                                int i13 = iL43;
                                androidx.collection.f fVar10 = new androidx.collection.f(0);
                                while (cursorO4.moveToNext()) {
                                    String string21 = cursorO4.getString(iL33);
                                    if (!fVar8.containsKey(string21)) {
                                        fVar8.put(string21, new ArrayList());
                                    }
                                    String string22 = cursorO4.getString(iL33);
                                    if (!fVar9.containsKey(string22)) {
                                        fVar9.put(string22, new ArrayList());
                                    }
                                    String string23 = cursorO4.getString(iL33);
                                    if (!fVar10.containsKey(string23)) {
                                        fVar10.put(string23, new ArrayList());
                                    }
                                    iL42 = iL42;
                                }
                                int i14 = iL42;
                                cursorO4.moveToPosition(-1);
                                c1514l.a(fVar8);
                                c1514l.b(fVar9);
                                c1514l.c(fVar10);
                                ArrayList arrayList2 = new ArrayList(cursorO4.getCount());
                                while (cursorO4.moveToNext()) {
                                    String string24 = cursorO4.getString(iL33);
                                    String string25 = cursorO4.getString(iL34);
                                    p281x9.p pVarU3 = G2.a.U(cursorO4.isNull(iL35) ? null : Integer.valueOf(cursorO4.getInt(iL35)));
                                    if (pVarU3 == null) {
                                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.FileType', but it was NULL.");
                                    }
                                    p281x9.A aV3 = G2.a.V(cursorO4.isNull(iL36) ? null : Integer.valueOf(cursorO4.getInt(iL36)));
                                    if (aV3 == null) {
                                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.SubFileType', but it was NULL.");
                                    }
                                    String string26 = cursorO4.isNull(iL37) ? null : cursorO4.getString(iL37);
                                    long j14 = cursorO4.getLong(iL38);
                                    long j15 = cursorO4.getLong(iL39);
                                    Long lValueOf3 = cursorO4.isNull(iL40) ? null : Long.valueOf(cursorO4.getLong(iL40));
                                    long j16 = cursorO4.getLong(iL41);
                                    i14 = i14;
                                    p281x9.o oVarT3 = G2.a.T(cursorO4.isNull(i14) ? null : Integer.valueOf(cursorO4.getInt(i14)));
                                    i13 = i13;
                                    String string27 = cursorO4.isNull(i13) ? null : cursorO4.getString(i13);
                                    if (string27 == null) {
                                        bVar2 = null;
                                    } else {
                                        p281x9.b bVar5 = C2185a.c;
                                        Iterator it3 = kotlin.collections.t.b0(bVar5, C2185a.f38431b).iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                next2 = it3.next();
                                                Iterator it4 = it3;
                                                if (!((p281x9.b) next2).f38432a.equals(string27)) {
                                                    it3 = it4;
                                                }
                                            } else {
                                                next2 = null;
                                            }
                                        }
                                        p281x9.b bVar6 = (p281x9.b) next2;
                                        if (bVar6 != null) {
                                            bVar5 = bVar6;
                                        }
                                        bVar2 = bVar5;
                                    }
                                    arrayList2.add(new DMFile(new FilesEntity(string24, string25, pVarU3, aV3, string26, j14, j15, lValueOf3, j16, oVarT3, bVar2), (ArrayList) fVar8.get(cursorO4.getString(iL33)), (ArrayList) fVar9.get(cursorO4.getString(iL33)), (ArrayList) fVar10.get(cursorO4.getString(iL33))));
                                    fVar9 = fVar9;
                                    iL33 = iL33;
                                    iL41 = iL41;
                                }
                                dataManagerDB_Impl3.setTransactionSuccessful();
                                cursorO4.close();
                                dataManagerDB_Impl3.endTransaction();
                                return arrayList2;
                            } catch (Throwable th12) {
                                th = th12;
                                cursorO4.close();
                                throw th;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        dataManagerDB_Impl3.endTransaction();
                        throw th;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    dataManagerDB_Impl3.endTransaction();
                    throw th;
                }
                break;
            case 4:
                return a();
            case 5:
                return b();
            case 6:
                return c();
            case 7:
                return d();
            case 8:
                return e();
            case 9:
                return f();
            case 10:
                return g();
            case 11:
                return h();
            case 12:
                Cursor cursorO5 = p000a.b.O(c1514l.f27943a, a11, false);
                try {
                    return cursorO5.moveToFirst() ? Integer.valueOf(cursorO5.getInt(0)) : 0;
                } finally {
                    cursorO5.close();
                    a11.c();
                }
            case 13:
                return i();
            case 14:
                return j();
            case 15:
                return k();
            case 16:
                return l();
            case 17:
                return m();
            case 18:
                return n();
            case 19:
                return o();
            case 20:
                return p();
            case 21:
                return q();
            case 22:
                return r();
            case 23:
                return s();
            case 24:
                return t();
            case 25:
                return u();
            case 26:
                return v();
            case 27:
                return w();
            default:
                Cursor cursorO6 = p000a.b.O(c1514l.f27943a, a11, false);
                try {
                    return cursorO6.moveToFirst() ? Integer.valueOf(cursorO6.getInt(0)) : 0;
                } finally {
                    cursorO6.close();
                }
        }
    }

    public void finalize() throws Throwable {
        switch (this.f27936a) {
            case 3:
                this.f27937b.c();
                break;
            case 28:
                this.f27937b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
