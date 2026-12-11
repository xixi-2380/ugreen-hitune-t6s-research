package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1000a = "Test Submission Attempt";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1001b;

    public e0(LinkedHashMap linkedHashMap) {
        this.f1001b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f1000a.equals(e0Var.f1000a) && this.f1001b.equals(e0Var.f1001b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1000a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1001b;
    }

    public final int hashCode() {
        return this.f1001b.hashCode() + (this.f1000a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSubmissionAttemptTrackingEvent(eventName=");
        sb2.append(this.f1000a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1001b, ')');
    }
}
