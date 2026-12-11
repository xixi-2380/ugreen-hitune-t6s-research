package com.ugreen.rnmodule.ear.controller;

import com.facebook.react.bridge.ReactApplicationContext;
import com.tencent.mars.xlog.Log;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1687a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicLong f29516a = new AtomicLong(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f29517b = new Object();
    public static Long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ReactApplicationContext f29518d;

    public static boolean a(long j, ReactApplicationContext reactApplicationContext) {
        if (!c(reactApplicationContext)) {
            b(j, "attach inactive");
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("LanguagePackDownloadEventDispatcher", "skip attach inactive react context, sessionId=" + j);
            return false;
        }
        synchronized (f29517b) {
            Long l3 = c;
            if (l3 != null && l3.longValue() == j && f29518d == reactApplicationContext && c(reactApplicationContext)) {
                return true;
            }
            c = Long.valueOf(j);
            f29518d = reactApplicationContext;
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("LanguagePackDownloadEventDispatcher", "attach react context, sessionId=" + j + ", active=" + c(reactApplicationContext));
            return true;
        }
    }

    public static void b(long j, String str) {
        boolean z10;
        synchronized (f29517b) {
            Long l3 = c;
            if (l3 != null && l3.longValue() == j) {
                f29518d = null;
                c = null;
                z10 = true;
            } else {
                z10 = false;
            }
        }
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.i("LanguagePackDownloadEventDispatcher", "clear react context, sessionId=" + j + ", cleared=" + z10 + ", reason=" + str);
    }

    public static boolean c(ReactApplicationContext reactApplicationContext) {
        Object objM708constructorimpl;
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(reactApplicationContext.hasActiveReactInstance()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }
}
