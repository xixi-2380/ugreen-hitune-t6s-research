package com.ugreen.db.room.base.dao.languagepack;

import android.database.Cursor;
import androidx.room.A;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f28075b;
    public final /* synthetic */ p c;

    public /* synthetic */ o(p pVar, A a2, int i3) {
        this.f28074a = i3;
        this.c = pVar;
        this.f28075b = a2;
    }

    private final Object a() throws Throwable {
        A a2;
        LanguagePackDB_Impl languagePackDB_Impl = this.c.f28076a;
        A a10 = this.f28075b;
        Cursor cursorO = p000a.b.O(languagePackDB_Impl, a10, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, "software_serial_no");
            int iL3 = p000a.a.L(cursorO, "resource_url");
            int iL4 = p000a.a.L(cursorO, "resource_type");
            int iL5 = p000a.a.L(cursorO, "resource_language");
            int iL6 = p000a.a.L(cursorO, "resource_path");
            int iL7 = p000a.a.L(cursorO, "resource_size");
            int iL8 = p000a.a.L(cursorO, "e_tag");
            int iL9 = p000a.a.L(cursorO, "resource_md5");
            int iL10 = p000a.a.L(cursorO, "version_code");
            int iL11 = p000a.a.L(cursorO, "reference_count");
            int iL12 = p000a.a.L(cursorO, "downloaded_size");
            int iL13 = p000a.a.L(cursorO, "state");
            int iL14 = p000a.a.L(cursorO, "resource_files");
            a2 = a10;
            try {
                int iL15 = p000a.a.L(cursorO, "create_time");
                int iL16 = p000a.a.L(cursorO, "update_time");
                int i3 = iL14;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j = cursorO.getLong(iL);
                    String string = cursorO.getString(iL2);
                    String string2 = cursorO.getString(iL3);
                    String string3 = null;
                    p281x9.y yVarJ0 = Q3.l.j0(cursorO.isNull(iL4) ? null : cursorO.getString(iL4));
                    if (yVarJ0 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                    }
                    String string4 = cursorO.getString(iL5);
                    String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                    long j2 = cursorO.getLong(iL7);
                    String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                    String string7 = cursorO.isNull(iL9) ? null : cursorO.getString(iL9);
                    long j3 = cursorO.getLong(iL10);
                    long j9 = cursorO.getLong(iL11);
                    long j10 = cursorO.getLong(iL12);
                    p281x9.l lVarH0 = Q3.l.h0(cursorO.isNull(iL13) ? null : Integer.valueOf(cursorO.getInt(iL13)));
                    if (lVarH0 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                    }
                    int i10 = i3;
                    if (!cursorO.isNull(i10)) {
                        string3 = cursorO.getString(i10);
                    }
                    List listL0 = Q3.l.l0(string3);
                    int i11 = iL;
                    int i12 = iL15;
                    double d10 = cursorO.getDouble(i12);
                    iL15 = i12;
                    int i13 = iL16;
                    iL16 = i13;
                    arrayList.add(new w9.b(j, string, string2, yVarJ0, string4, string5, j2, string6, string7, j3, j9, j10, lVarH0, listL0, d10, cursorO.getDouble(i13)));
                    iL = i11;
                    i3 = i10;
                }
                cursorO.close();
                a2.c();
                return arrayList;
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

    private final Object b() throws Throwable {
        A a2;
        LanguagePackDB_Impl languagePackDB_Impl = this.c.f28076a;
        A a10 = this.f28075b;
        Cursor cursorO = p000a.b.O(languagePackDB_Impl, a10, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, "software_serial_no");
            int iL3 = p000a.a.L(cursorO, "resource_url");
            int iL4 = p000a.a.L(cursorO, "resource_type");
            int iL5 = p000a.a.L(cursorO, "resource_language");
            int iL6 = p000a.a.L(cursorO, "resource_path");
            int iL7 = p000a.a.L(cursorO, "resource_size");
            int iL8 = p000a.a.L(cursorO, "e_tag");
            int iL9 = p000a.a.L(cursorO, "resource_md5");
            int iL10 = p000a.a.L(cursorO, "version_code");
            int iL11 = p000a.a.L(cursorO, "reference_count");
            int iL12 = p000a.a.L(cursorO, "downloaded_size");
            int iL13 = p000a.a.L(cursorO, "state");
            int iL14 = p000a.a.L(cursorO, "resource_files");
            a2 = a10;
            try {
                int iL15 = p000a.a.L(cursorO, "create_time");
                int iL16 = p000a.a.L(cursorO, "update_time");
                int i3 = iL14;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j = cursorO.getLong(iL);
                    String string = cursorO.getString(iL2);
                    String string2 = cursorO.getString(iL3);
                    String string3 = null;
                    p281x9.y yVarJ0 = Q3.l.j0(cursorO.isNull(iL4) ? null : cursorO.getString(iL4));
                    if (yVarJ0 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                    }
                    String string4 = cursorO.getString(iL5);
                    String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                    long j2 = cursorO.getLong(iL7);
                    String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                    String string7 = cursorO.isNull(iL9) ? null : cursorO.getString(iL9);
                    long j3 = cursorO.getLong(iL10);
                    long j9 = cursorO.getLong(iL11);
                    long j10 = cursorO.getLong(iL12);
                    p281x9.l lVarH0 = Q3.l.h0(cursorO.isNull(iL13) ? null : Integer.valueOf(cursorO.getInt(iL13)));
                    if (lVarH0 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                    }
                    int i10 = i3;
                    if (!cursorO.isNull(i10)) {
                        string3 = cursorO.getString(i10);
                    }
                    List listL0 = Q3.l.l0(string3);
                    int i11 = iL;
                    int i12 = iL15;
                    double d10 = cursorO.getDouble(i12);
                    iL15 = i12;
                    int i13 = iL16;
                    iL16 = i13;
                    arrayList.add(new w9.b(j, string, string2, yVarJ0, string4, string5, j2, string6, string7, j3, j9, j10, lVarH0, listL0, d10, cursorO.getDouble(i13)));
                    iL = i11;
                    i3 = i10;
                }
                cursorO.close();
                a2.c();
                return arrayList;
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

    private final Object c() throws Throwable {
        A a2;
        LanguagePackDB_Impl languagePackDB_Impl = this.c.f28076a;
        A a10 = this.f28075b;
        Cursor cursorO = p000a.b.O(languagePackDB_Impl, a10, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, "software_serial_no");
            int iL3 = p000a.a.L(cursorO, "resource_url");
            int iL4 = p000a.a.L(cursorO, "resource_type");
            int iL5 = p000a.a.L(cursorO, "resource_language");
            int iL6 = p000a.a.L(cursorO, "resource_path");
            int iL7 = p000a.a.L(cursorO, "resource_size");
            int iL8 = p000a.a.L(cursorO, "e_tag");
            int iL9 = p000a.a.L(cursorO, "resource_md5");
            int iL10 = p000a.a.L(cursorO, "version_code");
            int iL11 = p000a.a.L(cursorO, "reference_count");
            int iL12 = p000a.a.L(cursorO, "downloaded_size");
            int iL13 = p000a.a.L(cursorO, "state");
            int iL14 = p000a.a.L(cursorO, "resource_files");
            a2 = a10;
            try {
                int iL15 = p000a.a.L(cursorO, "create_time");
                int iL16 = p000a.a.L(cursorO, "update_time");
                int i3 = iL14;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j = cursorO.getLong(iL);
                    String string = cursorO.getString(iL2);
                    String string2 = cursorO.getString(iL3);
                    String string3 = null;
                    p281x9.y yVarJ0 = Q3.l.j0(cursorO.isNull(iL4) ? null : cursorO.getString(iL4));
                    if (yVarJ0 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                    }
                    String string4 = cursorO.getString(iL5);
                    String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                    long j2 = cursorO.getLong(iL7);
                    String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                    String string7 = cursorO.isNull(iL9) ? null : cursorO.getString(iL9);
                    long j3 = cursorO.getLong(iL10);
                    long j9 = cursorO.getLong(iL11);
                    long j10 = cursorO.getLong(iL12);
                    p281x9.l lVarH0 = Q3.l.h0(cursorO.isNull(iL13) ? null : Integer.valueOf(cursorO.getInt(iL13)));
                    if (lVarH0 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                    }
                    int i10 = i3;
                    if (!cursorO.isNull(i10)) {
                        string3 = cursorO.getString(i10);
                    }
                    List listL0 = Q3.l.l0(string3);
                    int i11 = iL;
                    int i12 = iL15;
                    double d10 = cursorO.getDouble(i12);
                    iL15 = i12;
                    int i13 = iL16;
                    iL16 = i13;
                    arrayList.add(new w9.b(j, string, string2, yVarJ0, string4, string5, j2, string6, string7, j3, j9, j10, lVarH0, listL0, d10, cursorO.getDouble(i13)));
                    iL = i11;
                    i3 = i10;
                }
                cursorO.close();
                a2.c();
                return arrayList;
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

    private final Object d() throws IOException {
        Boolean boolValueOf;
        LanguagePackDB_Impl languagePackDB_Impl = this.c.f28076a;
        A a2 = this.f28075b;
        Cursor cursorO = p000a.b.O(languagePackDB_Impl, a2, false);
        try {
            if (cursorO.moveToFirst()) {
                boolValueOf = Boolean.valueOf(cursorO.getInt(0) != 0);
            } else {
                boolValueOf = Boolean.FALSE;
            }
            return boolValueOf;
        } finally {
            cursorO.close();
            a2.c();
        }
    }

    private final Object e() throws IOException {
        Boolean boolValueOf;
        LanguagePackDB_Impl languagePackDB_Impl = this.c.f28076a;
        A a2 = this.f28075b;
        Cursor cursorO = p000a.b.O(languagePackDB_Impl, a2, false);
        try {
            if (cursorO.moveToFirst()) {
                boolValueOf = Boolean.valueOf(cursorO.getInt(0) != 0);
            } else {
                boolValueOf = Boolean.FALSE;
            }
            return boolValueOf;
        } finally {
            cursorO.close();
            a2.c();
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        A a2;
        A a10;
        A a11;
        A a12;
        A a13;
        switch (this.f28074a) {
            case 0:
                LanguagePackDB_Impl languagePackDB_Impl = this.c.f28076a;
                A a14 = this.f28075b;
                Cursor cursorO = p000a.b.O(languagePackDB_Impl, a14, false);
                try {
                    int iL = p000a.a.L(cursorO, "id");
                    int iL2 = p000a.a.L(cursorO, "software_serial_no");
                    int iL3 = p000a.a.L(cursorO, "resource_url");
                    int iL4 = p000a.a.L(cursorO, "resource_type");
                    int iL5 = p000a.a.L(cursorO, "resource_language");
                    int iL6 = p000a.a.L(cursorO, "resource_path");
                    int iL7 = p000a.a.L(cursorO, "resource_size");
                    int iL8 = p000a.a.L(cursorO, "e_tag");
                    int iL9 = p000a.a.L(cursorO, "resource_md5");
                    int iL10 = p000a.a.L(cursorO, "version_code");
                    int iL11 = p000a.a.L(cursorO, "reference_count");
                    int iL12 = p000a.a.L(cursorO, "downloaded_size");
                    int iL13 = p000a.a.L(cursorO, "state");
                    int iL14 = p000a.a.L(cursorO, "resource_files");
                    a2 = a14;
                    try {
                        int iL15 = p000a.a.L(cursorO, "create_time");
                        int iL16 = p000a.a.L(cursorO, "update_time");
                        w9.b bVar = null;
                        String string = null;
                        if (cursorO.moveToFirst()) {
                            long j = cursorO.getLong(iL);
                            String string2 = cursorO.getString(iL2);
                            String string3 = cursorO.getString(iL3);
                            p281x9.y yVarJ0 = Q3.l.j0(cursorO.isNull(iL4) ? null : cursorO.getString(iL4));
                            if (yVarJ0 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                            }
                            String string4 = cursorO.getString(iL5);
                            String string5 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                            long j2 = cursorO.getLong(iL7);
                            String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                            String string7 = cursorO.isNull(iL9) ? null : cursorO.getString(iL9);
                            long j3 = cursorO.getLong(iL10);
                            long j9 = cursorO.getLong(iL11);
                            long j10 = cursorO.getLong(iL12);
                            p281x9.l lVarH0 = Q3.l.h0(cursorO.isNull(iL13) ? null : Integer.valueOf(cursorO.getInt(iL13)));
                            if (lVarH0 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                            }
                            if (!cursorO.isNull(iL14)) {
                                string = cursorO.getString(iL14);
                            }
                            bVar = new w9.b(j, string2, string3, yVarJ0, string4, string5, j2, string6, string7, j3, j9, j10, lVarH0, Q3.l.l0(string), cursorO.getDouble(iL15), cursorO.getDouble(iL16));
                        }
                        cursorO.close();
                        a2.c();
                        return bVar;
                    } catch (Throwable th) {
                        th = th;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    a2 = a14;
                }
                break;
            case 1:
                LanguagePackDB_Impl languagePackDB_Impl2 = this.c.f28076a;
                A a15 = this.f28075b;
                Cursor cursorO2 = p000a.b.O(languagePackDB_Impl2, a15, false);
                try {
                    int iL17 = p000a.a.L(cursorO2, "id");
                    int iL18 = p000a.a.L(cursorO2, "software_serial_no");
                    int iL19 = p000a.a.L(cursorO2, "resource_url");
                    int iL20 = p000a.a.L(cursorO2, "resource_type");
                    int iL21 = p000a.a.L(cursorO2, "resource_language");
                    int iL22 = p000a.a.L(cursorO2, "resource_path");
                    int iL23 = p000a.a.L(cursorO2, "resource_size");
                    int iL24 = p000a.a.L(cursorO2, "e_tag");
                    int iL25 = p000a.a.L(cursorO2, "resource_md5");
                    int iL26 = p000a.a.L(cursorO2, "version_code");
                    int iL27 = p000a.a.L(cursorO2, "reference_count");
                    int iL28 = p000a.a.L(cursorO2, "downloaded_size");
                    int iL29 = p000a.a.L(cursorO2, "state");
                    a10 = a15;
                    try {
                        int iL30 = p000a.a.L(cursorO2, "resource_files");
                        int iL31 = p000a.a.L(cursorO2, "create_time");
                        int iL32 = p000a.a.L(cursorO2, "update_time");
                        w9.b bVar2 = null;
                        String string8 = null;
                        if (cursorO2.moveToFirst()) {
                            long j11 = cursorO2.getLong(iL17);
                            String string9 = cursorO2.getString(iL18);
                            String string10 = cursorO2.getString(iL19);
                            p281x9.y yVarJ1 = Q3.l.j0(cursorO2.isNull(iL20) ? null : cursorO2.getString(iL20));
                            if (yVarJ1 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                            }
                            String string11 = cursorO2.getString(iL21);
                            String string12 = cursorO2.isNull(iL22) ? null : cursorO2.getString(iL22);
                            long j12 = cursorO2.getLong(iL23);
                            String string13 = cursorO2.isNull(iL24) ? null : cursorO2.getString(iL24);
                            String string14 = cursorO2.isNull(iL25) ? null : cursorO2.getString(iL25);
                            long j13 = cursorO2.getLong(iL26);
                            long j14 = cursorO2.getLong(iL27);
                            long j15 = cursorO2.getLong(iL28);
                            p281x9.l lVarH1 = Q3.l.h0(cursorO2.isNull(iL29) ? null : Integer.valueOf(cursorO2.getInt(iL29)));
                            if (lVarH1 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                            }
                            if (!cursorO2.isNull(iL30)) {
                                string8 = cursorO2.getString(iL30);
                            }
                            bVar2 = new w9.b(j11, string9, string10, yVarJ1, string11, string12, j12, string13, string14, j13, j14, j15, lVarH1, Q3.l.l0(string8), cursorO2.getDouble(iL31), cursorO2.getDouble(iL32));
                        }
                        cursorO2.close();
                        a10.c();
                        return bVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        cursorO2.close();
                        a10.c();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    a10 = a15;
                }
                break;
            case 2:
                LanguagePackDB_Impl languagePackDB_Impl3 = this.c.f28076a;
                A a16 = this.f28075b;
                Cursor cursorO3 = p000a.b.O(languagePackDB_Impl3, a16, false);
                try {
                    int iL33 = p000a.a.L(cursorO3, "id");
                    int iL34 = p000a.a.L(cursorO3, "software_serial_no");
                    int iL35 = p000a.a.L(cursorO3, "resource_url");
                    int iL36 = p000a.a.L(cursorO3, "resource_type");
                    int iL37 = p000a.a.L(cursorO3, "resource_language");
                    int iL38 = p000a.a.L(cursorO3, "resource_path");
                    int iL39 = p000a.a.L(cursorO3, "resource_size");
                    int iL40 = p000a.a.L(cursorO3, "e_tag");
                    int iL41 = p000a.a.L(cursorO3, "resource_md5");
                    int iL42 = p000a.a.L(cursorO3, "version_code");
                    int iL43 = p000a.a.L(cursorO3, "reference_count");
                    int iL44 = p000a.a.L(cursorO3, "downloaded_size");
                    int iL45 = p000a.a.L(cursorO3, "state");
                    a11 = a16;
                    try {
                        int iL46 = p000a.a.L(cursorO3, "resource_files");
                        int iL47 = p000a.a.L(cursorO3, "create_time");
                        int iL48 = p000a.a.L(cursorO3, "update_time");
                        int i3 = iL46;
                        ArrayList arrayList = new ArrayList(cursorO3.getCount());
                        while (cursorO3.moveToNext()) {
                            long j16 = cursorO3.getLong(iL33);
                            String string15 = cursorO3.getString(iL34);
                            String string16 = cursorO3.getString(iL35);
                            String string17 = null;
                            p281x9.y yVarJ2 = Q3.l.j0(cursorO3.isNull(iL36) ? null : cursorO3.getString(iL36));
                            if (yVarJ2 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                            }
                            String string18 = cursorO3.getString(iL37);
                            String string19 = cursorO3.isNull(iL38) ? null : cursorO3.getString(iL38);
                            long j17 = cursorO3.getLong(iL39);
                            String string20 = cursorO3.isNull(iL40) ? null : cursorO3.getString(iL40);
                            String string21 = cursorO3.isNull(iL41) ? null : cursorO3.getString(iL41);
                            long j18 = cursorO3.getLong(iL42);
                            long j19 = cursorO3.getLong(iL43);
                            long j20 = cursorO3.getLong(iL44);
                            p281x9.l lVarH2 = Q3.l.h0(cursorO3.isNull(iL45) ? null : Integer.valueOf(cursorO3.getInt(iL45)));
                            if (lVarH2 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                            }
                            int i10 = i3;
                            if (!cursorO3.isNull(i10)) {
                                string17 = cursorO3.getString(i10);
                            }
                            List listL0 = Q3.l.l0(string17);
                            int i11 = iL33;
                            int i12 = iL47;
                            double d10 = cursorO3.getDouble(i12);
                            iL47 = i12;
                            int i13 = iL48;
                            iL48 = i13;
                            arrayList.add(new w9.b(j16, string15, string16, yVarJ2, string18, string19, j17, string20, string21, j18, j19, j20, lVarH2, listL0, d10, cursorO3.getDouble(i13)));
                            iL33 = i11;
                            i3 = i10;
                        }
                        cursorO3.close();
                        a11.c();
                        return arrayList;
                    } catch (Throwable th5) {
                        th = th5;
                        cursorO3.close();
                        a11.c();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    a11 = a16;
                }
                break;
            case 3:
                Cursor cursorO4 = p000a.b.O(this.c.f28076a, this.f28075b, false);
                try {
                    int iL49 = p000a.a.L(cursorO4, "id");
                    int iL50 = p000a.a.L(cursorO4, "software_serial_no");
                    int iL51 = p000a.a.L(cursorO4, "resource_url");
                    int iL52 = p000a.a.L(cursorO4, "resource_type");
                    int iL53 = p000a.a.L(cursorO4, "resource_language");
                    int iL54 = p000a.a.L(cursorO4, "resource_path");
                    int iL55 = p000a.a.L(cursorO4, "resource_size");
                    int iL56 = p000a.a.L(cursorO4, "e_tag");
                    int iL57 = p000a.a.L(cursorO4, "resource_md5");
                    int iL58 = p000a.a.L(cursorO4, "version_code");
                    int iL59 = p000a.a.L(cursorO4, "reference_count");
                    int iL60 = p000a.a.L(cursorO4, "downloaded_size");
                    int iL61 = p000a.a.L(cursorO4, "state");
                    int iL62 = p000a.a.L(cursorO4, "resource_files");
                    int iL63 = p000a.a.L(cursorO4, "create_time");
                    int iL64 = p000a.a.L(cursorO4, "update_time");
                    int i14 = iL62;
                    ArrayList arrayList2 = new ArrayList(cursorO4.getCount());
                    while (cursorO4.moveToNext()) {
                        long j21 = cursorO4.getLong(iL49);
                        String string22 = cursorO4.getString(iL50);
                        String string23 = cursorO4.getString(iL51);
                        String string24 = null;
                        p281x9.y yVarJ3 = Q3.l.j0(cursorO4.isNull(iL52) ? null : cursorO4.getString(iL52));
                        if (yVarJ3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                        }
                        String string25 = cursorO4.getString(iL53);
                        String string26 = cursorO4.isNull(iL54) ? null : cursorO4.getString(iL54);
                        long j22 = cursorO4.getLong(iL55);
                        String string27 = cursorO4.isNull(iL56) ? null : cursorO4.getString(iL56);
                        String string28 = cursorO4.isNull(iL57) ? null : cursorO4.getString(iL57);
                        long j23 = cursorO4.getLong(iL58);
                        long j24 = cursorO4.getLong(iL59);
                        long j25 = cursorO4.getLong(iL60);
                        p281x9.l lVarH3 = Q3.l.h0(cursorO4.isNull(iL61) ? null : Integer.valueOf(cursorO4.getInt(iL61)));
                        if (lVarH3 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                        }
                        int i15 = i14;
                        if (!cursorO4.isNull(i15)) {
                            string24 = cursorO4.getString(i15);
                        }
                        List listL1 = Q3.l.l0(string24);
                        int i16 = iL49;
                        int i17 = iL63;
                        double d11 = cursorO4.getDouble(i17);
                        iL63 = i17;
                        int i18 = iL64;
                        iL64 = i18;
                        arrayList2.add(new w9.b(j21, string22, string23, yVarJ3, string25, string26, j22, string27, string28, j23, j24, j25, lVarH3, listL1, d11, cursorO4.getDouble(i18)));
                        iL49 = i16;
                        i14 = i15;
                    }
                    cursorO4.close();
                    return arrayList2;
                } catch (Throwable th7) {
                    cursorO4.close();
                    throw th7;
                }
            case 4:
                return a();
            case 5:
                return b();
            case 6:
                return c();
            case 7:
                LanguagePackDB_Impl languagePackDB_Impl4 = this.c.f28076a;
                A a17 = this.f28075b;
                Cursor cursorO5 = p000a.b.O(languagePackDB_Impl4, a17, false);
                try {
                    int iL65 = p000a.a.L(cursorO5, "id");
                    int iL66 = p000a.a.L(cursorO5, "software_serial_no");
                    int iL67 = p000a.a.L(cursorO5, "resource_url");
                    int iL68 = p000a.a.L(cursorO5, "resource_type");
                    int iL69 = p000a.a.L(cursorO5, "resource_language");
                    int iL70 = p000a.a.L(cursorO5, "resource_path");
                    int iL71 = p000a.a.L(cursorO5, "resource_size");
                    int iL72 = p000a.a.L(cursorO5, "e_tag");
                    int iL73 = p000a.a.L(cursorO5, "resource_md5");
                    int iL74 = p000a.a.L(cursorO5, "version_code");
                    int iL75 = p000a.a.L(cursorO5, "reference_count");
                    int iL76 = p000a.a.L(cursorO5, "downloaded_size");
                    int iL77 = p000a.a.L(cursorO5, "state");
                    a12 = a17;
                    try {
                        int iL78 = p000a.a.L(cursorO5, "resource_files");
                        int iL79 = p000a.a.L(cursorO5, "create_time");
                        int iL80 = p000a.a.L(cursorO5, "update_time");
                        w9.b bVar3 = null;
                        String string29 = null;
                        if (cursorO5.moveToFirst()) {
                            long j26 = cursorO5.getLong(iL65);
                            String string30 = cursorO5.getString(iL66);
                            String string31 = cursorO5.getString(iL67);
                            p281x9.y yVarJ4 = Q3.l.j0(cursorO5.isNull(iL68) ? null : cursorO5.getString(iL68));
                            if (yVarJ4 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                            }
                            String string32 = cursorO5.getString(iL69);
                            String string33 = cursorO5.isNull(iL70) ? null : cursorO5.getString(iL70);
                            long j27 = cursorO5.getLong(iL71);
                            String string34 = cursorO5.isNull(iL72) ? null : cursorO5.getString(iL72);
                            String string35 = cursorO5.isNull(iL73) ? null : cursorO5.getString(iL73);
                            long j28 = cursorO5.getLong(iL74);
                            long j29 = cursorO5.getLong(iL75);
                            long j30 = cursorO5.getLong(iL76);
                            p281x9.l lVarH4 = Q3.l.h0(cursorO5.isNull(iL77) ? null : Integer.valueOf(cursorO5.getInt(iL77)));
                            if (lVarH4 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                            }
                            if (!cursorO5.isNull(iL78)) {
                                string29 = cursorO5.getString(iL78);
                            }
                            bVar3 = new w9.b(j26, string30, string31, yVarJ4, string32, string33, j27, string34, string35, j28, j29, j30, lVarH4, Q3.l.l0(string29), cursorO5.getDouble(iL79), cursorO5.getDouble(iL80));
                        }
                        cursorO5.close();
                        a12.c();
                        return bVar3;
                    } catch (Throwable th8) {
                        th = th8;
                        cursorO5.close();
                        a12.c();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    a12 = a17;
                }
                break;
            case 8:
                return d();
            case 9:
                return e();
            default:
                LanguagePackDB_Impl languagePackDB_Impl5 = this.c.f28076a;
                A a18 = this.f28075b;
                Cursor cursorO6 = p000a.b.O(languagePackDB_Impl5, a18, false);
                try {
                    int iL81 = p000a.a.L(cursorO6, "id");
                    int iL82 = p000a.a.L(cursorO6, "software_serial_no");
                    int iL83 = p000a.a.L(cursorO6, "resource_url");
                    int iL84 = p000a.a.L(cursorO6, "resource_type");
                    int iL85 = p000a.a.L(cursorO6, "resource_language");
                    int iL86 = p000a.a.L(cursorO6, "resource_path");
                    int iL87 = p000a.a.L(cursorO6, "resource_size");
                    int iL88 = p000a.a.L(cursorO6, "e_tag");
                    int iL89 = p000a.a.L(cursorO6, "resource_md5");
                    int iL90 = p000a.a.L(cursorO6, "version_code");
                    int iL91 = p000a.a.L(cursorO6, "reference_count");
                    int iL92 = p000a.a.L(cursorO6, "downloaded_size");
                    int iL93 = p000a.a.L(cursorO6, "state");
                    a13 = a18;
                    try {
                        int iL94 = p000a.a.L(cursorO6, "resource_files");
                        int iL95 = p000a.a.L(cursorO6, "create_time");
                        int iL96 = p000a.a.L(cursorO6, "update_time");
                        int i19 = iL94;
                        ArrayList arrayList3 = new ArrayList(cursorO6.getCount());
                        while (cursorO6.moveToNext()) {
                            long j31 = cursorO6.getLong(iL81);
                            String string36 = cursorO6.getString(iL82);
                            String string37 = cursorO6.getString(iL83);
                            String string38 = null;
                            p281x9.y yVarJ5 = Q3.l.j0(cursorO6.isNull(iL84) ? null : cursorO6.getString(iL84));
                            if (yVarJ5 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                            }
                            String string39 = cursorO6.getString(iL85);
                            String string40 = cursorO6.isNull(iL86) ? null : cursorO6.getString(iL86);
                            long j32 = cursorO6.getLong(iL87);
                            String string41 = cursorO6.isNull(iL88) ? null : cursorO6.getString(iL88);
                            String string42 = cursorO6.isNull(iL89) ? null : cursorO6.getString(iL89);
                            long j33 = cursorO6.getLong(iL90);
                            long j34 = cursorO6.getLong(iL91);
                            long j35 = cursorO6.getLong(iL92);
                            p281x9.l lVarH5 = Q3.l.h0(cursorO6.isNull(iL93) ? null : Integer.valueOf(cursorO6.getInt(iL93)));
                            if (lVarH5 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                            }
                            int i20 = i19;
                            if (!cursorO6.isNull(i20)) {
                                string38 = cursorO6.getString(i20);
                            }
                            List listL2 = Q3.l.l0(string38);
                            int i21 = iL81;
                            int i22 = iL95;
                            double d12 = cursorO6.getDouble(i22);
                            iL95 = i22;
                            int i23 = iL96;
                            iL96 = i23;
                            arrayList3.add(new w9.b(j31, string36, string37, yVarJ5, string39, string40, j32, string41, string42, j33, j34, j35, lVarH5, listL2, d12, cursorO6.getDouble(i23)));
                            iL81 = i21;
                            i19 = i20;
                        }
                        cursorO6.close();
                        a13.c();
                        return arrayList3;
                    } catch (Throwable th10) {
                        th = th10;
                        cursorO6.close();
                        a13.c();
                        throw th;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    a13 = a18;
                }
                break;
        }
    }

    public void finalize() throws Throwable {
        switch (this.f28074a) {
            case 3:
                this.f28075b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
