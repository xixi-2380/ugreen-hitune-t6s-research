package io.mimi.sdk.testflow.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f32554e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(k.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f32556b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f32557d;

    public k(Context ctx) {
        kotlin.jvm.internal.h.g(ctx, "ctx");
        this.f32555a = ctx;
        p031c5.e eVar = Qa.b.f4319b;
        this.f32556b = new P(new Y(ctx), 19);
        this.f32557d = new j(this, new Handler(Looper.getMainLooper()));
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    public final void a() {
        Y y6 = (Y) this.f32556b.f20693b;
        Pair pair = new Pair(Integer.valueOf(y6.d()), Integer.valueOf(y6.e()));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, f32554e[0]).f4320a, 4, "onMediaVolumeChanged(curr: " + iIntValue + ", max: " + iIntValue2 + ')', null);
        ?? r3 = this.c;
        if (r3 != 0) {
            r3.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
    }

    public final void b(Function2 function2) {
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, f32554e[0]).f4320a, 4, "Starting MEDIA Volume listener", null);
        this.c = function2;
        a();
        this.f32555a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f32557d);
    }

    public final void c() {
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, f32554e[0]).f4320a, 4, "Stopping MEDIA Volume listener", null);
        this.f32555a.getContentResolver().unregisterContentObserver(this.f32557d);
        this.c = null;
    }
}
