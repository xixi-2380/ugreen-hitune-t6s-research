package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0187o implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1028a = "Test Run Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1029b;

    public C0187o(LinkedHashMap linkedHashMap) {
        this.f1029b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0187o)) {
            return false;
        }
        C0187o c0187o = (C0187o) obj;
        return this.f1028a.equals(c0187o.f1028a) && this.f1029b.equals(c0187o.f1029b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1028a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1029b;
    }

    public final int hashCode() {
        return this.f1029b.hashCode() + (this.f1028a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestRunFailureTrackingEvent(eventName=");
        sb2.append(this.f1028a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1029b, ')');
    }
}
