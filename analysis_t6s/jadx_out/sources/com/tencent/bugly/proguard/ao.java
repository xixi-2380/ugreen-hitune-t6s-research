package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.google.android.exoplayer2.AbstractC1141j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f26468a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f26469b = true;
    private static SimpleDateFormat c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f26470d = 30720;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static StringBuilder f26471e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static StringBuilder f26472f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f26473g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f26474h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f26475i = null;
    private static String j = null;
    private static Context k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f26476l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f26477m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f26478n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static ExecutorService f26479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f26480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f26481q = new Object();

    static {
        try {
            c = new SimpleDateFormat("MM-dd HH:mm:ss");
        } catch (Throwable th) {
            al.b(th.getCause());
        }
    }

    public static synchronized void a(Context context) {
        if (f26477m || context == null || !f26469b) {
            return;
        }
        try {
            f26479o = Executors.newSingleThreadExecutor();
            f26472f = new StringBuilder(0);
            f26471e = new StringBuilder(0);
            k = context;
            f26475i = aa.a(context).f26395d;
            j = "";
            f26476l = k.getFilesDir().getPath() + "/buglylog_" + f26475i + "_" + j + ".txt";
            f26480p = Process.myPid();
        } catch (Throwable unused) {
        }
        f26477m = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(String str, String str2, String str3) {
        InterfaceC1423q interfaceC1423q;
        try {
            aa aaVarB = aa.b();
            if (aaVarB == null || (interfaceC1423q = aaVarB.f26379N) == null) {
                return false;
            }
            return interfaceC1423q.appendLogToNative(str, str2, str3);
        } catch (Throwable th) {
            if (al.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void e(String str, String str2, String str3) {
        if (f26468a) {
            f(str, str2, str3);
        } else {
            g(str, str2, str3);
        }
    }

    private static synchronized void f(String str, String str2, String str3) {
        String strA = a(str, str2, str3, Process.myTid());
        synchronized (f26481q) {
            try {
                f26472f.append(strA);
                if (f26472f.length() >= f26470d) {
                    StringBuilder sb2 = f26472f;
                    f26472f = sb2.delete(0, sb2.indexOf("\u0001\r\n") + 1);
                }
            } catch (Throwable th) {
                try {
                    if (!al.b(th)) {
                        th.printStackTrace();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private static synchronized void g(String str, String str2, String str3) {
        String strA = a(str, str2, str3, Process.myTid());
        try {
            synchronized (f26481q) {
                try {
                    f26472f.append(strA);
                    if (f26472f.length() <= f26470d) {
                        return;
                    }
                    if (f26473g) {
                        return;
                    }
                    f26473g = true;
                    a aVar = f26474h;
                    if (aVar == null) {
                        f26474h = new a(f26476l);
                    } else {
                        File file = aVar.f26483b;
                        if (file == null || file.length() + ((long) f26472f.length()) > f26474h.c) {
                            f26474h.a();
                        }
                    }
                    if (f26474h.a(f26472f.toString())) {
                        f26472f.setLength(0);
                        f26473g = false;
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String b() {
        InterfaceC1423q interfaceC1423q;
        try {
            aa aaVarB = aa.b();
            if (aaVarB == null || (interfaceC1423q = aaVarB.f26379N) == null) {
                return null;
            }
            return interfaceC1423q.getLogFromNative();
        } catch (Throwable th) {
            if (al.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    private static byte[] c() {
        File file;
        if (!f26469b) {
            return null;
        }
        if (f26478n) {
            al.a("[LogUtil] Get user log from native.", new Object[0]);
            String strB = b();
            if (strB != null) {
                al.a("[LogUtil] Got user log from native: %d bytes", Integer.valueOf(strB.length()));
                return ap.a(strB, "BuglyNativeLog.txt");
            }
        }
        StringBuilder sb2 = new StringBuilder();
        synchronized (f26481q) {
            try {
                a aVar = f26474h;
                if (aVar != null && aVar.f26482a && (file = aVar.f26483b) != null && file.length() > 0) {
                    sb2.append(ap.a(f26474h.f26483b, 30720, true));
                }
                StringBuilder sb3 = f26472f;
                if (sb3 != null && sb3.length() > 0) {
                    sb2.append(f26472f.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ap.a(sb2.toString(), "BuglyLog.txt");
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f26482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        File f26483b;
        long c = 30720;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f26484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f26485e;

        public a(String str) {
            if (str == null || str.equals("")) {
                return;
            }
            this.f26484d = str;
            this.f26482a = a();
        }

        public final boolean a() {
            try {
                File file = new File(this.f26484d);
                this.f26483b = file;
                if (file.exists() && !this.f26483b.delete()) {
                    this.f26482a = false;
                    return false;
                }
                if (this.f26483b.createNewFile()) {
                    return true;
                }
                this.f26482a = false;
                return false;
            } catch (Throwable th) {
                al.a(th);
                this.f26482a = false;
                return false;
            }
        }

        public final boolean a(String str) {
            if (!this.f26482a) {
                return false;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.f26483b, true);
                try {
                    byte[] bytes = str.getBytes("UTF-8");
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    this.f26485e += (long) bytes.length;
                    this.f26482a = true;
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    return true;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        al.a(th);
                        this.f26482a = false;
                        return false;
                    } finally {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static void a(int i3) {
        synchronized (f26481q) {
            try {
                f26470d = i3;
                if (i3 < 0) {
                    f26470d = 0;
                } else if (i3 > 30720) {
                    f26470d = 30720;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (th == null) {
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        a(str, str2, message + '\n' + ap.b(th));
    }

    public static synchronized void a(String str, String str2, String str3) {
        if (f26477m && f26469b) {
            try {
                if (f26478n) {
                    f26479o.execute(new N(str, str2, str3, 0));
                } else {
                    f26479o.execute(new N(str, str2, str3, 1));
                }
            } catch (Exception e10) {
                al.b(e10);
            }
        }
    }

    private static String a(String str, String str2, String str3, long j2) {
        String string;
        f26471e.setLength(0);
        if (str3.length() > 30720) {
            str3 = AbstractC1141j.l(1, str3.length() - 30720, str3);
        }
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = c;
        if (simpleDateFormat != null) {
            string = simpleDateFormat.format(date);
        } else {
            string = date.toString();
        }
        StringBuilder sb2 = f26471e;
        sb2.append(string);
        sb2.append(" ");
        sb2.append(f26480p);
        sb2.append(" ");
        sb2.append(j2);
        D0.c.C(sb2, " ", str, " ", str2);
        androidx.compose.foundation.text.o.B(sb2, ": ", str3, "\u0001\r\n");
        return f26471e.toString();
    }

    public static byte[] a() {
        if (f26468a) {
            if (f26469b) {
                return ap.a(f26472f.toString(), "BuglyLog.txt");
            }
            return null;
        }
        return c();
    }
}
