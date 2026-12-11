package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1034a = "Test Run Restart";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1035b;

    public r(LinkedHashMap linkedHashMap) {
        this.f1035b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f1034a.equals(rVar.f1034a) && this.f1035b.equals(rVar.f1035b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1034a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1035b;
    }

    public final int hashCode() {
        return this.f1035b.hashCode() + (this.f1034a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestRunRestartTrackingEvent(eventName=");
        sb2.append(this.f1034a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1035b, ')');
    }
}
