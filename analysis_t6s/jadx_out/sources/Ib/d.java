package Ib;

import io.mimi.sdk.testflow.activity.TestType;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final /* synthetic */ y[] c = {k.f33897a.h(new PropertyReference1Impl(d.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TestType f2771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.analytics.b f2772b;

    public d(TestType testType) {
        io.mimi.sdk.core.internal.analytics.b bVarG = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
        this.f2771a = testType;
        this.f2772b = bVarG;
        e eVar = Qa.b.f4319b;
    }
}
