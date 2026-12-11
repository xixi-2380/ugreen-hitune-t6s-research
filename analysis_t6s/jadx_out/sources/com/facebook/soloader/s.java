package com.facebook.soloader;

import android.os.StrictMode;
import android.os.Trace;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f20442a;

    static {
        new ReentrantReadWriteLock();
        f20442a = new HashSet<String>() { // from class: com.facebook.soloader.NativeDeps$1
            {
                add("libEGL.so");
                add("libGLESv2.so");
                add("libGLESv3.so");
                add("libOpenSLES.so");
                add("libandroid.so");
                add("libc.so");
                add("libdl.so");
                add("libjnigraphics.so");
                add("liblog.so");
                add("libm.so");
                add("libstdc++.so");
                add("libz.so");
            }
        };
    }

    public static String[] a(String str, g gVar) {
        boolean z10 = SoLoader.f20403a;
        if (z10) {
            Api18TraceUtils.a("soloader.NativeDeps.getDependencies[", str, "]");
        }
        AtomicReference atomicReference = p300z3.b.f39490a;
        p300z3.a[] aVarArr = (p300z3.a[]) atomicReference.get();
        if (aVarArr != null && aVarArr.length > 0) {
            p300z3.a aVar = aVarArr[0];
            throw null;
        }
        try {
            try {
                String[] strArrC = r.c(gVar);
                p300z3.a[] aVarArr2 = (p300z3.a[]) atomicReference.get();
                if (aVarArr2 != null && aVarArr2.length > 0) {
                    p300z3.a aVar2 = aVarArr2[0];
                    throw null;
                }
                if (z10) {
                    Trace.endSection();
                }
                return strArrC;
            } catch (MinElf$ElfError e10) {
                throw r.a(str, e10);
            } catch (Error e11) {
                throw e11;
            } catch (RuntimeException e12) {
                throw e12;
            }
        } catch (Throwable th) {
            p300z3.a[] aVarArr3 = (p300z3.a[]) p300z3.b.f39490a.get();
            if (aVarArr3 != null && aVarArr3.length > 0) {
                p300z3.a aVar3 = aVarArr3[0];
                throw null;
            }
            if (SoLoader.f20403a) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public static void b(String str, h hVar, int i3, StrictMode.ThreadPolicy threadPolicy) {
        String[] strArrA = a(str, hVar);
        StringBuilder sbS = D0.c.s("Loading ", str, "'s dependencies: ");
        sbS.append(Arrays.toString(strArrA));
        r.b(sbS.toString());
        for (String str2 : strArrA) {
            if (!str2.startsWith("/") && !f20442a.contains(str2)) {
                SoLoader.l(str2, i3, threadPolicy);
            }
        }
    }
}
