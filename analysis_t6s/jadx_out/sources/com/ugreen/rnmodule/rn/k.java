package com.ugreen.rnmodule.rn;

import android.app.Application;
import android.content.Context;
import com.facebook.react.ReactHost;
import com.facebook.react.runtime.ReactHostImpl;
import com.tencent.mars.xlog.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f29639a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f29640b = new LinkedHashMap();

    public static void a(String str) {
        synchronized (f29639a) {
            try {
                Iterator it = f29640b.values().iterator();
                while (it.hasNext()) {
                    try {
                        ((ReactHost) it.next()).invalidate();
                        Result.m708constructorimpl(kotlin.m.f33901a);
                    } catch (Throwable th) {
                        Result.m708constructorimpl(kotlin.f.a(th));
                    }
                }
                f29640b.clear();
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.d("RnBundleHostPool", "invalidateAll: " + str + ", pool cleared");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ReactHost b(Application application, ArrayList arrayList, String str, String str2, boolean z10) {
        String str3 = (str2 == null ? "asset:".concat(str) : str2) + "|index|dev=" + z10;
        synchronized (f29639a) {
            LinkedHashMap linkedHashMap = f29640b;
            ReactHost reactHost = (ReactHost) linkedHashMap.get(str3);
            if (reactHost != null) {
                return reactHost;
            }
            Context applicationContext = application.getApplicationContext();
            kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
            ReactHostImpl reactHostImplA = e.a(applicationContext, arrayList, str, str2, z10);
            linkedHashMap.put(str3, reactHostImplA);
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d("RnBundleHostPool", "created ReactHost key=" + str3);
            return reactHostImplA;
        }
    }
}
