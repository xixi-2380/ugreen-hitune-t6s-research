package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0185m implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1024a = "Test Practice Start Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1025b;

    public C0185m(LinkedHashMap linkedHashMap) {
        this.f1025b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0185m)) {
            return false;
        }
        C0185m c0185m = (C0185m) obj;
        return this.f1024a.equals(c0185m.f1024a) && this.f1025b.equals(c0185m.f1025b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1024a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1025b;
    }

    public final int hashCode() {
        return this.f1025b.hashCode() + (this.f1024a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestPracticeStartFailureTrackingEvent(eventName=");
        sb2.append(this.f1024a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1025b, ')');
    }
}
