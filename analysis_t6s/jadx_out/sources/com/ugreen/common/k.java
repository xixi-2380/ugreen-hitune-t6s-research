package com.ugreen.common;

import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.tencent.mars.xlog.Xlog;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlin.text.x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static File a(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        return new File(context.getFilesDir(), "u_log");
    }

    public static List b(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        File fileA = a(context);
        if (!fileA.exists()) {
            return EmptyList.INSTANCE;
        }
        File[] fileArrListFiles = fileA.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    kotlin.jvm.internal.h.f(name, "getName(...)");
                    if (x.m0(name, ".xlog", false)) {
                        arrayList.add(file);
                    }
                }
            }
            List listY0 = s.Y0(arrayList, new P0.a(17));
            if (listY0 != null) {
                return listY0;
            }
        }
        return EmptyList.INSTANCE;
    }

    public static ArrayList c(Context context, Long l3, Long l10) {
        Pair pair;
        kotlin.jvm.internal.h.g(context, "context");
        List listB = b(context);
        if (l3 == null || l10 == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 999);
            pair = new Pair(Long.valueOf(timeInMillis), Long.valueOf(calendar.getTimeInMillis()));
        } else {
            pair = new Pair(l3, l10);
        }
        long jLongValue = ((Number) pair.component1()).longValue();
        long jLongValue2 = ((Number) pair.component2()).longValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            long jLastModified = ((File) obj).lastModified();
            if (jLongValue <= jLastModified && jLastModified <= jLongValue2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void d(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        if (l.f27667a) {
            return;
        }
        try {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            String absolutePath2 = new File(context.getFilesDir(), "u_log").getAbsolutePath();
            new File(absolutePath2).mkdirs();
            Xlog.open(true, 2, 1, absolutePath, absolutePath2, "ugreen", "");
            Log.setLogImp(new Xlog());
            Log.setConsoleLogOpen(true);
            l.f27667a = true;
        } catch (Exception e10) {
            AbstractC1141j.z("XLog 初始化失败: ", e10.getMessage(), "XLogManager");
        }
    }

    public static Object e(Context context, ArrayList arrayList, Function1 function1, Function1 function2, SuspendLambda suspendLambda) throws Throwable {
        Object objN = D.N(L.f35055b, new XLog$Companion$logZip$2(context, arrayList, function1, function2, null), suspendLambda);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : m.f33901a;
    }

    public static void f(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        try {
            if (l.f27668b != null) {
                Log.closeLogInstance("ugreen_http");
            }
            Log.appenderClose();
        } catch (Exception e10) {
            AbstractC1141j.z("关闭 XLog 失败: ", e10.getMessage(), "XLogManager");
        }
        l.f27668b = null;
        l.f27667a = false;
        d(context);
        Log.i("XLogManager", "logger reset completed");
        Log.appenderFlushSync(true);
        Log.LogInstance logInstance = l.f27668b;
        if (logInstance != null) {
            logInstance.appenderFlushSync();
        }
    }
}
