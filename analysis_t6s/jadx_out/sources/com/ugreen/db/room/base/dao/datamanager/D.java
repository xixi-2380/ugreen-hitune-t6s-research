package com.ugreen.db.room.base.dao.datamanager;

import android.database.Cursor;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import p281x9.C2185a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.A f27818b;
    public final /* synthetic */ E c;

    public /* synthetic */ D(E e10, androidx.room.A a2, int i3) {
        this.f27817a = i3;
        this.c = e10;
        this.f27818b = a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v1, types: [x9.b] */
    private final Object a() throws IOException {
        int i3;
        int i10;
        p281x9.w wVar;
        Integer num;
        Object next;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27819a;
        androidx.room.A a2 = this.f27818b;
        char c = 0;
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
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                Object obj = null;
                Long lValueOf = cursorO.isNull(iL4) ? null : Long.valueOf(cursorO.getLong(iL4));
                Integer numValueOf = cursorO.isNull(iL5) ? null : Integer.valueOf(cursorO.getInt(iL5));
                Integer numValueOf2 = cursorO.isNull(iL6) ? null : Integer.valueOf(cursorO.getInt(iL6));
                char c10 = c;
                if (numValueOf2 != null) {
                    int iIntValue = numValueOf2.intValue();
                    i10 = 2;
                    p281x9.w[] wVarArr = new p281x9.w[5];
                    wVarArr[c10] = p281x9.u.f38454b;
                    wVarArr[1] = p281x9.r.f38451b;
                    wVarArr[2] = p281x9.v.f38455b;
                    wVarArr[3] = p281x9.s.f38452b;
                    wVarArr[4] = p281x9.t.f38453b;
                    Iterator it = kotlin.collections.t.b0(wVarArr).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = iL;
                            next = null;
                            break;
                        }
                        next = it.next();
                        i3 = iL;
                        if (((p281x9.w) next).f38456a == iIntValue) {
                            break;
                        }
                        iL = i3;
                    }
                    wVar = (p281x9.w) next;
                } else {
                    i3 = iL;
                    i10 = 2;
                    wVar = null;
                }
                if (wVar == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.RecordingType', but it was NULL.");
                }
                Integer numValueOf3 = cursorO.isNull(iL7) ? null : Integer.valueOf(cursorO.getInt(iL7));
                p281x9.w wVar2 = wVar;
                long j2 = cursorO.getLong(iL8);
                long j3 = cursorO.getLong(iL9);
                String string3 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string3 == null) {
                    num = numValueOf3;
                } else {
                    C2185a c2185a = C2185a.c;
                    p281x9.b[] bVarArr = new p281x9.b[i10];
                    bVarArr[c10] = c2185a;
                    bVarArr[1] = C2185a.f38431b;
                    Iterator it2 = kotlin.collections.t.b0(bVarArr).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            num = numValueOf3;
                            break;
                        }
                        Object next2 = it2.next();
                        num = numValueOf3;
                        if (((p281x9.b) next2).f38432a.equals(string3)) {
                            obj = next2;
                            break;
                        }
                        numValueOf3 = num;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                arrayList.add(new RecordingsEntity(j, string, string2, lValueOf, numValueOf, wVar2, num, j2, j3, obj));
                c = c10;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v1, types: [x9.b] */
    private final Object b() throws IOException {
        int i3;
        int i10;
        p281x9.w wVar;
        Integer num;
        Object next;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27819a;
        androidx.room.A a2 = this.f27818b;
        char c = 0;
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
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                Object obj = null;
                Long lValueOf = cursorO.isNull(iL4) ? null : Long.valueOf(cursorO.getLong(iL4));
                Integer numValueOf = cursorO.isNull(iL5) ? null : Integer.valueOf(cursorO.getInt(iL5));
                Integer numValueOf2 = cursorO.isNull(iL6) ? null : Integer.valueOf(cursorO.getInt(iL6));
                char c10 = c;
                if (numValueOf2 != null) {
                    int iIntValue = numValueOf2.intValue();
                    i10 = 2;
                    p281x9.w[] wVarArr = new p281x9.w[5];
                    wVarArr[c10] = p281x9.u.f38454b;
                    wVarArr[1] = p281x9.r.f38451b;
                    wVarArr[2] = p281x9.v.f38455b;
                    wVarArr[3] = p281x9.s.f38452b;
                    wVarArr[4] = p281x9.t.f38453b;
                    Iterator it = kotlin.collections.t.b0(wVarArr).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = iL;
                            next = null;
                            break;
                        }
                        next = it.next();
                        i3 = iL;
                        if (((p281x9.w) next).f38456a == iIntValue) {
                            break;
                        }
                        iL = i3;
                    }
                    wVar = (p281x9.w) next;
                } else {
                    i3 = iL;
                    i10 = 2;
                    wVar = null;
                }
                if (wVar == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.RecordingType', but it was NULL.");
                }
                Integer numValueOf3 = cursorO.isNull(iL7) ? null : Integer.valueOf(cursorO.getInt(iL7));
                p281x9.w wVar2 = wVar;
                long j2 = cursorO.getLong(iL8);
                long j3 = cursorO.getLong(iL9);
                String string3 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string3 == null) {
                    num = numValueOf3;
                } else {
                    C2185a c2185a = C2185a.c;
                    p281x9.b[] bVarArr = new p281x9.b[i10];
                    bVarArr[c10] = c2185a;
                    bVarArr[1] = C2185a.f38431b;
                    Iterator it2 = kotlin.collections.t.b0(bVarArr).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            num = numValueOf3;
                            break;
                        }
                        Object next2 = it2.next();
                        num = numValueOf3;
                        if (((p281x9.b) next2).f38432a.equals(string3)) {
                            obj = next2;
                            break;
                        }
                        numValueOf3 = num;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                arrayList.add(new RecordingsEntity(j, string, string2, lValueOf, numValueOf, wVar2, num, j2, j3, obj));
                c = c10;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v1, types: [x9.b] */
    private final Object c() throws IOException {
        int i3;
        int i10;
        p281x9.w wVar;
        Integer num;
        Object next;
        DataManagerDB_Impl dataManagerDB_Impl = this.c.f27819a;
        androidx.room.A a2 = this.f27818b;
        char c = 0;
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
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                Object obj = null;
                Long lValueOf = cursorO.isNull(iL4) ? null : Long.valueOf(cursorO.getLong(iL4));
                Integer numValueOf = cursorO.isNull(iL5) ? null : Integer.valueOf(cursorO.getInt(iL5));
                Integer numValueOf2 = cursorO.isNull(iL6) ? null : Integer.valueOf(cursorO.getInt(iL6));
                char c10 = c;
                if (numValueOf2 != null) {
                    int iIntValue = numValueOf2.intValue();
                    i10 = 2;
                    p281x9.w[] wVarArr = new p281x9.w[5];
                    wVarArr[c10] = p281x9.u.f38454b;
                    wVarArr[1] = p281x9.r.f38451b;
                    wVarArr[2] = p281x9.v.f38455b;
                    wVarArr[3] = p281x9.s.f38452b;
                    wVarArr[4] = p281x9.t.f38453b;
                    Iterator it = kotlin.collections.t.b0(wVarArr).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = iL;
                            next = null;
                            break;
                        }
                        next = it.next();
                        i3 = iL;
                        if (((p281x9.w) next).f38456a == iIntValue) {
                            break;
                        }
                        iL = i3;
                    }
                    wVar = (p281x9.w) next;
                } else {
                    i3 = iL;
                    i10 = 2;
                    wVar = null;
                }
                if (wVar == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.RecordingType', but it was NULL.");
                }
                Integer numValueOf3 = cursorO.isNull(iL7) ? null : Integer.valueOf(cursorO.getInt(iL7));
                p281x9.w wVar2 = wVar;
                long j2 = cursorO.getLong(iL8);
                long j3 = cursorO.getLong(iL9);
                String string3 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string3 == null) {
                    num = numValueOf3;
                } else {
                    C2185a c2185a = C2185a.c;
                    p281x9.b[] bVarArr = new p281x9.b[i10];
                    bVarArr[c10] = c2185a;
                    bVarArr[1] = C2185a.f38431b;
                    Iterator it2 = kotlin.collections.t.b0(bVarArr).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            num = numValueOf3;
                            break;
                        }
                        Object next2 = it2.next();
                        num = numValueOf3;
                        if (((p281x9.b) next2).f38432a.equals(string3)) {
                            obj = next2;
                            break;
                        }
                        numValueOf3 = num;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                arrayList.add(new RecordingsEntity(j, string, string2, lValueOf, numValueOf, wVar2, num, j2, j3, obj));
                c = c10;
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

    /* JADX WARN: Code duplicated, block: B:257:0x05e7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r36v0, types: [x9.b] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 java.lang.Object, still in use, count: 2, list:
          (r2v10 java.lang.Object) from 0x057f: PHI (r2 I:??) = (r2v7 java.lang.Object), (r2v10 java.lang.Object) binds: [B:235:0x057d, B:234:0x057c] A[DONT_GENERATE, DONT_INLINE]
          (r2v10 java.lang.Object) from 0x0576: CHECK_CAST (x9.w) (r2v10 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
        /*
            Method dump skipped, instruction units count: 1566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.datamanager.D.call():java.lang.Object");
    }

    public void finalize() throws Throwable {
        switch (this.f27817a) {
            case 3:
                this.f27818b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
