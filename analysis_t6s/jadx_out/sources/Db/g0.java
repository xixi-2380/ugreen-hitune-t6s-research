package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1008a = "Test Submission";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1009b;

    public g0(LinkedHashMap linkedHashMap) {
        this.f1009b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f1008a.equals(g0Var.f1008a) && this.f1009b.equals(g0Var.f1009b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1008a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1009b;
    }

    public final int hashCode() {
        return this.f1009b.hashCode() + (this.f1008a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSubmissionTrackingEvent(eventName=");
        sb2.append(this.f1008a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1009b, ')');
    }
}
