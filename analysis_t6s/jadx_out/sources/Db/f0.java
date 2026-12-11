package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1004a = "Test Submission Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1005b;

    public f0(LinkedHashMap linkedHashMap) {
        this.f1005b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f1004a.equals(f0Var.f1004a) && this.f1005b.equals(f0Var.f1005b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1004a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1005b;
    }

    public final int hashCode() {
        return this.f1005b.hashCode() + (this.f1004a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSubmissionFailureTrackingEvent(eventName=");
        sb2.append(this.f1004a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1005b, ')');
    }
}
