package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class av implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f26541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f26542i = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f26543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final as f26544b;
    protected final ac c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final aa f26545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Thread.UncaughtExceptionHandler f26546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Thread.UncaughtExceptionHandler f26547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f26548g = false;
    private int j;

    public av(Context context, as asVar, ac acVar, aa aaVar) {
        this.f26543a = context;
        this.f26544b = asVar;
        this.c = acVar;
        this.f26545d = aaVar;
    }

    private static void c() {
        al.e("current process die", new Object[0]);
        Process.killProcess(Process.myPid());
        System.exit(1);
    }

    public final synchronized void a() {
        if (this.j >= 10) {
            al.a("java crash handler over %d, no need set.", 10);
            return;
        }
        this.f26548g = true;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            if (av.class.getName().equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                return;
            }
            if ("com.android.internal.os.RuntimeInit$UncaughtHandler".equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                al.a("backup system java handler: %s", defaultUncaughtExceptionHandler.toString());
                this.f26547f = defaultUncaughtExceptionHandler;
                this.f26546e = defaultUncaughtExceptionHandler;
            } else {
                al.a("backup java handler: %s", defaultUncaughtExceptionHandler.toString());
                this.f26546e = defaultUncaughtExceptionHandler;
            }
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.j++;
        al.a("registered java monitor: %s", toString());
    }

    public final synchronized void b() {
        this.f26548g = false;
        al.a("close java monitor!", new Object[0]);
        if ("bugly".equals(Thread.getDefaultUncaughtExceptionHandler().getClass().getName())) {
            al.a("Java monitor to unregister: %s", toString());
            Thread.setDefaultUncaughtExceptionHandler(this.f26546e);
            this.j--;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        synchronized (f26542i) {
            a(thread, th, true, null, null, this.f26545d.f26382Q);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0106  */
    /* JADX WARN: Code duplicated, block: B:35:0x010f A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:24:0x00fc, B:31:0x0109, B:35:0x010f, B:37:0x011d, B:38:0x011f), top: B:42:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:37:0x011d A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:24:0x00fc, B:31:0x0109, B:35:0x010f, B:37:0x011d, B:38:0x011f), top: B:42:0x00fc }] */
    private CrashDetailBean b(Thread thread, Throwable th, boolean z10, String str, byte[] bArr, boolean z11) {
        boolean z12;
        boolean z13 = false;
        if (th == null) {
            al.d("We can do nothing with a null throwable.", new Object[0]);
            return null;
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f26320r = System.currentTimeMillis();
        crashDetailBean.f26283C = ab.j();
        crashDetailBean.f26284D = ab.f();
        crashDetailBean.f26285E = ab.l();
        crashDetailBean.f26286F = this.f26545d.k();
        crashDetailBean.f26287G = this.f26545d.j();
        crashDetailBean.f26288H = this.f26545d.l();
        if (!z10 && aa.B() >= 31) {
            crashDetailBean.f26289I = 0L;
        } else {
            crashDetailBean.f26289I = ab.b(this.f26543a);
        }
        crashDetailBean.f26290J = ab.g();
        crashDetailBean.f26291K = ab.h();
        byte[] bArrA = ao.a();
        crashDetailBean.f26325y = bArrA;
        al.a("user log size:%d", Integer.valueOf(bArrA == null ? 0 : bArrA.length));
        crashDetailBean.f26307b = z10 ? 0 : 2;
        crashDetailBean.f26309e = this.f26545d.g();
        aa aaVar = this.f26545d;
        crashDetailBean.f26310f = aaVar.f26404o;
        crashDetailBean.f26311g = aaVar.q();
        crashDetailBean.f26315m = this.f26545d.f();
        crashDetailBean.f26326z = ap.a(z11, at.f26512h);
        crashDetailBean.f26281A = this.f26545d.f26395d;
        crashDetailBean.f26282B = thread.getName() + "(" + thread.getId() + ")";
        crashDetailBean.f26292L = this.f26545d.s();
        crashDetailBean.f26312h = this.f26545d.p();
        crashDetailBean.f26313i = this.f26545d.A();
        aa aaVar2 = this.f26545d;
        crashDetailBean.f26297Q = aaVar2.f26390a;
        crashDetailBean.f26298R = aaVar2.a();
        a(crashDetailBean, th, z10);
        if (!z10) {
            if (str != null) {
                try {
                    if (str.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (bArr != null && bArr.length > 0) {
                        z13 = true;
                    }
                    if (z12) {
                        HashMap map = new HashMap(1);
                        crashDetailBean.f26299S = map;
                        map.put("UserData", str);
                    }
                    if (z13) {
                        crashDetailBean.f26304Y = bArr;
                    }
                } catch (Throwable th2) {
                    al.e("handle crash error %s", th2.toString());
                    return crashDetailBean;
                }
            } else {
                z12 = false;
                if (bArr != null) {
                    z13 = true;
                }
                if (z12) {
                    HashMap map2 = new HashMap(1);
                    crashDetailBean.f26299S = map2;
                    map2.put("UserData", str);
                }
                if (z13) {
                    crashDetailBean.f26304Y = bArr;
                }
            }
        }
        crashDetailBean.f26301U = this.f26545d.z();
        aa aaVar3 = this.f26545d;
        crashDetailBean.V = aaVar3.x;
        crashDetailBean.f26302W = aaVar3.t();
        crashDetailBean.f26303X = this.f26545d.y();
        return crashDetailBean;
    }

    private static void a(CrashDetailBean crashDetailBean, Throwable th, boolean z10) {
        String strA;
        String name = th.getClass().getName();
        String strA2 = a(th);
        al.e("stack frame :%d, has cause %b", Integer.valueOf(th.getStackTrace().length), Boolean.valueOf(th.getCause() != null));
        String str = "";
        String string = th.getStackTrace().length > 0 ? th.getStackTrace()[0].toString() : "";
        Throwable cause = th;
        while (cause != null && cause.getCause() != null) {
            cause = cause.getCause();
        }
        if (cause != null && cause != th) {
            crashDetailBean.f26316n = cause.getClass().getName();
            crashDetailBean.f26317o = a(cause);
            if (cause.getStackTrace().length > 0) {
                crashDetailBean.f26318p = cause.getStackTrace()[0].toString();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(name);
            sb2.append(":");
            sb2.append(strA2);
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append(string);
            sb2.append("\n......\nCaused by:\n");
            sb2.append(crashDetailBean.f26316n);
            sb2.append(":");
            sb2.append(crashDetailBean.f26317o);
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            strA = a(cause, at.f26512h);
            sb2.append(strA);
            crashDetailBean.f26319q = sb2.toString();
        } else {
            crashDetailBean.f26316n = name;
            if (at.a().i() && z10) {
                al.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
                str = " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]";
            }
            crashDetailBean.f26317o = androidx.compose.foundation.text.o.m(strA2, str);
            crashDetailBean.f26318p = string;
            strA = a(th, at.f26512h);
            crashDetailBean.f26319q = strA;
        }
        crashDetailBean.f26323u = ap.c(crashDetailBean.f26319q.getBytes());
        crashDetailBean.f26326z.put(crashDetailBean.f26282B, strA);
    }

    private static boolean a(Thread thread) {
        synchronized (f26542i) {
            try {
                if (f26541h != null && thread.getName().equals(f26541h)) {
                    return true;
                }
                f26541h = thread.getName();
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Thread thread, Throwable th, boolean z10, String str, byte[] bArr, boolean z11) {
        if (z10) {
            al.e("Java Crash Happen cause by %s(%d)", thread.getName(), Long.valueOf(thread.getId()));
            if (a(thread)) {
                al.a("this class has handled this exception", new Object[0]);
                if (this.f26547f != null) {
                    al.a("call system handler", new Object[0]);
                    this.f26547f.uncaughtException(thread, th);
                } else {
                    c();
                }
            }
        } else {
            al.e("Java Catch Happen", new Object[0]);
        }
        try {
            if (!this.f26548g) {
                al.c("Java crash handler is disable. Just return.", new Object[0]);
                if (z10) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f26546e;
                    if (uncaughtExceptionHandler != null && a(uncaughtExceptionHandler)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.f26546e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                        return;
                    } else if (this.f26547f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f26547f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                        return;
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                        return;
                    }
                }
                return;
            }
            if (!this.c.b()) {
                al.d("no remote but still store!", new Object[0]);
            }
            if (!this.c.c().f26266f && this.c.b()) {
                al.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                as.a(z10 ? "JAVA_CRASH" : "JAVA_CATCH", ap.a(), this.f26545d.f26395d, thread.getName(), ap.a(th), null);
                if (z10) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f26546e;
                    if (uncaughtExceptionHandler2 != null && a(uncaughtExceptionHandler2)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.f26546e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                        return;
                    } else if (this.f26547f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f26547f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                        return;
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                        return;
                    }
                }
                return;
            }
            CrashDetailBean crashDetailBeanB = b(thread, th, z10, str, bArr, z11);
            if (crashDetailBeanB == null) {
                al.e("pkg crash datas fail!", new Object[0]);
                if (z10) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.f26546e;
                    if (uncaughtExceptionHandler3 != null && a(uncaughtExceptionHandler3)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.f26546e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                        return;
                    } else if (this.f26547f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f26547f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                        return;
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                        return;
                    }
                }
                return;
            }
            as.a(z10 ? "JAVA_CRASH" : "JAVA_CATCH", ap.a(), this.f26545d.f26395d, thread.getName(), ap.a(th), crashDetailBeanB);
            if (!this.f26544b.a(crashDetailBeanB, z10)) {
                this.f26544b.b(crashDetailBeanB, z10);
            }
            if (z10) {
                this.f26544b.a(crashDetailBeanB);
            }
            if (z10) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler4 = this.f26546e;
                if (uncaughtExceptionHandler4 != null && a(uncaughtExceptionHandler4)) {
                    al.e("sys default last handle start!", new Object[0]);
                    this.f26546e.uncaughtException(thread, th);
                    al.e("sys default last handle end!", new Object[0]);
                } else if (this.f26547f != null) {
                    al.e("system handle start!", new Object[0]);
                    this.f26547f.uncaughtException(thread, th);
                    al.e("system handle end!", new Object[0]);
                } else {
                    al.e("crashreport last handle start!", new Object[0]);
                    c();
                    al.e("crashreport last handle end!", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                if (!al.a(th2)) {
                    th2.printStackTrace();
                }
                if (z10) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler5 = this.f26546e;
                    if (uncaughtExceptionHandler5 != null && a(uncaughtExceptionHandler5)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.f26546e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                    } else if (this.f26547f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f26547f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                if (z10) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler6 = this.f26546e;
                    if (uncaughtExceptionHandler6 != null && a(uncaughtExceptionHandler6)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.f26546e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                    } else if (this.f26547f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f26547f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                    }
                }
                throw th3;
            }
        }
    }

    private static boolean a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (uncaughtExceptionHandler == null) {
            return true;
        }
        String name = uncaughtExceptionHandler.getClass().getName();
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            if (name.equals(className) && "uncaughtException".equals(methodName)) {
                return false;
            }
        }
        return true;
    }

    public final synchronized void a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            boolean z10 = strategyBean.f26266f;
            if (z10 != this.f26548g) {
                al.a("java changed to %b", Boolean.valueOf(z10));
                if (strategyBean.f26266f) {
                    a();
                    return;
                }
                b();
            }
        }
    }

    private static String a(Throwable th, int i3) {
        if (th == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            if (th.getStackTrace() != null) {
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    if (i3 > 0 && sb2.length() >= i3) {
                        sb2.append("\n[Stack over limit size :" + i3 + " , has been cutted !]");
                        return sb2.toString();
                    }
                    sb2.append(stackTraceElement.toString());
                    sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
            }
        } catch (Throwable th2) {
            al.e("gen stack error %s", th2.toString());
        }
        return sb2.toString();
    }

    private static String a(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            return "";
        }
        if (message.length() <= 1000) {
            return message;
        }
        return message.substring(0, 1000) + "\n[Message over limit size:1000, has been cutted!]";
    }
}
