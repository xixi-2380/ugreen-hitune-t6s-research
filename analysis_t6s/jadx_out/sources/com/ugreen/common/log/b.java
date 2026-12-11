package com.ugreen.common.log;

import android.content.Context;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.k;
import com.ugreen.common.l;
import com.ugreen.iot.base.MyApplication;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.text.Regex;
import kotlin.text.m;
import kotlin.text.n;
import kotlin.text.x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f27671a = new Regex("ugreen(?:_http)?_{1,2}(\\d{8})(?:_\\d+)?\\.xlog");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f27672b = D.c(G2.a.H(L.f35055b, D.e()));

    public static a a(Context context, int i3, long j) {
        int i10;
        long j2;
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        h.g(context, "context");
        boolean z10 = l.f27667a;
        List listB = k.b(context);
        ArrayList<File> arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String name = ((File) next).getName();
            h.f(name, "getName(...)");
            if (x.m0(name, ".xlog", false)) {
                arrayList.add(next);
            }
        }
        String str2 = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(jCurrentTimeMillis));
        h.d(str2);
        ArrayList<File> arrayList2 = new ArrayList();
        int i11 = 0;
        for (File file : arrayList) {
            String name2 = file.getName();
            h.f(name2, "getName(...)");
            m mVarMatchEntire = f27671a.matchEntire(name2);
            if ((mVarMatchEntire == null || (str = (String) s.F0(1, ((n) mVarMatchEntire).a())) == null) ? false : str.equals(str2)) {
                i11++;
            } else {
                arrayList2.add(file);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        long length = 0;
        if (i3 > 0) {
            long millis = jCurrentTimeMillis - TimeUnit.DAYS.toMillis(i3);
            j2 = 0;
            for (File file2 : arrayList2) {
                if (file2.lastModified() < millis) {
                    long length2 = file2.length();
                    try {
                        objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(file2.delete()));
                    } catch (Throwable th) {
                        objM708constructorimpl2 = Result.m708constructorimpl(f.a(th));
                    }
                    Boolean bool = Boolean.FALSE;
                    if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                        objM708constructorimpl2 = bool;
                    }
                    if (((Boolean) objM708constructorimpl2).booleanValue()) {
                        i10++;
                        j2 += length2;
                    }
                } else {
                    arrayList3.add(file2);
                }
            }
        } else {
            arrayList3.addAll(arrayList2);
            j2 = 0;
        }
        if (j > 0) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                length += ((File) it2.next()).length();
            }
            if (length > j) {
                for (File file3 : s.Y0(arrayList3, new P0.a(22))) {
                    if (length <= j) {
                        break;
                    }
                    long length3 = file3.length();
                    try {
                        objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(file3.delete()));
                    } catch (Throwable th2) {
                        objM708constructorimpl = Result.m708constructorimpl(f.a(th2));
                    }
                    Boolean bool2 = Boolean.FALSE;
                    if (Result.m714isFailureimpl(objM708constructorimpl)) {
                        objM708constructorimpl = bool2;
                    }
                    if (((Boolean) objM708constructorimpl).booleanValue()) {
                        i10++;
                        j2 += length3;
                        length -= length3;
                    }
                }
            }
        }
        a aVar = new a(i10, i11, j2);
        boolean z11 = l.f27667a;
        Log.i("LogRetention", "cleanup done: deleted=" + i10 + ", freed=" + j2 + "B, keptActive=" + i11);
        return aVar;
    }

    public static void b(MyApplication myApplication) {
        D.A(f27672b, null, null, new LogRetention$scheduleCleanup$1(myApplication, 30, 52428800L, null), 3);
    }
}
