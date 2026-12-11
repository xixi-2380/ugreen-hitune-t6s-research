package io.mimi.sdk.core.internal.debug;

import io.mimi.sdk.core.internal.analytics.AnalyticsEnvironment;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsEnvironment f31381a;

    public a() {
        AnalyticsEnvironment analyticsEnvironment = AnalyticsEnvironment.PRODUCTION;
        h.g(analyticsEnvironment, "analyticsEnvironment");
        this.f31381a = analyticsEnvironment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f31381a == ((a) obj).f31381a;
    }

    public final int hashCode() {
        return this.f31381a.hashCode();
    }

    public final String toString() {
        return "DebugFeatures(analyticsEnvironment=" + this.f31381a + ')';
    }
}
