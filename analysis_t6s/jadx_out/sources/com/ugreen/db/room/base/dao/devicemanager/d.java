package com.ugreen.db.room.base.dao.devicemanager;

import android.database.Cursor;
import androidx.room.A;
import com.quick.qt.analytics.pro.j;
import com.ugreen.db.room.base.db.DeviceManagerDB_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.collections.t;
import p281x9.C2185a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f28018b;
    public final /* synthetic */ e c;

    public /* synthetic */ d(e eVar, A a2, int i3) {
        this.f28017a = i3;
        this.c = eVar;
        this.f28018b = a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v1, types: [x9.b] */
    private final Object a() throws IOException {
        char c;
        int i3;
        DeviceManagerDB_Impl deviceManagerDB_Impl = this.c.f28019a;
        A a2 = this.f28018b;
        char c10 = 0;
        Cursor cursorO = p000a.b.O(deviceManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, j.f24301Q);
            int iL3 = p000a.a.L(cursorO, "userId");
            int iL4 = p000a.a.L(cursorO, "name");
            int iL5 = p000a.a.L(cursorO, "mac");
            int iL6 = p000a.a.L(cursorO, "productSerialNo");
            int iL7 = p000a.a.L(cursorO, "deviceUniqueCode");
            int iL8 = p000a.a.L(cursorO, "status");
            int iL9 = p000a.a.L(cursorO, "type");
            int iL10 = p000a.a.L(cursorO, "extra");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                String string3 = cursorO.getString(iL4);
                Object obj = null;
                String string4 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                String string6 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                p281x9.e eVarB0 = J.c.b0(cursorO.isNull(iL8) ? null : Integer.valueOf(cursorO.getInt(iL8)));
                if (eVarB0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                }
                p281x9.j jVarC0 = J.c.c0(cursorO.isNull(iL9) ? null : Integer.valueOf(cursorO.getInt(iL9)));
                if (jVarC0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                }
                String string7 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string7 == null) {
                    i3 = iL;
                    c = c10;
                } else {
                    C2185a c2185a = C2185a.c;
                    c = c10;
                    p281x9.b[] bVarArr = new p281x9.b[2];
                    bVarArr[c] = c2185a;
                    bVarArr[1] = C2185a.f38431b;
                    Iterator it = t.b0(bVarArr).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = iL;
                            break;
                        }
                        Object next = it.next();
                        i3 = iL;
                        if (((p281x9.b) next).f38432a.equals(string7)) {
                            obj = next;
                            break;
                        }
                        iL = i3;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                arrayList.add(new p264v9.a(j, string, string2, string3, string4, string5, string6, eVarB0, jVarC0, obj));
                c10 = c;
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
    /* JADX WARN: Type inference failed for: r27v1, types: [x9.b] */
    private final Object b() throws IOException {
        char c;
        int i3;
        DeviceManagerDB_Impl deviceManagerDB_Impl = this.c.f28019a;
        A a2 = this.f28018b;
        char c10 = 0;
        Cursor cursorO = p000a.b.O(deviceManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, j.f24301Q);
            int iL3 = p000a.a.L(cursorO, "userId");
            int iL4 = p000a.a.L(cursorO, "name");
            int iL5 = p000a.a.L(cursorO, "mac");
            int iL6 = p000a.a.L(cursorO, "productSerialNo");
            int iL7 = p000a.a.L(cursorO, "deviceUniqueCode");
            int iL8 = p000a.a.L(cursorO, "status");
            int iL9 = p000a.a.L(cursorO, "type");
            int iL10 = p000a.a.L(cursorO, "extra");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                String string3 = cursorO.getString(iL4);
                Object obj = null;
                String string4 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                String string6 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                p281x9.e eVarB0 = J.c.b0(cursorO.isNull(iL8) ? null : Integer.valueOf(cursorO.getInt(iL8)));
                if (eVarB0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                }
                p281x9.j jVarC0 = J.c.c0(cursorO.isNull(iL9) ? null : Integer.valueOf(cursorO.getInt(iL9)));
                if (jVarC0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                }
                String string7 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string7 == null) {
                    i3 = iL;
                    c = c10;
                } else {
                    C2185a c2185a = C2185a.c;
                    c = c10;
                    p281x9.b[] bVarArr = new p281x9.b[2];
                    bVarArr[c] = c2185a;
                    bVarArr[1] = C2185a.f38431b;
                    Iterator it = t.b0(bVarArr).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = iL;
                            break;
                        }
                        Object next = it.next();
                        i3 = iL;
                        if (((p281x9.b) next).f38432a.equals(string7)) {
                            obj = next;
                            break;
                        }
                        iL = i3;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                arrayList.add(new p264v9.a(j, string, string2, string3, string4, string5, string6, eVarB0, jVarC0, obj));
                c10 = c;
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
    /* JADX WARN: Type inference failed for: r27v0, types: [x9.b] */
    private final Object c() throws IOException {
        DeviceManagerDB_Impl deviceManagerDB_Impl = this.c.f28019a;
        A a2 = this.f28018b;
        Cursor cursorO = p000a.b.O(deviceManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, j.f24301Q);
            int iL3 = p000a.a.L(cursorO, "userId");
            int iL4 = p000a.a.L(cursorO, "name");
            int iL5 = p000a.a.L(cursorO, "mac");
            int iL6 = p000a.a.L(cursorO, "productSerialNo");
            int iL7 = p000a.a.L(cursorO, "deviceUniqueCode");
            int iL8 = p000a.a.L(cursorO, "status");
            int iL9 = p000a.a.L(cursorO, "type");
            int iL10 = p000a.a.L(cursorO, "extra");
            Object aVar = null;
            if (cursorO.moveToFirst()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                String string3 = cursorO.getString(iL4);
                String string4 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                String string6 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                p281x9.e eVarB0 = J.c.b0(cursorO.isNull(iL8) ? null : Integer.valueOf(cursorO.getInt(iL8)));
                if (eVarB0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                }
                p281x9.j jVarC0 = J.c.c0(cursorO.isNull(iL9) ? null : Integer.valueOf(cursorO.getInt(iL9)));
                if (jVarC0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                }
                String string7 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string7 != null) {
                    C2185a c2185a = C2185a.c;
                    for (Object obj : t.b0(c2185a, C2185a.f38431b)) {
                        if (((p281x9.b) obj).f38432a.equals(string7)) {
                            aVar = obj;
                            break;
                        }
                    }
                    aVar = (p281x9.b) aVar;
                    if (aVar == null) {
                        aVar = c2185a;
                    }
                }
                aVar = new p264v9.a(j, string, string2, string3, string4, string5, string6, eVarB0, jVarC0, aVar);
            }
            cursorO.close();
            a2.c();
            return aVar;
        } catch (Throwable th) {
            cursorO.close();
            a2.c();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [x9.b] */
    private final Object d() throws IOException {
        DeviceManagerDB_Impl deviceManagerDB_Impl = this.c.f28019a;
        A a2 = this.f28018b;
        Cursor cursorO = p000a.b.O(deviceManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, j.f24301Q);
            int iL3 = p000a.a.L(cursorO, "userId");
            int iL4 = p000a.a.L(cursorO, "name");
            int iL5 = p000a.a.L(cursorO, "mac");
            int iL6 = p000a.a.L(cursorO, "productSerialNo");
            int iL7 = p000a.a.L(cursorO, "deviceUniqueCode");
            int iL8 = p000a.a.L(cursorO, "status");
            int iL9 = p000a.a.L(cursorO, "type");
            int iL10 = p000a.a.L(cursorO, "extra");
            Object aVar = null;
            if (cursorO.moveToFirst()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                String string3 = cursorO.getString(iL4);
                String string4 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                String string6 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                p281x9.e eVarB0 = J.c.b0(cursorO.isNull(iL8) ? null : Integer.valueOf(cursorO.getInt(iL8)));
                if (eVarB0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                }
                p281x9.j jVarC0 = J.c.c0(cursorO.isNull(iL9) ? null : Integer.valueOf(cursorO.getInt(iL9)));
                if (jVarC0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                }
                String string7 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string7 != null) {
                    C2185a c2185a = C2185a.c;
                    for (Object obj : t.b0(c2185a, C2185a.f38431b)) {
                        if (((p281x9.b) obj).f38432a.equals(string7)) {
                            aVar = obj;
                            break;
                        }
                    }
                    aVar = (p281x9.b) aVar;
                    if (aVar == null) {
                        aVar = c2185a;
                    }
                }
                aVar = new p264v9.a(j, string, string2, string3, string4, string5, string6, eVarB0, jVarC0, aVar);
            }
            cursorO.close();
            a2.c();
            return aVar;
        } catch (Throwable th) {
            cursorO.close();
            a2.c();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [x9.b] */
    private final Object e() throws IOException {
        DeviceManagerDB_Impl deviceManagerDB_Impl = this.c.f28019a;
        A a2 = this.f28018b;
        Cursor cursorO = p000a.b.O(deviceManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, j.f24301Q);
            int iL3 = p000a.a.L(cursorO, "userId");
            int iL4 = p000a.a.L(cursorO, "name");
            int iL5 = p000a.a.L(cursorO, "mac");
            int iL6 = p000a.a.L(cursorO, "productSerialNo");
            int iL7 = p000a.a.L(cursorO, "deviceUniqueCode");
            int iL8 = p000a.a.L(cursorO, "status");
            int iL9 = p000a.a.L(cursorO, "type");
            int iL10 = p000a.a.L(cursorO, "extra");
            Object aVar = null;
            if (cursorO.moveToFirst()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                String string3 = cursorO.getString(iL4);
                String string4 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                String string6 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                p281x9.e eVarB0 = J.c.b0(cursorO.isNull(iL8) ? null : Integer.valueOf(cursorO.getInt(iL8)));
                if (eVarB0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                }
                p281x9.j jVarC0 = J.c.c0(cursorO.isNull(iL9) ? null : Integer.valueOf(cursorO.getInt(iL9)));
                if (jVarC0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                }
                String string7 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string7 != null) {
                    C2185a c2185a = C2185a.c;
                    for (Object obj : t.b0(c2185a, C2185a.f38431b)) {
                        if (((p281x9.b) obj).f38432a.equals(string7)) {
                            aVar = obj;
                            break;
                        }
                    }
                    aVar = (p281x9.b) aVar;
                    if (aVar == null) {
                        aVar = c2185a;
                    }
                }
                aVar = new p264v9.a(j, string, string2, string3, string4, string5, string6, eVarB0, jVarC0, aVar);
            }
            cursorO.close();
            a2.c();
            return aVar;
        } catch (Throwable th) {
            cursorO.close();
            a2.c();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v1, types: [x9.b] */
    private final Object f() throws IOException {
        char c;
        int i3;
        DeviceManagerDB_Impl deviceManagerDB_Impl = this.c.f28019a;
        A a2 = this.f28018b;
        char c10 = 0;
        Cursor cursorO = p000a.b.O(deviceManagerDB_Impl, a2, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, j.f24301Q);
            int iL3 = p000a.a.L(cursorO, "userId");
            int iL4 = p000a.a.L(cursorO, "name");
            int iL5 = p000a.a.L(cursorO, "mac");
            int iL6 = p000a.a.L(cursorO, "productSerialNo");
            int iL7 = p000a.a.L(cursorO, "deviceUniqueCode");
            int iL8 = p000a.a.L(cursorO, "status");
            int iL9 = p000a.a.L(cursorO, "type");
            int iL10 = p000a.a.L(cursorO, "extra");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                String string2 = cursorO.getString(iL3);
                String string3 = cursorO.getString(iL4);
                Object obj = null;
                String string4 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                String string6 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                p281x9.e eVarB0 = J.c.b0(cursorO.isNull(iL8) ? null : Integer.valueOf(cursorO.getInt(iL8)));
                if (eVarB0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                }
                p281x9.j jVarC0 = J.c.c0(cursorO.isNull(iL9) ? null : Integer.valueOf(cursorO.getInt(iL9)));
                if (jVarC0 == null) {
                    throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                }
                String string7 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                if (string7 == null) {
                    i3 = iL;
                    c = c10;
                } else {
                    C2185a c2185a = C2185a.c;
                    c = c10;
                    p281x9.b[] bVarArr = new p281x9.b[2];
                    bVarArr[c] = c2185a;
                    bVarArr[1] = C2185a.f38431b;
                    Iterator it = t.b0(bVarArr).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = iL;
                            break;
                        }
                        Object next = it.next();
                        i3 = iL;
                        if (((p281x9.b) next).f38432a.equals(string7)) {
                            obj = next;
                            break;
                        }
                        iL = i3;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                arrayList.add(new p264v9.a(j, string, string2, string3, string4, string5, string6, eVarB0, jVarC0, obj));
                c10 = c;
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

    /* JADX WARN: Code duplicated, block: B:203:0x03df  */
    /* JADX WARN: Code duplicated, block: B:314:0x0612  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [x9.b] */
    /* JADX WARN: Type inference failed for: r30v5, types: [x9.b] */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        Object next;
        p281x9.b bVar;
        Object next2;
        p281x9.b bVar2;
        Object next3;
        p281x9.b bVar3;
        int i3 = this.f28017a;
        Object aVar = null;
        A a2 = this.f28018b;
        e eVar = this.c;
        switch (i3) {
            case 0:
                Cursor cursorO = p000a.b.O(eVar.f28019a, a2, false);
                try {
                    int iL = p000a.a.L(cursorO, "id");
                    int iL2 = p000a.a.L(cursorO, j.f24301Q);
                    int iL3 = p000a.a.L(cursorO, "userId");
                    int iL4 = p000a.a.L(cursorO, "name");
                    int iL5 = p000a.a.L(cursorO, "mac");
                    int iL6 = p000a.a.L(cursorO, "productSerialNo");
                    int iL7 = p000a.a.L(cursorO, "deviceUniqueCode");
                    int iL8 = p000a.a.L(cursorO, "status");
                    int iL9 = p000a.a.L(cursorO, "type");
                    int iL10 = p000a.a.L(cursorO, "extra");
                    if (cursorO.moveToFirst()) {
                        long j = cursorO.getLong(iL);
                        String string = cursorO.getString(iL2);
                        String string2 = cursorO.getString(iL3);
                        String string3 = cursorO.getString(iL4);
                        String string4 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                        String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                        String string6 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                        p281x9.e eVarB0 = J.c.b0(cursorO.isNull(iL8) ? null : Integer.valueOf(cursorO.getInt(iL8)));
                        if (eVarB0 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                        }
                        p281x9.j jVarC0 = J.c.c0(cursorO.isNull(iL9) ? null : Integer.valueOf(cursorO.getInt(iL9)));
                        if (jVarC0 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                        }
                        String string7 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                        if (string7 != null) {
                            C2185a c2185a = C2185a.c;
                            for (Object obj : t.b0(c2185a, C2185a.f38431b)) {
                                if (((p281x9.b) obj).f38432a.equals(string7)) {
                                    aVar = obj;
                                    aVar = (p281x9.b) aVar;
                                    if (aVar == null) {
                                        aVar = c2185a;
                                    }
                                }
                            }
                            aVar = (p281x9.b) aVar;
                            if (aVar == null) {
                                aVar = c2185a;
                            }
                        }
                        aVar = new p264v9.a(j, string, string2, string3, string4, string5, string6, eVarB0, jVarC0, aVar);
                    }
                    cursorO.close();
                    a2.c();
                    return aVar;
                } catch (Throwable th) {
                    cursorO.close();
                    a2.c();
                    throw th;
                }
            case 1:
                Cursor cursorO2 = p000a.b.O(eVar.f28019a, a2, false);
                try {
                    int iL11 = p000a.a.L(cursorO2, "id");
                    int iL12 = p000a.a.L(cursorO2, j.f24301Q);
                    int iL13 = p000a.a.L(cursorO2, "userId");
                    int iL14 = p000a.a.L(cursorO2, "name");
                    int iL15 = p000a.a.L(cursorO2, "mac");
                    int iL16 = p000a.a.L(cursorO2, "productSerialNo");
                    int iL17 = p000a.a.L(cursorO2, "deviceUniqueCode");
                    int iL18 = p000a.a.L(cursorO2, "status");
                    int iL19 = p000a.a.L(cursorO2, "type");
                    int iL20 = p000a.a.L(cursorO2, "extra");
                    ArrayList arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        long j2 = cursorO2.getLong(iL11);
                        String string8 = cursorO2.getString(iL12);
                        String string9 = cursorO2.getString(iL13);
                        String string10 = cursorO2.getString(iL14);
                        String string11 = cursorO2.isNull(iL15) ? null : cursorO2.getString(iL15);
                        String string12 = cursorO2.isNull(iL16) ? null : cursorO2.getString(iL16);
                        String string13 = cursorO2.isNull(iL17) ? null : cursorO2.getString(iL17);
                        p281x9.e eVarB1 = J.c.b0(cursorO2.isNull(iL18) ? null : Integer.valueOf(cursorO2.getInt(iL18)));
                        if (eVarB1 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                        }
                        p281x9.j jVarC1 = J.c.c0(cursorO2.isNull(iL19) ? null : Integer.valueOf(cursorO2.getInt(iL19)));
                        if (jVarC1 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                        }
                        String string14 = cursorO2.isNull(iL20) ? null : cursorO2.getString(iL20);
                        if (string14 == null) {
                            bVar = null;
                        } else {
                            p281x9.b bVar4 = C2185a.c;
                            Iterator it = t.b0(bVar4, C2185a.f38431b).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    Iterator it2 = it;
                                    if (!((p281x9.b) next).f38432a.equals(string14)) {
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
                        arrayList.add(new p264v9.a(j2, string8, string9, string10, string11, string12, string13, eVarB1, jVarC1, bVar));
                        iL11 = iL11;
                        iL12 = iL12;
                    }
                    cursorO2.close();
                    a2.c();
                    return arrayList;
                } catch (Throwable th2) {
                    cursorO2.close();
                    a2.c();
                    throw th2;
                }
            case 2:
                Cursor cursorO3 = p000a.b.O(eVar.f28019a, a2, false);
                try {
                    int iL21 = p000a.a.L(cursorO3, "id");
                    int iL22 = p000a.a.L(cursorO3, j.f24301Q);
                    int iL23 = p000a.a.L(cursorO3, "userId");
                    int iL24 = p000a.a.L(cursorO3, "name");
                    int iL25 = p000a.a.L(cursorO3, "mac");
                    int iL26 = p000a.a.L(cursorO3, "productSerialNo");
                    int iL27 = p000a.a.L(cursorO3, "deviceUniqueCode");
                    int iL28 = p000a.a.L(cursorO3, "status");
                    int iL29 = p000a.a.L(cursorO3, "type");
                    int iL30 = p000a.a.L(cursorO3, "extra");
                    if (cursorO3.moveToFirst()) {
                        long j3 = cursorO3.getLong(iL21);
                        String string15 = cursorO3.getString(iL22);
                        String string16 = cursorO3.getString(iL23);
                        String string17 = cursorO3.getString(iL24);
                        String string18 = cursorO3.isNull(iL25) ? null : cursorO3.getString(iL25);
                        String string19 = cursorO3.isNull(iL26) ? null : cursorO3.getString(iL26);
                        String string20 = cursorO3.isNull(iL27) ? null : cursorO3.getString(iL27);
                        p281x9.e eVarB2 = J.c.b0(cursorO3.isNull(iL28) ? null : Integer.valueOf(cursorO3.getInt(iL28)));
                        if (eVarB2 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                        }
                        p281x9.j jVarC2 = J.c.c0(cursorO3.isNull(iL29) ? null : Integer.valueOf(cursorO3.getInt(iL29)));
                        if (jVarC2 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                        }
                        String string21 = cursorO3.isNull(iL30) ? null : cursorO3.getString(iL30);
                        if (string21 != null) {
                            C2185a c2185a2 = C2185a.c;
                            for (Object obj2 : t.b0(c2185a2, C2185a.f38431b)) {
                                if (((p281x9.b) obj2).f38432a.equals(string21)) {
                                    aVar = obj2;
                                    aVar = (p281x9.b) aVar;
                                    if (aVar == null) {
                                        aVar = c2185a2;
                                    }
                                }
                            }
                            aVar = (p281x9.b) aVar;
                            if (aVar == null) {
                                aVar = c2185a2;
                            }
                        }
                        aVar = new p264v9.a(j3, string15, string16, string17, string18, string19, string20, eVarB2, jVarC2, aVar);
                    }
                    cursorO3.close();
                    a2.c();
                    return aVar;
                } catch (Throwable th3) {
                    cursorO3.close();
                    a2.c();
                    throw th3;
                }
            case 3:
                Cursor cursorO4 = p000a.b.O(eVar.f28019a, a2, false);
                try {
                    int iL31 = p000a.a.L(cursorO4, "id");
                    int iL32 = p000a.a.L(cursorO4, j.f24301Q);
                    int iL33 = p000a.a.L(cursorO4, "userId");
                    int iL34 = p000a.a.L(cursorO4, "name");
                    int iL35 = p000a.a.L(cursorO4, "mac");
                    int iL36 = p000a.a.L(cursorO4, "productSerialNo");
                    int iL37 = p000a.a.L(cursorO4, "deviceUniqueCode");
                    int iL38 = p000a.a.L(cursorO4, "status");
                    int iL39 = p000a.a.L(cursorO4, "type");
                    int iL40 = p000a.a.L(cursorO4, "extra");
                    ArrayList arrayList2 = new ArrayList(cursorO4.getCount());
                    while (cursorO4.moveToNext()) {
                        long j9 = cursorO4.getLong(iL31);
                        String string22 = cursorO4.getString(iL32);
                        String string23 = cursorO4.getString(iL33);
                        String string24 = cursorO4.getString(iL34);
                        String string25 = cursorO4.isNull(iL35) ? null : cursorO4.getString(iL35);
                        String string26 = cursorO4.isNull(iL36) ? null : cursorO4.getString(iL36);
                        String string27 = cursorO4.isNull(iL37) ? null : cursorO4.getString(iL37);
                        p281x9.e eVarB3 = J.c.b0(cursorO4.isNull(iL38) ? null : Integer.valueOf(cursorO4.getInt(iL38)));
                        if (eVarB3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                        }
                        p281x9.j jVarC3 = J.c.c0(cursorO4.isNull(iL39) ? null : Integer.valueOf(cursorO4.getInt(iL39)));
                        if (jVarC3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                        }
                        String string28 = cursorO4.isNull(iL40) ? null : cursorO4.getString(iL40);
                        if (string28 == null) {
                            bVar2 = null;
                        } else {
                            p281x9.b bVar6 = C2185a.c;
                            Iterator it3 = t.b0(bVar6, C2185a.f38431b).iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next2 = it3.next();
                                    Iterator it4 = it3;
                                    if (!((p281x9.b) next2).f38432a.equals(string28)) {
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
                        arrayList2.add(new p264v9.a(j9, string22, string23, string24, string25, string26, string27, eVarB3, jVarC3, bVar2));
                        iL31 = iL31;
                        iL32 = iL32;
                    }
                    cursorO4.close();
                    return arrayList2;
                } catch (Throwable th4) {
                    cursorO4.close();
                    throw th4;
                }
            case 4:
                return a();
            case 5:
                Cursor cursorO5 = p000a.b.O(eVar.f28019a, a2, false);
                try {
                    if (cursorO5.moveToFirst() && !cursorO5.isNull(0)) {
                        aVar = Long.valueOf(cursorO5.getLong(0));
                        break;
                    }
                    return aVar;
                } finally {
                    cursorO5.close();
                    a2.c();
                }
            case 6:
                return b();
            case 7:
                return c();
            case 8:
                return d();
            case 9:
                return e();
            case 10:
                Cursor cursorO6 = p000a.b.O(eVar.f28019a, a2, false);
                try {
                    ArrayList arrayList3 = new ArrayList(cursorO6.getCount());
                    while (cursorO6.moveToNext()) {
                        arrayList3.add(cursorO6.getString(0));
                    }
                    cursorO6.close();
                    a2.c();
                    return arrayList3;
                } catch (Throwable th5) {
                    cursorO6.close();
                    a2.c();
                    throw th5;
                }
            case 11:
                return f();
            default:
                Cursor cursorO7 = p000a.b.O(eVar.f28019a, a2, false);
                try {
                    int iL41 = p000a.a.L(cursorO7, "id");
                    int iL42 = p000a.a.L(cursorO7, j.f24301Q);
                    int iL43 = p000a.a.L(cursorO7, "userId");
                    int iL44 = p000a.a.L(cursorO7, "name");
                    int iL45 = p000a.a.L(cursorO7, "mac");
                    int iL46 = p000a.a.L(cursorO7, "productSerialNo");
                    int iL47 = p000a.a.L(cursorO7, "deviceUniqueCode");
                    int iL48 = p000a.a.L(cursorO7, "status");
                    int iL49 = p000a.a.L(cursorO7, "type");
                    int iL50 = p000a.a.L(cursorO7, "extra");
                    ArrayList arrayList4 = new ArrayList(cursorO7.getCount());
                    while (cursorO7.moveToNext()) {
                        long j10 = cursorO7.getLong(iL41);
                        String string29 = cursorO7.getString(iL42);
                        String string30 = cursorO7.getString(iL43);
                        String string31 = cursorO7.getString(iL44);
                        String string32 = cursorO7.isNull(iL45) ? null : cursorO7.getString(iL45);
                        String string33 = cursorO7.isNull(iL46) ? null : cursorO7.getString(iL46);
                        String string34 = cursorO7.isNull(iL47) ? null : cursorO7.getString(iL47);
                        p281x9.e eVarB4 = J.c.b0(cursorO7.isNull(iL48) ? null : Integer.valueOf(cursorO7.getInt(iL48)));
                        if (eVarB4 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceStatus', but it was NULL.");
                        }
                        p281x9.j jVarC4 = J.c.c0(cursorO7.isNull(iL49) ? null : Integer.valueOf(cursorO7.getInt(iL49)));
                        if (jVarC4 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DeviceType', but it was NULL.");
                        }
                        String string35 = cursorO7.isNull(iL50) ? null : cursorO7.getString(iL50);
                        if (string35 == null) {
                            bVar3 = null;
                        } else {
                            p281x9.b bVar8 = C2185a.c;
                            Iterator it5 = t.b0(bVar8, C2185a.f38431b).iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next3 = it5.next();
                                    Iterator it6 = it5;
                                    if (!((p281x9.b) next3).f38432a.equals(string35)) {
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
                            arrayList4.add(new p264v9.a(j10, string29, string30, string31, string32, string33, string34, eVarB4, jVarC4, bVar3));
                            cursorO7 = cursorO7;
                            iL50 = iL50;
                        } catch (Throwable th6) {
                            th = th6;
                            cursorO7.close();
                            a2.c();
                            throw th;
                        }
                        break;
                    }
                    cursorO7.close();
                    a2.c();
                    return arrayList4;
                } catch (Throwable th7) {
                    th = th7;
                    cursorO7 = cursorO7;
                }
                break;
        }
    }

    public void finalize() throws Throwable {
        switch (this.f28017a) {
            case 3:
                this.f28018b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
