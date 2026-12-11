package io.mimi.sdk.testflow.shared.volume;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2068b;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final /* synthetic */ y[] c = {k.f33897a.h(new PropertyReference1Impl(c.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Wa.b f32229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2068b f32230b;

    public c(Wa.b notificationReceiver) {
        h.g(notificationReceiver, "notificationReceiver");
        this.f32229a = notificationReceiver;
        e eVar = Qa.b.f4319b;
        e.t(e.y(this, c[0]).f4320a, 3, "Creating: " + this, null);
        this.f32230b = new C2068b(new HeadphoneVolumeChangeRepository$volumeChange$1(this, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }
}
