package com.ugreen.db.room.base.dao.languagepack;

import android.database.Cursor;
import androidx.room.A;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f28031b;
    public final /* synthetic */ f c;

    public /* synthetic */ e(f fVar, A a2, int i3) {
        this.f28030a = i3;
        this.c = fVar;
        this.f28031b = a2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        w9.a aVar;
        w9.a aVar2;
        A a2;
        switch (this.f28030a) {
            case 0:
                LanguagePackDB_Impl languagePackDB_Impl = this.c.f28032a;
                A a10 = this.f28031b;
                Cursor cursorO = p000a.b.O(languagePackDB_Impl, a10, false);
                try {
                    int iL = p000a.a.L(cursorO, "id");
                    int iL2 = p000a.a.L(cursorO, "language_pack_id");
                    int iL3 = p000a.a.L(cursorO, "language_software_id");
                    int iL4 = p000a.a.L(cursorO, "create_time");
                    int iL5 = p000a.a.L(cursorO, "update_time");
                    if (cursorO.moveToFirst()) {
                        aVar = new w9.a(cursorO.getLong(iL), cursorO.getLong(iL2), cursorO.getLong(iL3), cursorO.getDouble(iL4), cursorO.getDouble(iL5));
                        break;
                    } else {
                        aVar = null;
                    }
                    return aVar;
                } finally {
                    cursorO.close();
                    a10.c();
                }
            case 1:
                LanguagePackDB_Impl languagePackDB_Impl2 = this.c.f28032a;
                A a11 = this.f28031b;
                Cursor cursorO2 = p000a.b.O(languagePackDB_Impl2, a11, false);
                try {
                    int iL6 = p000a.a.L(cursorO2, "id");
                    int iL7 = p000a.a.L(cursorO2, "language_pack_id");
                    int iL8 = p000a.a.L(cursorO2, "language_software_id");
                    int iL9 = p000a.a.L(cursorO2, "create_time");
                    int iL10 = p000a.a.L(cursorO2, "update_time");
                    ArrayList arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        arrayList.add(new w9.a(cursorO2.getLong(iL6), cursorO2.getLong(iL7), cursorO2.getLong(iL8), cursorO2.getDouble(iL9), cursorO2.getDouble(iL10)));
                    }
                    cursorO2.close();
                    a11.c();
                    return arrayList;
                } catch (Throwable th) {
                    cursorO2.close();
                    a11.c();
                    throw th;
                }
            case 2:
                LanguagePackDB_Impl languagePackDB_Impl3 = this.c.f28032a;
                A a12 = this.f28031b;
                Cursor cursorO3 = p000a.b.O(languagePackDB_Impl3, a12, false);
                try {
                    int iL11 = p000a.a.L(cursorO3, "id");
                    int iL12 = p000a.a.L(cursorO3, "language_pack_id");
                    int iL13 = p000a.a.L(cursorO3, "language_software_id");
                    int iL14 = p000a.a.L(cursorO3, "create_time");
                    int iL15 = p000a.a.L(cursorO3, "update_time");
                    ArrayList arrayList2 = new ArrayList(cursorO3.getCount());
                    while (cursorO3.moveToNext()) {
                        arrayList2.add(new w9.a(cursorO3.getLong(iL11), cursorO3.getLong(iL12), cursorO3.getLong(iL13), cursorO3.getDouble(iL14), cursorO3.getDouble(iL15)));
                    }
                    cursorO3.close();
                    a12.c();
                    return arrayList2;
                } catch (Throwable th2) {
                    cursorO3.close();
                    a12.c();
                    throw th2;
                }
            case 3:
                LanguagePackDB_Impl languagePackDB_Impl4 = this.c.f28032a;
                A a13 = this.f28031b;
                Cursor cursorO4 = p000a.b.O(languagePackDB_Impl4, a13, false);
                try {
                    int iL16 = p000a.a.L(cursorO4, "id");
                    int iL17 = p000a.a.L(cursorO4, "language_pack_id");
                    int iL18 = p000a.a.L(cursorO4, "language_software_id");
                    int iL19 = p000a.a.L(cursorO4, "create_time");
                    int iL20 = p000a.a.L(cursorO4, "update_time");
                    if (cursorO4.moveToFirst()) {
                        aVar2 = new w9.a(cursorO4.getLong(iL16), cursorO4.getLong(iL17), cursorO4.getLong(iL18), cursorO4.getDouble(iL19), cursorO4.getDouble(iL20));
                        break;
                    } else {
                        aVar2 = null;
                    }
                    return aVar2;
                } finally {
                    cursorO4.close();
                    a13.c();
                }
            case 4:
                LanguagePackDB_Impl languagePackDB_Impl5 = this.c.f28032a;
                A a14 = this.f28031b;
                Cursor cursorO5 = p000a.b.O(languagePackDB_Impl5, a14, false);
                try {
                    int iL21 = p000a.a.L(cursorO5, "id");
                    int iL22 = p000a.a.L(cursorO5, "language_pack_id");
                    int iL23 = p000a.a.L(cursorO5, "language_software_id");
                    int iL24 = p000a.a.L(cursorO5, "create_time");
                    int iL25 = p000a.a.L(cursorO5, "update_time");
                    ArrayList arrayList3 = new ArrayList(cursorO5.getCount());
                    while (cursorO5.moveToNext()) {
                        arrayList3.add(new w9.a(cursorO5.getLong(iL21), cursorO5.getLong(iL22), cursorO5.getLong(iL23), cursorO5.getDouble(iL24), cursorO5.getDouble(iL25)));
                    }
                    cursorO5.close();
                    a14.c();
                    return arrayList3;
                } catch (Throwable th3) {
                    cursorO5.close();
                    a14.c();
                    throw th3;
                }
            case 5:
                Cursor cursorO6 = p000a.b.O(this.c.f28032a, this.f28031b, false);
                try {
                    int iL26 = p000a.a.L(cursorO6, "id");
                    int iL27 = p000a.a.L(cursorO6, "language_pack_id");
                    int iL28 = p000a.a.L(cursorO6, "language_software_id");
                    int iL29 = p000a.a.L(cursorO6, "create_time");
                    int iL30 = p000a.a.L(cursorO6, "update_time");
                    ArrayList arrayList4 = new ArrayList(cursorO6.getCount());
                    while (cursorO6.moveToNext()) {
                        arrayList4.add(new w9.a(cursorO6.getLong(iL26), cursorO6.getLong(iL27), cursorO6.getLong(iL28), cursorO6.getDouble(iL29), cursorO6.getDouble(iL30)));
                    }
                    cursorO6.close();
                    return arrayList4;
                } catch (Throwable th4) {
                    cursorO6.close();
                    throw th4;
                }
            case 6:
                LanguagePackDB_Impl languagePackDB_Impl6 = this.c.f28032a;
                A a15 = this.f28031b;
                Cursor cursorO7 = p000a.b.O(languagePackDB_Impl6, a15, false);
                try {
                    int iL31 = p000a.a.L(cursorO7, "id");
                    int iL32 = p000a.a.L(cursorO7, "software_serial_no");
                    int iL33 = p000a.a.L(cursorO7, "resource_url");
                    int iL34 = p000a.a.L(cursorO7, "resource_type");
                    int iL35 = p000a.a.L(cursorO7, "resource_language");
                    int iL36 = p000a.a.L(cursorO7, "resource_path");
                    int iL37 = p000a.a.L(cursorO7, "resource_size");
                    int iL38 = p000a.a.L(cursorO7, "e_tag");
                    int iL39 = p000a.a.L(cursorO7, "resource_md5");
                    int iL40 = p000a.a.L(cursorO7, "version_code");
                    int iL41 = p000a.a.L(cursorO7, "reference_count");
                    int iL42 = p000a.a.L(cursorO7, "downloaded_size");
                    int iL43 = p000a.a.L(cursorO7, "state");
                    a2 = a15;
                    try {
                        int iL44 = p000a.a.L(cursorO7, "resource_files");
                        int iL45 = p000a.a.L(cursorO7, "create_time");
                        int iL46 = p000a.a.L(cursorO7, "update_time");
                        int i3 = iL44;
                        ArrayList arrayList5 = new ArrayList(cursorO7.getCount());
                        while (cursorO7.moveToNext()) {
                            long j = cursorO7.getLong(iL31);
                            String string = cursorO7.getString(iL32);
                            String string2 = cursorO7.getString(iL33);
                            String string3 = null;
                            p281x9.y yVarJ0 = Q3.l.j0(cursorO7.isNull(iL34) ? null : cursorO7.getString(iL34));
                            if (yVarJ0 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                            }
                            String string4 = cursorO7.getString(iL35);
                            String string5 = cursorO7.isNull(iL36) ? null : cursorO7.getString(iL36);
                            long j2 = cursorO7.getLong(iL37);
                            String string6 = cursorO7.isNull(iL38) ? null : cursorO7.getString(iL38);
                            String string7 = cursorO7.isNull(iL39) ? null : cursorO7.getString(iL39);
                            long j3 = cursorO7.getLong(iL40);
                            long j9 = cursorO7.getLong(iL41);
                            long j10 = cursorO7.getLong(iL42);
                            p281x9.l lVarH0 = Q3.l.h0(cursorO7.isNull(iL43) ? null : Integer.valueOf(cursorO7.getInt(iL43)));
                            if (lVarH0 == null) {
                                throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                            }
                            int i10 = i3;
                            if (!cursorO7.isNull(i10)) {
                                string3 = cursorO7.getString(i10);
                            }
                            List listL0 = Q3.l.l0(string3);
                            int i11 = iL31;
                            int i12 = iL45;
                            double d10 = cursorO7.getDouble(i12);
                            iL45 = i12;
                            int i13 = iL46;
                            iL46 = i13;
                            arrayList5.add(new w9.b(j, string, string2, yVarJ0, string4, string5, j2, string6, string7, j3, j9, j10, lVarH0, listL0, d10, cursorO7.getDouble(i13)));
                            iL31 = i11;
                            i3 = i10;
                        }
                        cursorO7.close();
                        a2.c();
                        return arrayList5;
                    } catch (Throwable th5) {
                        th = th5;
                        cursorO7.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    a2 = a15;
                }
                break;
            case 7:
                Cursor cursorO8 = p000a.b.O(this.c.f28032a, this.f28031b, false);
                try {
                    int iL47 = p000a.a.L(cursorO8, "id");
                    int iL48 = p000a.a.L(cursorO8, "software_serial_no");
                    int iL49 = p000a.a.L(cursorO8, "resource_url");
                    int iL50 = p000a.a.L(cursorO8, "resource_type");
                    int iL51 = p000a.a.L(cursorO8, "resource_language");
                    int iL52 = p000a.a.L(cursorO8, "resource_path");
                    int iL53 = p000a.a.L(cursorO8, "resource_size");
                    int iL54 = p000a.a.L(cursorO8, "e_tag");
                    int iL55 = p000a.a.L(cursorO8, "resource_md5");
                    int iL56 = p000a.a.L(cursorO8, "version_code");
                    int iL57 = p000a.a.L(cursorO8, "reference_count");
                    int iL58 = p000a.a.L(cursorO8, "downloaded_size");
                    int iL59 = p000a.a.L(cursorO8, "state");
                    int iL60 = p000a.a.L(cursorO8, "resource_files");
                    int iL61 = p000a.a.L(cursorO8, "create_time");
                    int iL62 = p000a.a.L(cursorO8, "update_time");
                    int i14 = iL60;
                    ArrayList arrayList6 = new ArrayList(cursorO8.getCount());
                    while (cursorO8.moveToNext()) {
                        long j11 = cursorO8.getLong(iL47);
                        String string8 = cursorO8.getString(iL48);
                        String string9 = cursorO8.getString(iL49);
                        String string10 = null;
                        p281x9.y yVarJ1 = Q3.l.j0(cursorO8.isNull(iL50) ? null : cursorO8.getString(iL50));
                        if (yVarJ1 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.ResourceType', but it was NULL.");
                        }
                        String string11 = cursorO8.getString(iL51);
                        String string12 = cursorO8.isNull(iL52) ? null : cursorO8.getString(iL52);
                        long j12 = cursorO8.getLong(iL53);
                        String string13 = cursorO8.isNull(iL54) ? null : cursorO8.getString(iL54);
                        String string14 = cursorO8.isNull(iL55) ? null : cursorO8.getString(iL55);
                        long j13 = cursorO8.getLong(iL56);
                        long j14 = cursorO8.getLong(iL57);
                        long j15 = cursorO8.getLong(iL58);
                        p281x9.l lVarH1 = Q3.l.h0(cursorO8.isNull(iL59) ? null : Integer.valueOf(cursorO8.getInt(iL59)));
                        if (lVarH1 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'com.ugreen.db.room.base.model.types.DownloadState', but it was NULL.");
                        }
                        int i15 = i14;
                        if (!cursorO8.isNull(i15)) {
                            string10 = cursorO8.getString(i15);
                        }
                        List listL1 = Q3.l.l0(string10);
                        int i16 = iL47;
                        int i17 = iL61;
                        double d11 = cursorO8.getDouble(i17);
                        iL61 = i17;
                        int i18 = iL62;
                        iL62 = i18;
                        arrayList6.add(new w9.b(j11, string8, string9, yVarJ1, string11, string12, j12, string13, string14, j13, j14, j15, lVarH1, listL1, d11, cursorO8.getDouble(i18)));
                        iL47 = i16;
                        i14 = i15;
                    }
                    cursorO8.close();
                    return arrayList6;
                } catch (Throwable th7) {
                    cursorO8.close();
                    throw th7;
                }
            case 8:
                LanguagePackDB_Impl languagePackDB_Impl7 = this.c.f28032a;
                A a16 = this.f28031b;
                Cursor cursorO9 = p000a.b.O(languagePackDB_Impl7, a16, false);
                try {
                    return cursorO9.moveToFirst() ? Integer.valueOf(cursorO9.getInt(0)) : 0;
                } finally {
                    cursorO9.close();
                    a16.c();
                }
            case 9:
                LanguagePackDB_Impl languagePackDB_Impl8 = this.c.f28032a;
                A a17 = this.f28031b;
                Cursor cursorO10 = p000a.b.O(languagePackDB_Impl8, a17, false);
                try {
                    return cursorO10.moveToFirst() ? Long.valueOf(cursorO10.getLong(0)) : 0L;
                } finally {
                    cursorO10.close();
                    a17.c();
                }
            case 10:
                LanguagePackDB_Impl languagePackDB_Impl9 = this.c.f28032a;
                A a18 = this.f28031b;
                Cursor cursorO11 = p000a.b.O(languagePackDB_Impl9, a18, false);
                try {
                    return cursorO11.moveToFirst() ? Long.valueOf(cursorO11.getLong(0)) : 0L;
                } finally {
                    cursorO11.close();
                    a18.c();
                }
            case 11:
                LanguagePackDB_Impl languagePackDB_Impl10 = this.c.f28032a;
                A a19 = this.f28031b;
                Cursor cursorO12 = p000a.b.O(languagePackDB_Impl10, a19, false);
                try {
                    return cursorO12.moveToFirst() ? Long.valueOf(cursorO12.getLong(0)) : 0L;
                } finally {
                    cursorO12.close();
                    a19.c();
                }
            default:
                LanguagePackDB_Impl languagePackDB_Impl11 = this.c.f28032a;
                A a20 = this.f28031b;
                Cursor cursorO13 = p000a.b.O(languagePackDB_Impl11, a20, false);
                try {
                    return cursorO13.moveToFirst() ? Integer.valueOf(cursorO13.getInt(0)) : 0;
                } finally {
                    cursorO13.close();
                    a20.c();
                }
        }
    }

    public void finalize() throws Throwable {
        switch (this.f28030a) {
            case 5:
                this.f28031b.c();
                break;
            case 6:
            default:
                super.finalize();
                break;
            case 7:
                this.f28031b.c();
                break;
        }
    }
}
