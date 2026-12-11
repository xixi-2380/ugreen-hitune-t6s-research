package com.ugreen.db.room.base.dao.whitenoise;

import android.database.Cursor;
import androidx.room.A;
import com.facebook.hermes.intl.Constants;
import com.ugreen.db.room.base.db.WhiteNoiseDB_Impl;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f28134b;
    public final /* synthetic */ h c;

    public /* synthetic */ f(h hVar, A a2, int i3) {
        this.f28133a = i3;
        this.c = hVar;
        this.f28134b = a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        A a2;
        A a10;
        A a11;
        A a12;
        switch (this.f28133a) {
            case 0:
                WhiteNoiseDB_Impl whiteNoiseDB_Impl = this.c.f28137a;
                A a13 = this.f28134b;
                Cursor cursorO = p000a.b.O(whiteNoiseDB_Impl, a13, false);
                try {
                    int iL = p000a.a.L(cursorO, "id");
                    int iL2 = p000a.a.L(cursorO, "serialNo");
                    int iL3 = p000a.a.L(cursorO, "name");
                    int iL4 = p000a.a.L(cursorO, "remark");
                    int iL5 = p000a.a.L(cursorO, "status");
                    int iL6 = p000a.a.L(cursorO, Constants.SORT);
                    int iL7 = p000a.a.L(cursorO, "type");
                    int iL8 = p000a.a.L(cursorO, "audioFile");
                    int iL9 = p000a.a.L(cursorO, "isRecommend");
                    int iL10 = p000a.a.L(cursorO, "recommendSort");
                    int iL11 = p000a.a.L(cursorO, "languagesJson");
                    int iL12 = p000a.a.L(cursorO, "imagesJson");
                    int iL13 = p000a.a.L(cursorO, "audioPath");
                    int iL14 = p000a.a.L(cursorO, "createTime");
                    a2 = a13;
                    try {
                        int iL15 = p000a.a.L(cursorO, "updateTime");
                        Object bVar = null;
                        if (cursorO.moveToFirst()) {
                            bVar = new p293y9.b(cursorO.getLong(iL), cursorO.getString(iL2), cursorO.getString(iL3), cursorO.getString(iL4), cursorO.getInt(iL5), cursorO.getInt(iL6), cursorO.getInt(iL7), cursorO.getString(iL8), cursorO.getInt(iL9), cursorO.getInt(iL10), R5.a.W(cursorO.getString(iL11)), R5.a.Y(cursorO.getString(iL12)), cursorO.isNull(iL13) ? null : cursorO.getString(iL13), cursorO.getLong(iL14), cursorO.getLong(iL15));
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
                    a2 = a13;
                }
                break;
            case 1:
                WhiteNoiseDB_Impl whiteNoiseDB_Impl2 = this.c.f28137a;
                A a14 = this.f28134b;
                Cursor cursorO2 = p000a.b.O(whiteNoiseDB_Impl2, a14, false);
                try {
                    ArrayList arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        arrayList.add(cursorO2.getString(0));
                    }
                    cursorO2.close();
                    a14.c();
                    return arrayList;
                } catch (Throwable th3) {
                    cursorO2.close();
                    a14.c();
                    throw th3;
                }
            case 2:
                WhiteNoiseDB_Impl whiteNoiseDB_Impl3 = this.c.f28137a;
                A a15 = this.f28134b;
                Cursor cursorO3 = p000a.b.O(whiteNoiseDB_Impl3, a15, false);
                try {
                    int iL16 = p000a.a.L(cursorO3, "id");
                    int iL17 = p000a.a.L(cursorO3, "serialNo");
                    int iL18 = p000a.a.L(cursorO3, "name");
                    int iL19 = p000a.a.L(cursorO3, "remark");
                    int iL20 = p000a.a.L(cursorO3, "status");
                    int iL21 = p000a.a.L(cursorO3, Constants.SORT);
                    int iL22 = p000a.a.L(cursorO3, "type");
                    int iL23 = p000a.a.L(cursorO3, "audioFile");
                    int iL24 = p000a.a.L(cursorO3, "isRecommend");
                    int iL25 = p000a.a.L(cursorO3, "recommendSort");
                    int iL26 = p000a.a.L(cursorO3, "languagesJson");
                    int iL27 = p000a.a.L(cursorO3, "imagesJson");
                    int iL28 = p000a.a.L(cursorO3, "audioPath");
                    a10 = a15;
                    try {
                        int iL29 = p000a.a.L(cursorO3, "createTime");
                        int iL30 = p000a.a.L(cursorO3, "updateTime");
                        int i3 = iL29;
                        ArrayList arrayList2 = new ArrayList(cursorO3.getCount());
                        while (cursorO3.moveToNext()) {
                            long j = cursorO3.getLong(iL16);
                            int i10 = i3;
                            int i11 = iL16;
                            int i12 = iL30;
                            iL30 = i12;
                            arrayList2.add(new p293y9.b(j, cursorO3.getString(iL17), cursorO3.getString(iL18), cursorO3.getString(iL19), cursorO3.getInt(iL20), cursorO3.getInt(iL21), cursorO3.getInt(iL22), cursorO3.getString(iL23), cursorO3.getInt(iL24), cursorO3.getInt(iL25), R5.a.W(cursorO3.getString(iL26)), R5.a.Y(cursorO3.getString(iL27)), cursorO3.isNull(iL28) ? null : cursorO3.getString(iL28), cursorO3.getLong(i10), cursorO3.getLong(i12)));
                            iL16 = i11;
                            i3 = i10;
                            break;
                        }
                        cursorO3.close();
                        a10.c();
                        return arrayList2;
                    } catch (Throwable th4) {
                        th = th4;
                        cursorO3.close();
                        a10.c();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    a10 = a15;
                }
                break;
            case 3:
                WhiteNoiseDB_Impl whiteNoiseDB_Impl4 = this.c.f28137a;
                A a16 = this.f28134b;
                Cursor cursorO4 = p000a.b.O(whiteNoiseDB_Impl4, a16, false);
                try {
                    int iL31 = p000a.a.L(cursorO4, "id");
                    int iL32 = p000a.a.L(cursorO4, "serialNo");
                    int iL33 = p000a.a.L(cursorO4, "name");
                    int iL34 = p000a.a.L(cursorO4, "remark");
                    int iL35 = p000a.a.L(cursorO4, "status");
                    int iL36 = p000a.a.L(cursorO4, Constants.SORT);
                    int iL37 = p000a.a.L(cursorO4, "type");
                    int iL38 = p000a.a.L(cursorO4, "audioFile");
                    int iL39 = p000a.a.L(cursorO4, "isRecommend");
                    int iL40 = p000a.a.L(cursorO4, "recommendSort");
                    int iL41 = p000a.a.L(cursorO4, "languagesJson");
                    int iL42 = p000a.a.L(cursorO4, "imagesJson");
                    int iL43 = p000a.a.L(cursorO4, "audioPath");
                    a11 = a16;
                    try {
                        int iL44 = p000a.a.L(cursorO4, "createTime");
                        int iL45 = p000a.a.L(cursorO4, "updateTime");
                        int i13 = iL44;
                        ArrayList arrayList3 = new ArrayList(cursorO4.getCount());
                        while (cursorO4.moveToNext()) {
                            long j2 = cursorO4.getLong(iL31);
                            int i14 = i13;
                            int i15 = iL31;
                            int i16 = iL45;
                            iL45 = i16;
                            arrayList3.add(new p293y9.b(j2, cursorO4.getString(iL32), cursorO4.getString(iL33), cursorO4.getString(iL34), cursorO4.getInt(iL35), cursorO4.getInt(iL36), cursorO4.getInt(iL37), cursorO4.getString(iL38), cursorO4.getInt(iL39), cursorO4.getInt(iL40), R5.a.W(cursorO4.getString(iL41)), R5.a.Y(cursorO4.getString(iL42)), cursorO4.isNull(iL43) ? null : cursorO4.getString(iL43), cursorO4.getLong(i14), cursorO4.getLong(i16)));
                            iL31 = i15;
                            i13 = i14;
                            break;
                        }
                        cursorO4.close();
                        a11.c();
                        return arrayList3;
                    } catch (Throwable th6) {
                        th = th6;
                        cursorO4.close();
                        a11.c();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    a11 = a16;
                }
                break;
            default:
                WhiteNoiseDB_Impl whiteNoiseDB_Impl5 = this.c.f28137a;
                A a17 = this.f28134b;
                Cursor cursorO5 = p000a.b.O(whiteNoiseDB_Impl5, a17, false);
                try {
                    int iL46 = p000a.a.L(cursorO5, "id");
                    int iL47 = p000a.a.L(cursorO5, "serialNo");
                    int iL48 = p000a.a.L(cursorO5, "name");
                    int iL49 = p000a.a.L(cursorO5, "remark");
                    int iL50 = p000a.a.L(cursorO5, "status");
                    int iL51 = p000a.a.L(cursorO5, Constants.SORT);
                    int iL52 = p000a.a.L(cursorO5, "type");
                    int iL53 = p000a.a.L(cursorO5, "audioFile");
                    int iL54 = p000a.a.L(cursorO5, "isRecommend");
                    int iL55 = p000a.a.L(cursorO5, "recommendSort");
                    int iL56 = p000a.a.L(cursorO5, "languagesJson");
                    int iL57 = p000a.a.L(cursorO5, "imagesJson");
                    int iL58 = p000a.a.L(cursorO5, "audioPath");
                    a12 = a17;
                    try {
                        int iL59 = p000a.a.L(cursorO5, "createTime");
                        int iL60 = p000a.a.L(cursorO5, "updateTime");
                        int i17 = iL59;
                        ArrayList arrayList4 = new ArrayList(cursorO5.getCount());
                        while (cursorO5.moveToNext()) {
                            long j3 = cursorO5.getLong(iL46);
                            int i18 = i17;
                            int i19 = iL46;
                            int i20 = iL60;
                            iL60 = i20;
                            arrayList4.add(new p293y9.b(j3, cursorO5.getString(iL47), cursorO5.getString(iL48), cursorO5.getString(iL49), cursorO5.getInt(iL50), cursorO5.getInt(iL51), cursorO5.getInt(iL52), cursorO5.getString(iL53), cursorO5.getInt(iL54), cursorO5.getInt(iL55), R5.a.W(cursorO5.getString(iL56)), R5.a.Y(cursorO5.getString(iL57)), cursorO5.isNull(iL58) ? null : cursorO5.getString(iL58), cursorO5.getLong(i18), cursorO5.getLong(i20)));
                            iL46 = i19;
                            i17 = i18;
                            break;
                        }
                        cursorO5.close();
                        a12.c();
                        return arrayList4;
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
        }
    }
}
