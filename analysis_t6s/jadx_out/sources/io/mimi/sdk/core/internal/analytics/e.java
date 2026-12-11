package io.mimi.sdk.core.internal.analytics;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsEnvironment f31352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31353b;

    public e(AnalyticsEnvironment analyticsEnvironment, boolean z10) {
        kotlin.jvm.internal.h.g(analyticsEnvironment, "analyticsEnvironment");
        this.f31352a = analyticsEnvironment;
        this.f31353b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f31352a == eVar.f31352a && this.f31353b == eVar.f31353b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.f31352a.hashCode() * 31;
        boolean z10 = this.f31353b;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode + r3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnalyticsState(analyticsEnvironment=");
        sb2.append(this.f31352a);
        sb2.append(", isEnabled=");
        return d1.u(sb2, this.f31353b, ')');
    }
}
