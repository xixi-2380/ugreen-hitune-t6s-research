package io.mimi.sdk.core.internal.api.resolution.cache;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final /* synthetic */ y[] c = {k.f33897a.h(new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f31366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xa.d f31367b;

    public b(PersistentBaseUrlStorageBroker storageBroker, Xa.d timeProvider) {
        h.g(storageBroker, "storageBroker");
        h.g(timeProvider, "timeProvider");
        this.f31366a = storageBroker;
        this.f31367b = timeProvider;
        e eVar = Qa.b.f4319b;
    }
}
