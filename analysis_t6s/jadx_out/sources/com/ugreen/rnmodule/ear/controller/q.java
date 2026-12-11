package com.ugreen.rnmodule.ear.controller;

import com.facebook.react.bridge.ReactApplicationContext;
import com.tencent.mmkv.MMKV;
import com.ugreen.rnmodule.ear.model.OtaDownloadParams;
import java.io.File;
import kotlin.Lazy;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReactApplicationContext f29560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.B f29561b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile File f29562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile String f29563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MMKV f29564f;

    public q(ReactApplicationContext reactApplicationContext, kotlinx.coroutines.B scope) {
        kotlin.jvm.internal.h.g(scope, "scope");
        this.f29560a = reactApplicationContext;
        this.f29561b = scope;
        this.c = kotlin.d.b(new n(this, 2));
        this.f29564f = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
    }

    public final void a(OtaDownloadParams params, K5.d dVar, K5.d dVar2) {
        kotlin.jvm.internal.h.g(params, "params");
        D.A(this.f29561b, null, null, new UGRENEarOtaController$downloadFirmware$1(this, params, dVar2, dVar, null), 3);
    }
}
