package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.location.LocationClientOption;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ay {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ay f26555f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActivityManager f26557b;
    final aa c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ak f26558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f26559e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f26560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ac f26561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final as f26562i;
    private FileObserver k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private bg f26564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26565n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f26556a = new AtomicBoolean(false);
    private final Object j = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26563l = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f26566o = 0;

    public ay(Context context, ac acVar, aa aaVar, ak akVar, as asVar) {
        Context contextA = ap.a(context);
        this.f26560g = contextA;
        this.f26557b = (ActivityManager) contextA.getSystemService("activity");
        if (ap.b(NativeCrashHandler.getDumpFilePath())) {
            this.f26559e = context.getDir("bugly", 0).getAbsolutePath();
        } else {
            this.f26559e = NativeCrashHandler.getDumpFilePath();
        }
        this.c = aaVar;
        this.f26558d = akVar;
        this.f26561h = acVar;
        this.f26562i = asVar;
    }

    private synchronized void c() {
        if (e()) {
            al.d("start when started!", new Object[0]);
            return;
        }
        a0 a0Var = new a0(this);
        this.k = a0Var;
        try {
            a0Var.startWatching();
            al.a("start anr monitor!", new Object[0]);
            this.f26558d.a(new b0(this, 0));
        } catch (Throwable th) {
            this.k = null;
            al.d("start anr monitor failed!", new Object[0]);
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized void d() {
        if (!e()) {
            al.d("close when closed!", new Object[0]);
            return;
        }
        try {
            this.k.stopWatching();
            this.k = null;
            al.d("close anr monitor!", new Object[0]);
        } catch (Throwable th) {
            al.d("stop anr monitor failed!", new Object[0]);
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized boolean e() {
        return this.k != null;
    }

    private synchronized boolean f() {
        return this.f26563l;
    }

    private synchronized void g() {
        if (e()) {
            al.d("start when started!", new Object[0]);
            return;
        }
        if (TextUtils.isEmpty(this.f26559e)) {
            return;
        }
        synchronized (this.j) {
            try {
                bg bgVar = this.f26564m;
                if (bgVar == null || !bgVar.isAlive()) {
                    bg bgVar2 = new bg();
                    this.f26564m = bgVar2;
                    boolean z10 = this.c.f26384S;
                    bgVar2.f26594b = z10;
                    al.c("set record stack trace enable:".concat(String.valueOf(z10)), new Object[0]);
                    bg bgVar3 = this.f26564m;
                    StringBuilder sb2 = new StringBuilder("Bugly-ThreadMonitor");
                    int i3 = this.f26565n;
                    this.f26565n = i3 + 1;
                    sb2.append(i3);
                    bgVar3.setName(sb2.toString());
                    this.f26564m.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a0 a0Var = new a0(this, this.f26559e);
        this.k = a0Var;
        try {
            a0Var.startWatching();
            al.a("startWatchingPrivateAnrDir! dumFilePath is %s", this.f26559e);
            this.f26558d.a(new b0(this, 1));
        } catch (Throwable th2) {
            this.k = null;
            al.d("startWatchingPrivateAnrDir failed!", new Object[0]);
            if (al.a(th2)) {
                return;
            }
            th2.printStackTrace();
        }
    }

    private synchronized void h() {
        if (!e()) {
            al.d("close when closed!", new Object[0]);
            return;
        }
        synchronized (this.j) {
            try {
                bg bgVar = this.f26564m;
                if (bgVar != null) {
                    bgVar.a();
                    this.f26564m = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        al.a("stopWatchingPrivateAnrDir", new Object[0]);
        try {
            this.k.stopWatching();
            this.k = null;
            al.d("close anr monitor!", new Object[0]);
        } catch (Throwable th2) {
            al.d("stop anr monitor failed!", new Object[0]);
            if (al.a(th2)) {
                return;
            }
            th2.printStackTrace();
        }
    }

    public final void b(boolean z10) {
        d(z10);
        boolean zF = f();
        ac acVarA = ac.a();
        if (acVarA != null) {
            zF = zF && acVarA.c().f26266f;
        }
        if (zF != e()) {
            al.a("anr changed to %b", Boolean.valueOf(zF));
            c(zF);
        }
    }

    public static synchronized ay a() {
        return f26555f;
    }

    private CrashDetailBean a(ax axVar) {
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        try {
            crashDetailBean.f26283C = ab.j();
            crashDetailBean.f26284D = ab.f();
            crashDetailBean.f26285E = ab.l();
            crashDetailBean.f26286F = this.c.k();
            crashDetailBean.f26287G = this.c.j();
            crashDetailBean.f26288H = this.c.l();
            crashDetailBean.f26289I = ab.b(this.f26560g);
            crashDetailBean.f26290J = ab.g();
            crashDetailBean.f26291K = ab.h();
            crashDetailBean.f26307b = 3;
            crashDetailBean.f26309e = this.c.g();
            aa aaVar = this.c;
            crashDetailBean.f26310f = aaVar.f26404o;
            crashDetailBean.f26311g = aaVar.q();
            crashDetailBean.f26315m = this.c.f();
            crashDetailBean.f26316n = "ANR_EXCEPTION";
            crashDetailBean.f26317o = axVar.f26553f;
            crashDetailBean.f26319q = axVar.f26554g;
            HashMap map = new HashMap();
            crashDetailBean.f26300T = map;
            map.put("BUGLY_CR_01", axVar.f26552e);
            String str = crashDetailBean.f26319q;
            int iIndexOf = str != null ? str.indexOf(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE) : -1;
            crashDetailBean.f26318p = iIndexOf > 0 ? crashDetailBean.f26319q.substring(0, iIndexOf) : "GET_FAIL";
            crashDetailBean.f26320r = axVar.c;
            String str2 = crashDetailBean.f26319q;
            if (str2 != null) {
                crashDetailBean.f26323u = ap.c(str2.getBytes());
            }
            crashDetailBean.f26326z = axVar.f26550b;
            crashDetailBean.f26281A = axVar.f26549a;
            crashDetailBean.f26282B = "main(1)";
            crashDetailBean.f26292L = this.c.s();
            crashDetailBean.f26312h = this.c.p();
            crashDetailBean.f26313i = this.c.A();
            crashDetailBean.f26324v = axVar.f26551d;
            aa aaVar2 = this.c;
            crashDetailBean.f26296P = aaVar2.f26410u;
            crashDetailBean.f26297Q = aaVar2.f26390a;
            crashDetailBean.f26298R = aaVar2.a();
            crashDetailBean.f26301U = this.c.z();
            aa aaVar3 = this.c;
            crashDetailBean.V = aaVar3.x;
            crashDetailBean.f26302W = aaVar3.t();
            crashDetailBean.f26303X = this.c.y();
            crashDetailBean.f26325y = ao.a();
            return crashDetailBean;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return crashDetailBean;
        }
    }

    public final synchronized void b() {
        al.d("customer decides whether to open or close.", new Object[0]);
    }

    private synchronized void d(boolean z10) {
        if (this.f26563l != z10) {
            al.a("user change anr %b", Boolean.valueOf(z10));
            this.f26563l = z10;
        }
    }

    private synchronized void c(boolean z10) {
        try {
            if (z10) {
                g();
            } else {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean a(String str, String str2, String str3) {
        Map<String, String[]> map;
        TraceFileHelper.a targetDumpInfo = TraceFileHelper.readTargetDumpInfo(str3, str, true);
        if (targetDumpInfo != null && (map = targetDumpInfo.f26329d) != null && !map.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(1024);
            String[] strArr = targetDumpInfo.f26329d.get("main");
            if (strArr != null && strArr.length >= 3) {
                sb2.append("\"main\" tid=");
                sb2.append(strArr[2]);
                sb2.append(" :\n");
                sb2.append(strArr[0]);
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                sb2.append(strArr[1]);
                sb2.append("\n\n");
            }
            for (Map.Entry<String, String[]> entry : targetDumpInfo.f26329d.entrySet()) {
                if (!entry.getKey().equals("main") && entry.getValue() != null && entry.getValue().length >= 3) {
                    sb2.append("\"");
                    sb2.append(entry.getKey());
                    sb2.append("\" tid=");
                    sb2.append(entry.getValue()[2]);
                    sb2.append(" :\n");
                    sb2.append(entry.getValue()[0]);
                    sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    sb2.append(entry.getValue()[1]);
                    sb2.append("\n\n");
                }
            }
            return am.a(str2, sb2.toString(), sb2.length() * 2);
        }
        al.e("not found trace dump for %s", str3);
        return false;
    }

    private static String a(List<ba> list, long j) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(4096);
            sb2.append("\n>>>>> 以下为anr过程中主线程堆栈记录，可根据堆栈出现次数推测在该堆栈阻塞的时间，出现次数越多对anr贡献越大，越可能是造成anr的原因 >>>>>\n\n>>>>> Thread Stack Traces Records Start >>>>>\n");
            for (int i3 = 0; i3 < list.size(); i3++) {
                ba baVar = list.get(i3);
                sb2.append("Thread name:");
                sb2.append(baVar.f26569a);
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                long j2 = baVar.f26570b - j;
                androidx.compose.foundation.text.o.B(sb2, "Got ", j2 <= 0 ? "before " : "after ", "anr:");
                sb2.append(Math.abs(j2));
                sb2.append("ms\n");
                sb2.append(baVar.c);
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                if (sb2.length() * 2 >= 101376) {
                    break;
                }
            }
            sb2.append("\n<<<<< Thread Stack Traces Records End <<<<<\n");
            return sb2.toString();
        }
        return "main thread stack not enable";
    }

    public final boolean a(boolean z10) {
        boolean zCompareAndSet = this.f26556a.compareAndSet(!z10, z10);
        al.c("tryChangeAnrState to %s, success:%s", Boolean.valueOf(z10), Boolean.valueOf(zCompareAndSet));
        return zCompareAndSet;
    }

    public final void a(long j, String str) {
        ActivityManager.ProcessErrorStateInfo processErrorStateInfoA;
        List<ba> listC;
        try {
            al.c("anr time:%s", Long.valueOf(j));
            synchronized (this.j) {
                try {
                    if (this.f26564m != null) {
                        al.c("Disable record main stack trace.", new Object[0]);
                        this.f26564m.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            String strA = ap.a(Looper.getMainLooper().getThread());
            Map<String, String> mapA = ap.a(this.c.f26383R, at.f26512h);
            if (this.c.a()) {
                boolean z10 = ab.o() || ab.p();
                al.c("isAnrCrashDevice:%s", Boolean.valueOf(z10));
                if (!z10) {
                    processErrorStateInfoA = az.a(this.f26557b, 21000L);
                } else {
                    processErrorStateInfoA = az.a(this.f26557b, 0L);
                }
            } else {
                processErrorStateInfoA = az.a(this.f26557b, 0L);
            }
            if (processErrorStateInfoA == null) {
                al.c("proc state is invisible or not my proc!", new Object[0]);
                a(false);
                return;
            }
            ax axVar = new ax();
            axVar.c = j;
            axVar.f26549a = processErrorStateInfoA.processName;
            axVar.f26553f = processErrorStateInfoA.shortMsg;
            axVar.f26552e = processErrorStateInfoA.longMsg;
            axVar.f26550b = mapA;
            axVar.f26554g = strA;
            if (TextUtils.isEmpty(strA)) {
                axVar.f26554g = "main stack is null , some error may be encountered.";
            }
            Long lValueOf = Long.valueOf(axVar.c);
            String str2 = axVar.f26551d;
            String str3 = axVar.f26549a;
            String str4 = axVar.f26554g;
            String str5 = axVar.f26553f;
            String str6 = axVar.f26552e;
            Map<String, String> map = axVar.f26550b;
            al.c("anr time:%d\ntrace file:%s\nproc:%s\nmain stack:%s\nshort msg:%s\nlong msg:%s\n threads:%d", lValueOf, str2, str3, str4, str5, str6, Integer.valueOf(map == null ? 0 : map.size()));
            al.a("found visible anr , start to upload!", new Object[0]);
            al.c("trace file:%s", str);
            if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                File file = new File(this.f26559e, "bugly_trace_" + j + ".txt");
                al.c("trace file exists", new Object[0]);
                if (str.startsWith("/data/anr/")) {
                    al.a("backup trace isOK:%s", Boolean.valueOf(a(str, file.getAbsolutePath(), axVar.f26549a)));
                } else {
                    al.a("trace file rename :%s", Boolean.valueOf(new File(str).renameTo(file)));
                }
                synchronized (this.j) {
                    try {
                        bg bgVar = this.f26564m;
                        listC = bgVar != null ? bgVar.f26593a.c() : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (listC != null) {
                    String strA2 = a(listC, j);
                    al.c("save main stack trace", new Object[0]);
                    am.a(file, strA2, 2147483647L, true);
                }
                axVar.f26551d = file.getAbsolutePath();
            } else {
                al.c("trace file is null or not exists, just ignore", new Object[0]);
            }
            CrashDetailBean crashDetailBeanA = a(axVar);
            at.a().a(crashDetailBeanA);
            if (crashDetailBeanA.f26306a >= 0) {
                al.a("backup anr record success!", new Object[0]);
            } else {
                al.d("backup anr record fail!", new Object[0]);
            }
            as.a("ANR", ap.a(j), axVar.f26549a, "main", axVar.f26554g, crashDetailBeanA);
            if (!this.f26562i.a(crashDetailBeanA, !ab.r())) {
                this.f26562i.b(crashDetailBeanA, true);
            }
            this.f26562i.a(crashDetailBeanA);
            synchronized (this.j) {
                try {
                    if (this.f26564m != null) {
                        al.c("Finish anr process.", new Object[0]);
                        this.f26564m.d();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            a(false);
        } catch (Throwable th4) {
            try {
                al.b(th4);
            } finally {
                a(false);
            }
        }
    }

    public final boolean a(long j) {
        if (Math.abs(j - this.f26566o) < OkHttpUtils.DEFAULT_MILLISECONDS) {
            al.d("should not process ANR too Fre in %dms", Integer.valueOf(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL));
            return true;
        }
        this.f26566o = j;
        return false;
    }

    public static /* synthetic */ void a(ay ayVar) {
        long jCurrentTimeMillis = (System.currentTimeMillis() + at.j) - ap.b();
        am.a(ayVar.f26559e, "bugly_trace_", ".txt", jCurrentTimeMillis);
        am.a(ayVar.f26559e, "manual_bugly_trace_", ".txt", jCurrentTimeMillis);
        am.a(ayVar.f26559e, "main_stack_record_", ".txt", jCurrentTimeMillis);
        am.a(ayVar.f26559e, "main_stack_record_", ".txt.merged", jCurrentTimeMillis);
    }
}
