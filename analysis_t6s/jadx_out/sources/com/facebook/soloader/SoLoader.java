package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SoLoader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static w2.c f20404b;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f20412m;
    public static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Context f20405d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile u[] f20406e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f20407f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static A3.c f20408g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set f20409h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f20410i = new HashMap();
    public static final Set j = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final HashMap k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f20411l = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f20413n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static OpenSourceMergedSoMapping f20414o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f20403a = true;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class WrongAbiError extends UnsatisfiedLinkError {
        public WrongAbiError(Throwable th, String str) {
            super(androidx.compose.foundation.text.o.u(new StringBuilder("APK was built for a different platform. Supported ABIs: "), Arrays.toString(SysUtil$MarshmallowSysdeps.getSupportedAbis()), " error: ", str));
            initCause(th);
        }
    }

    public static void a(int i3, ArrayList arrayList) {
        a aVar = new a(f20405d, i3);
        r.b("Adding application source: " + aVar.toString());
        arrayList.add(0, aVar);
    }

    public static void b(ArrayList arrayList) {
        String strO = SysUtil$MarshmallowSysdeps.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str = System.getenv("LD_LIBRARY_PATH");
        if (str != null && !str.equals("")) {
            strO = androidx.compose.foundation.text.o.o(str, ":", strO);
        }
        for (String str2 : new HashSet(Arrays.asList(strO.split(":")))) {
            r.b("adding system library source: " + str2);
            arrayList.add(new e(new File(str2), 2));
        }
    }

    public static void c(String str, String str2, int i3, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f20406e == null) {
                Log.e("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z10 = true;
            } else {
                z10 = false;
            }
            if (f20403a) {
                if (str2 != null) {
                    Api18TraceUtils.a("SoLoader.loadLibrary[", str2, "]");
                }
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (u uVar : f20406e) {
                            if (q(uVar, str, i3, threadPolicy)) {
                                c.readLock().unlock();
                                if (f20403a) {
                                    if (str2 != null) {
                                        Trace.endSection();
                                    }
                                    Trace.endSection();
                                }
                                if (z10) {
                                    StrictMode.setThreadPolicy(threadPolicy);
                                    return;
                                }
                                return;
                            }
                        }
                        throw SoLoaderDSONotFoundError.create(str, f20405d, f20406e);
                    } catch (IOException e10) {
                        SoLoaderULError soLoaderULError = new SoLoaderULError(str, e10.toString());
                        soLoaderULError.initCause(e10);
                        throw soLoaderULError;
                    }
                } catch (Throwable th) {
                    c.readLock().unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                if (f20403a) {
                    if (str2 != null) {
                        Trace.endSection();
                    }
                    Trace.endSection();
                }
                if (z10) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            c.readLock().unlock();
            throw th3;
        }
    }

    public static int d(Context context) {
        int i3 = f20413n;
        if (i3 != 0) {
            return i3;
        }
        int i10 = 1;
        if (context == null) {
            r.b("context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i11 = applicationInfo.flags;
        if ((i11 & 1) != 0) {
            i10 = (i11 & 128) != 0 ? 3 : 2;
        }
        r.b("ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i10);
        return i10;
    }

    public static synchronized A.n e() {
        A3.c cVar;
        cVar = f20408g;
        return cVar == null ? null : cVar.a();
    }

    public static void f(int i3, Context context) {
        if (k()) {
            Log.w("SoLoader", "SoLoader already initialized");
            return;
        }
        Log.w("SoLoader", "Initializing SoLoader: " + i3);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean zH = h(context);
            f20411l = zH;
            if (zH) {
                int iD = d(context);
                f20413n = iD;
                if ((i3 & 128) == 0) {
                    if (iD == 2 || (context != null && (context.getApplicationInfo().flags & ClientDefaults.MAX_MSG_SIZE) == 0)) {
                        i3 |= 8;
                    }
                }
                i(i3, context);
                j(i3, context);
                r.h("SoLoader", "Init SoLoader delegate");
                p289y3.a.C(new b3.s(16));
            } else {
                g();
                r.h("SoLoader", "Init System Loader delegate");
                p289y3.a.C(new p206q2.a(27));
            }
            Log.w("SoLoader", "SoLoader initialized: " + i3);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    public static void g() {
        if (f20406e != null) {
            return;
        }
        c.writeLock().lock();
        try {
            if (f20406e == null) {
                f20406e = new u[0];
            }
        } finally {
            c.writeLock().unlock();
        }
    }

    public static boolean h(Context context) {
        String packageName;
        if (f20414o != null) {
            return true;
        }
        Bundle bundle = null;
        try {
            packageName = context.getPackageName();
            try {
                bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            } catch (Exception e10) {
                e = e10;
                Log.w("SoLoader", "Unexpected issue with package manager (" + packageName + ")", e);
            }
        } catch (Exception e11) {
            e = e11;
            packageName = null;
        }
        return bundle == null || bundle.getBoolean("com.facebook.soloader.enabled", true);
    }

    public static synchronized void i(int i3, Context context) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    Log.w("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                } else {
                    context = applicationContext;
                }
                f20405d = context;
                f20408g = new A3.c(context, (i3 & 2048) != 0 ? 1 : 0);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f20404b != null) {
            return;
        }
        f20404b = new w2.c(new p031c5.e());
    }

    public static void init(Context context, int i3) throws IOException {
        f(i3, context);
    }

    public static void j(int i3, Context context) {
        int i10;
        int i11;
        ReentrantReadWriteLock.WriteLock writeLock;
        if (f20406e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f20406e != null) {
                writeLock = reentrantReadWriteLock.writeLock();
            } else {
                f20412m = i3;
                ArrayList arrayList = new ArrayList();
                boolean z10 = (i3 & 512) != 0;
                boolean z11 = (i3 & 1024) != 0;
                if (z10) {
                    w wVar = new w();
                    r.b("adding systemLoadWrapper source: " + wVar);
                    arrayList.add(0, wVar);
                } else if (z11) {
                    b(arrayList);
                    d dVar = new d();
                    dVar.f20421a = null;
                    dVar.f20422b = null;
                    arrayList.add(0, dVar);
                } else {
                    b(arrayList);
                    if (context != null) {
                        if ((i3 & 1) != 0) {
                            int i12 = f20413n;
                            if (i12 != 1) {
                                if (i12 != 2 && i12 != 3) {
                                    throw new RuntimeException("Unsupported app type, we should not reach here");
                                }
                                i11 = 1;
                            } else {
                                i11 = 0;
                            }
                            a(i11, arrayList);
                            r.b("Adding exo package source: lib-main");
                            arrayList.add(0, new l(context, "lib-main", true));
                        } else {
                            if (f20413n == 2 || (context.getApplicationInfo().flags & ClientDefaults.MAX_MSG_SIZE) == 0) {
                                c cVar = new c(context);
                                r.b("validating/adding directApk source: " + cVar.toString());
                                if (!cVar.c.isEmpty()) {
                                    arrayList.add(0, cVar);
                                }
                            }
                            int i13 = f20413n;
                            if (i13 != 1) {
                                if (i13 != 2 && i13 != 3) {
                                    throw new RuntimeException("Unsupported app type, we should not reach here");
                                }
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            a(i10, arrayList);
                            boolean z12 = (i3 & 4096) != 0;
                            if ((f20412m & 8) == 0) {
                                arrayList.add(0, new b(context, "lib-main", !z12));
                            }
                        }
                    }
                }
                u[] uVarArr = (u[]) arrayList.toArray(new u[arrayList.size()]);
                reentrantReadWriteLock.writeLock().lock();
                try {
                    int i14 = f20412m;
                    int i15 = (i14 & 2) == 0 ? 0 : 1;
                    if ((i14 & 256) != 0) {
                        i15 |= 4;
                    }
                    if ((i14 & 128) == 0) {
                        i15 |= 8;
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                    int length = uVarArr.length;
                    while (true) {
                        int i16 = length - 1;
                        if (length <= 0) {
                            break;
                        }
                        String str = "Preparing SO source: " + uVarArr[i16];
                        if (r.f(4, "SoLoader")) {
                            Log.i("SoLoader", str);
                        }
                        boolean z13 = f20403a;
                        if (z13) {
                            Api18TraceUtils.a("SoLoader", "_", uVarArr[i16].getClass().getSimpleName());
                        }
                        uVarArr[i16].d(i15);
                        if (z13) {
                            Trace.endSection();
                        }
                        length = i16;
                    }
                    f20406e = uVarArr;
                    f20407f.getAndIncrement();
                    String str2 = "init finish: " + f20406e.length + " SO sources prepared";
                    if (r.f(4, "SoLoader")) {
                        Log.i("SoLoader", str2);
                    }
                    writeLock = c.writeLock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            writeLock.unlock();
        } catch (Throwable th2) {
            c.writeLock().unlock();
            throw th2;
        }
    }

    public static boolean k() {
        if (f20406e != null) {
            return true;
        }
        c.readLock().lock();
        try {
            return f20406e != null;
        } finally {
            c.readLock().unlock();
        }
    }

    public static void l(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = p300z3.b.f39490a;
        p300z3.a[] aVarArr = (p300z3.a[]) atomicReference.get();
        if (aVarArr != null && aVarArr.length > 0) {
            p300z3.a aVar = aVarArr[0];
            throw null;
        }
        try {
            p(str, null, null, i3 | 1, threadPolicy);
            p300z3.a[] aVarArr2 = (p300z3.a[]) atomicReference.get();
            if (aVarArr2 == null || aVarArr2.length <= 0) {
                return;
            }
            p300z3.a aVar2 = aVarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p300z3.a[] aVarArr3 = (p300z3.a[]) p300z3.b.f39490a.get();
                if (aVarArr3 == null || aVarArr3.length <= 0) {
                    throw th2;
                }
                p300z3.a aVar3 = aVarArr3[0];
                throw null;
            }
        }
    }

    public static void m(String str) {
        if (f20411l) {
            n(0, str);
        } else {
            p289y3.a.L(str);
        }
    }

    public static boolean n(int i3, String str) {
        Boolean boolValueOf;
        if (f20406e == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = c;
            reentrantReadWriteLock.readLock().lock();
            try {
                if (f20406e == null) {
                    if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                        synchronized (SoLoader.class) {
                            try {
                                boolean zContains = f20409h.contains(str);
                                boolean z10 = !zContains;
                                if (!zContains) {
                                    System.loadLibrary(str);
                                }
                                boolValueOf = Boolean.valueOf(z10);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                    } else if (!k()) {
                        throw new IllegalStateException("SoLoader.init() not yet called");
                    }
                }
                reentrantReadWriteLock.readLock().unlock();
                boolValueOf = null;
            } catch (Throwable th2) {
                c.readLock().unlock();
                throw th2;
            }
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        if (!f20411l) {
            return p289y3.a.L(str);
        }
        if (f20413n != 2) {
        }
        OpenSourceMergedSoMapping openSourceMergedSoMapping = f20414o;
        String strMapLibName = openSourceMergedSoMapping != null ? openSourceMergedSoMapping.mapLibName(str) : null;
        String str2 = strMapLibName != null ? strMapLibName : str;
        AtomicReference atomicReference = p300z3.b.f39490a;
        p300z3.a[] aVarArr = (p300z3.a[]) atomicReference.get();
        if (aVarArr != null && aVarArr.length > 0) {
            p300z3.a aVar = aVarArr[0];
            throw null;
        }
        try {
            boolean zO = o(i3, System.mapLibraryName(str2), str, strMapLibName);
            p300z3.a[] aVarArr2 = (p300z3.a[]) atomicReference.get();
            if (aVarArr2 == null || aVarArr2.length <= 0) {
                return zO;
            }
            p300z3.a aVar2 = aVarArr2[0];
            throw null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                p300z3.a[] aVarArr3 = (p300z3.a[]) p300z3.b.f39490a.get();
                if (aVarArr3 == null || aVarArr3.length <= 0) {
                    throw th4;
                }
                p300z3.a aVar3 = aVarArr3[0];
                throw null;
            }
        }
    }

    public static boolean o(int i3, String str, String str2, String str3) {
        A.n nVarE = null;
        while (true) {
            try {
                return p(str, str2, str3, i3, null);
            } catch (UnsatisfiedLinkError e10) {
                StringBuilder sbS = D0.c.s("Running a recovery step for ", str, " due to ");
                sbS.append(e10.toString());
                Log.w("SoLoader", sbS.toString());
                ReentrantReadWriteLock reentrantReadWriteLock = c;
                reentrantReadWriteLock.writeLock().lock();
                if (nVarE == null) {
                    try {
                        try {
                            nVarE = e();
                            if (nVarE == null) {
                                Log.w("SoLoader", "No recovery strategy");
                                throw e10;
                            }
                        } catch (Throwable th) {
                            reentrantReadWriteLock.writeLock().unlock();
                            throw th;
                        }
                    } catch (NoBaseApkException e11) {
                        Log.e("SoLoader", "Base APK not found during recovery", e11);
                        throw e11;
                    } catch (Exception e12) {
                        Log.e("SoLoader", "Got an exception during recovery, will throw the initial error instead", e12);
                        throw e10;
                    }
                }
                if (!r(e10, nVarE)) {
                    reentrantReadWriteLock.writeLock().unlock();
                    Log.w("SoLoader", "Failed to recover");
                    throw e10;
                }
                f20407f.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
    }

    public static boolean p(String str, String str2, String str3, int i3, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        Object obj;
        Object obj2;
        if (TextUtils.isEmpty(str2) || !j.contains(str2)) {
            Set set = f20409h;
            if (!set.contains(str) || str3 != null) {
                synchronized (SoLoader.class) {
                    try {
                        if (!set.contains(str)) {
                            z10 = false;
                        } else {
                            if (str3 == null) {
                                return false;
                            }
                            z10 = true;
                        }
                        HashMap map = f20410i;
                        if (map.containsKey(str)) {
                            obj = map.get(str);
                        } else {
                            Object obj3 = new Object();
                            map.put(str, obj3);
                            obj = obj3;
                        }
                        HashMap map2 = k;
                        if (map2.containsKey(str2)) {
                            obj2 = map2.get(str2);
                        } else {
                            Object obj4 = new Object();
                            map2.put(str2, obj4);
                            obj2 = obj4;
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = c;
                        reentrantReadWriteLock.readLock().lock();
                        try {
                            synchronized (obj) {
                                if (!z10) {
                                    if (set.contains(str)) {
                                        if (str3 == null) {
                                            reentrantReadWriteLock.readLock().unlock();
                                            return false;
                                        }
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        try {
                                            r.b("About to load: " + str);
                                            c(str, str2, i3, threadPolicy);
                                            r.b("Loaded: " + str);
                                            set.add(str);
                                        } catch (UnsatisfiedLinkError e10) {
                                            String message = e10.getMessage();
                                            if (message == null || !message.contains("unexpected e_machine:")) {
                                                throw e10;
                                            }
                                            throw new WrongAbiError(e10, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                        }
                                    }
                                }
                                synchronized (obj2) {
                                    if ((i3 & 16) == 0 && str3 != null) {
                                        try {
                                            if (TextUtils.isEmpty(str2) || !j.contains(str2)) {
                                                boolean z11 = f20403a;
                                                if (z11 && f20414o == null) {
                                                    Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                                }
                                                try {
                                                    try {
                                                        r.b("About to invoke JNI_OnLoad for merged library " + str2 + ", which was merged into " + str);
                                                        OpenSourceMergedSoMapping openSourceMergedSoMapping = f20414o;
                                                        if (openSourceMergedSoMapping == null) {
                                                            throw new IllegalArgumentException(D0.c.k("Unknown library: ", str2));
                                                        }
                                                        openSourceMergedSoMapping.invokeJniOnload(str2);
                                                        j.add(str2);
                                                        if (z11 && f20414o == null) {
                                                            Trace.endSection();
                                                        }
                                                    } catch (Throwable th) {
                                                        if (!f20403a || f20414o != null) {
                                                            throw th;
                                                        }
                                                        Trace.endSection();
                                                        throw th;
                                                    }
                                                } catch (UnsatisfiedLinkError e11) {
                                                    throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e11);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                return !z10;
                            }
                        } catch (Throwable th3) {
                            c.readLock().unlock();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        return false;
    }

    public static boolean q(u uVar, String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = p300z3.b.f39490a;
        p300z3.a[] aVarArr = (p300z3.a[]) atomicReference.get();
        if (aVarArr != null && aVarArr.length > 0) {
            p300z3.a aVar = aVarArr[0];
            throw null;
        }
        try {
            boolean z10 = uVar.c(str, i3, threadPolicy) != 0;
            p300z3.a[] aVarArr2 = (p300z3.a[]) atomicReference.get();
            if (aVarArr2 == null || aVarArr2.length <= 0) {
                return z10;
            }
            p300z3.a aVar2 = aVarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p300z3.a[] aVarArr3 = (p300z3.a[]) p300z3.b.f39490a.get();
                if (aVarArr3 == null || aVarArr3.length <= 0) {
                    throw th2;
                }
                p300z3.a aVar3 = aVarArr3[0];
                throw null;
            }
        }
    }

    public static boolean r(UnsatisfiedLinkError unsatisfiedLinkError, A3.d dVar) {
        AtomicReference atomicReference = p300z3.b.f39490a;
        p300z3.a[] aVarArr = (p300z3.a[]) atomicReference.get();
        if (aVarArr != null && aVarArr.length > 0) {
            p300z3.a aVar = aVarArr[0];
            throw null;
        }
        try {
            boolean zO = dVar.o(unsatisfiedLinkError, f20406e);
            p300z3.a[] aVarArr2 = (p300z3.a[]) atomicReference.get();
            if (aVarArr2 == null || aVarArr2.length <= 0) {
                return zO;
            }
            p300z3.a aVar2 = aVarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p300z3.a[] aVarArr3 = (p300z3.a[]) p300z3.b.f39490a.get();
                if (aVarArr3 == null || aVarArr3.length <= 0) {
                    throw th2;
                }
                p300z3.a aVar3 = aVarArr3[0];
                throw null;
            }
        }
    }
}
