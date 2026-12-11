package com.ugreen.fitcloudsdk;

import android.content.Context;
import android.util.Log;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.e f28206a = D.c(L.f35055b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static x0 f28207b;

    public static void a(p210q8.i iVar, Context context, byte[] bArr) {
        kotlin.jvm.internal.h.g(context, "context");
        try {
            x0 x0Var = f28207b;
            boolean z10 = true;
            if (!(x0Var != null && x0Var.isActive())) {
                x0 x0Var2 = f28207b;
                if (x0Var2 != null) {
                    x0Var2.a(null);
                }
                f28207b = D.A(f28206a, m.f35302a, null, new FcPlateManager$doSend$1(context, bArr, iVar, null), 2);
                return;
            }
            StringBuilder sb2 = new StringBuilder("synDialFile isDfuIng()");
            x0 x0Var3 = f28207b;
            if (x0Var3 == null || !x0Var3.isActive()) {
                z10 = false;
            }
            sb2.append(z10);
            Log.d("FcPlateManager", sb2.toString());
        } catch (Exception e10) {
            Log.d("FcPlateManager", "synDialFile e:" + e10);
        }
    }
}
